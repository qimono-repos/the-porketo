(ns trade-message
  "Trade message (decimals, as printed) -> event of the trade book (formulas).

  From this folder, with Babashka:
    bb -cp .:../../../SCRIPTS trade_message.clj check   message.json
    bb -cp .:../../../SCRIPTS trade_message.clj book    message.json EVT-0074
    bb -cp .:../../../SCRIPTS trade_message.clj migrate v1.json
  It never connects to MongoDB.

  One idea: money is an angle, a quantity is a count.
    1 USD = π, so 0.50 USD is (1/2)π. Units of an asset are a plain fraction.
    price × units = amount, or (e^(i·price))^units = e^(i·amount)."
  (:require [cheshire.core :as json]
            [clojure.java.io :as io]
            [clojure.string :as str]
            [pi-notation :as p])
  (:import (java.time OffsetDateTime ZoneOffset Instant)
           (java.time.format DateTimeFormatter)
           (java.time.temporal ChronoUnit)))

(def here (or (some-> *file* java.io.File. .getAbsoluteFile .getParent) "."))
(defn- text-of "From the classpath (a server), else from this folder (the terminal)." [f]
  (slurp (or (io/resource f) (io/file here f))))
(defn- load-json [f] (json/parse-string (text-of f) true))
(def schema  (delay (load-json "trade-message.schema.json")))
(def tickers (delay (json/parse-string (text-of "tickers.json"))))

(def dollars #{"USD" "USDT" "USDC"})

;; ---- numbers: text -> exact fraction -> formula

(defn exact
  "\"0.50\" or \"8.6E-8\" -> 1/2, 43/500000000. Never a float."
  [s] (when s (rationalize (bigdec s))))

(defn angle "Money, in USD: 1/2 -> \"(1/2)π\"." [v] (when v (p/angle v)))
(defn fraction "A quantity: 1/2 -> \"1/2\"." [v] (when v (str v)))
(defn formula [money? s] ((if money? angle fraction) (exact s)))

(defn cents "To the nearest cent, so that fractions do not grow with every harvest." [v]
  (/ (bigint (+ (* 100 v) 1/2)) 100))

(defn new-anchor "Lot units × market price − what was really received." [lot-units mark amount]
  (cents (- (* lot-units mark) amount)))

(defn plain "1/4 -> \"0.25\"" [v] (.toPlainString (.stripTrailingZeros (bigdec v))))

;; ---- the check. It reads the JSON Schema, so the rules live in one place.

(defn- is? [t v]
  (case t "object" (map? v) "array" (sequential? v) "string" (string? v)
        "boolean" (boolean? v) "integer" (integer? v) "null" (nil? v)))

(defn- against [{:keys [type const enum pattern minLength minimum maximum required properties items] :as s} path v]
  (let [no (fn [& why] [(str path ": " (apply str why))])]
    (cond
      (and type (not-any? #(is? % v) (if (string? type) [type] type))) (no "should be " (if (string? type) type (str/join " or " type)))
      (nil? v) nil
      (and const (not= const v)) (no "should be " const)
      (and enum (not (some #{v} enum))) (no (pr-str v) " is not one of " (str/join ", " enum))
      (and pattern (not (re-find (re-pattern pattern) v))) (no (pr-str v) " is not in the right form")
      (and minLength (< (count v) minLength)) (no "is empty")
      (and minimum (< v minimum)) (no "is below " minimum)
      (and maximum (> v maximum)) (no "is above " maximum)
      :else
      (concat (for [k required :when (not (contains? v (keyword k)))] (str path "." k ": is not there"))
              (when (and properties (false? (:additionalProperties s)))
                (for [k (keys v) :when (not (contains? properties k))] (str path "." (name k) ": is not a field")))
              (when properties (mapcat (fn [[k x]] (when-let [s (properties k)] (against s (str path "." (name k)) x))) v))
              (when items (mapcat #(against items path %) v))))))

(defn problems
  "What is wrong with a message, in plain words. Empty means good."
  [{:keys [printed harvest action missing agent transactionType executionType ticker] :as m}]
  (or
   (seq (against @schema "message" m))
   (let [{:keys [units amount executionPrice fee markPrice orderAmount]} printed
         order? (= action "ORDER"), cancel? (= action "CANCEL"), waits? (or order? cancel?)
         [u a x] (map exact [units amount executionPrice])
         nulls (cond-> #{} (and (not waits?) (nil? executionPrice)) (conj "executionPrice") (and (not waits?) (nil? fee)) (conj "fee")
                       (and harvest (nil? markPrice)) (conj "markPrice"))]
     (remove nil?
             [(when-not (try (OffsetDateTime/parse (:executedAt m)) (catch Exception _ nil)) "executedAt: not a real date")
              (when-not (@tickers ticker) (str "ticker: " ticker " is not in tickers.json"))
              (when (and harvest (not= action "SELL")) "harvest: only a SELL can be a harvest")
              (when (and waits? units) "units: nothing was bought yet, so null")
              (when (and (not waits?) (nil? units)) "units: needed for a BUY or a SELL")
              (when (and cancel? (nil? (:order m))) "order: which ORDER does this close?")
              (when (and (:order m) (not (#{"BUY" "CANCEL"} action))) "order: only for a BUY or a CANCEL")
              (when (and orderAmount (nil? (:order m))) "orderAmount: only together with order")
              (when-let [n (seq (remove (set missing) nulls))] (str "missing: also list " (str/join ", " n)))
              (when-let [n (seq (filter #(some? (get printed (keyword %))) missing))] (str "missing: these have a value: " (str/join ", " n)))
              (when (and x u (> (abs (- (* u x) a)) (max (* a 15/1000) 1/100)))
                (str "units × price is " (plain (cents (* u x))) ", but the amount is " amount))
              (when (and u (:lotUnitsBefore printed) (> u (exact (:lotUnitsBefore printed)))) "units: more than the lot holds")
              (when (not= (= transactionType "carbon") (= agent "human/asset-holder")) "agent: human/asset-holder goes with carbon, and only with carbon")
              (when (and (= transactionType "app-order") (not= executionType "limit")) "executionType: an app-order is a limit")
              (when (and (= transactionType "app-scheduled") (not (#{"scheduled" "recurring"} executionType))) "executionType: an app-scheduled trade is scheduled or recurring")]))))

;; ---- the event, as MongoDB Extended JSON

(defn- dec128 [s] (when s {:$numberDecimal s}))
(defn- date [^OffsetDateTime t] {:$date (str (.truncatedTo (.toInstant t) ChronoUnit/SECONDS))})
(defn- some-vals [m] (into (array-map) (remove (comp nil? val)) m))

(def crypto #{"ALGO" "SOL" "ZEC" "PAXG" "DOT" "HYPE" "PUMP" "CARDS"})

(defn event
  "A good message and its number -> the document for trades_v2."
  [{:keys [printed action harvest ticker quoteTicker] :as m} id]
  (when-let [p (seq (problems m))] (throw (ex-info (str/join "\n" p) {})))
  (let [{:keys [units amount executionPrice markPrice lotUnitsBefore anchorBefore fee orderAmount]} printed
        buy?  (= action "BUY")
        sell? (= action "SELL")
        _     (when (and sell? (nil? anchorBefore)) (throw (ex-info "printed.anchorBefore: look it up in the book first" {})))
        _     (when (and (:order m) (nil? orderAmount)) (throw (ex-info "printed.orderAmount: look it up in the ORDER first" {})))
        after (cond buy? amount
                    (and harvest markPrice lotUnitsBefore) (plain (apply new-anchor (map exact [lotUnitsBefore markPrice amount]))))
        when* (OffsetDateTime/parse (:executedAt m))
        sign  (fn [out? s] (str (when out? "-") s))
        ;; The two sides. cash: the free money. on-order: set aside for an order.
        ;; In every event usd = cash + on-order, and a closed order adds up to 0.
        a     (exact amount), o (or (exact orderAmount) 0)
        [cash on-order] (case action
                          "ORDER"  [(- a) a]
                          "BUY"    [(- o a) (- o)]
                          "CANCEL" [a (- o)]
                          "SELL"   [a 0])
        usd   (if (:order m) (plain (+ cash on-order)) (case action "ORDER" "0" "BUY" (str "-" amount) amount))
        cash  (if (:order m) (plain cash) (sign (not sell?) amount))]
    (array-map
     :_id id :schema "trade/2"
     :agent (:agent m) :transactionType (:transactionType m) :executionType (:executionType m)
     :action action :harvest harvest
     :ticker ticker :assetName (@tickers ticker) :assetClass (cond (dollars ticker) "cash" (crypto ticker) "crypto" :else "stock")
     :venue (:venue m) :method (:method m) :quoteTicker quoteTicker
     :executedAt (date when*)
     :executedAtLocal (str (.format when* (DateTimeFormatter/ofPattern "yyyy-MM-dd HH:mm:ss")) " (UTC-3, Paramaribo time)")
     :executedAtPrecision (:executedAtPrecision m)
     :decided (:decided m)
     :amount (formula true amount)
     :executionPrice (formula true executionPrice)
     :markPrice (formula true markPrice)
     :anchorBefore (when sell? (formula true anchorBefore))
     :anchorAfter (formula true after)
     :units (formula false units)
     :lotUnitsBefore (formula false lotUnitsBefore)
     :fee (when fee {:ticker (:ticker fee) :qty (formula (dollars (:ticker fee)) (:qty fee))})
     :printed (some-vals (array-map :units (dec128 units) :amount (dec128 amount) :executionPrice (dec128 executionPrice)
                                    :markPrice (dec128 markPrice) :anchorBefore (when sell? (dec128 anchorBefore)) :anchorAfter (dec128 after)
                                    :lotUnitsBefore (dec128 lotUnitsBefore) :orderAmount (dec128 orderAmount) :fee (dec128 (:qty fee))))
     :flows {:units (dec128 (if units (sign sell? units) "0")) :usd (dec128 usd)
             :usdc (dec128 (if (= quoteTicker "USDC") cash "0")) :usdt (dec128 (if (= quoteTicker "USDT") cash "0"))
             :onOrder (dec128 (plain on-order))}
     :order (:order m) :runsAt (some-> (:runsAt m) OffsetDateTime/parse date)
     :slot (:slot m) :lots (:lots m []) :relatedEvents [] :venueOrderId (:venueOrderId m)
     :source (:source m) :missing (:missing m) :notes (:notes m "")
     :bookedAt (date (.atOffset (Instant/now) ZoneOffset/UTC)) :bookedBy "trade_message.clj")))

;; ---- version 1 of the book -> version 2. What has no new place is kept under :v1.

(defn- old [x] (:$numberDecimal x))
(def moved [:_id :asset :assetName :assetClass :action :harvest :venue :method :quoteAsset :executedAt :executedAtLocal
            :executedAtPrecision :executionPrice :markPrice :units :signedUnits :anchorUsdc :anchorAfterUsdc :fee :usdcEqCashFlow
            :usdcWalletFlow :usdtWalletFlow :slots :exact :venueOrderId :relatedEvents :notes :bookedAt :bookedBy])
;; EVT-0042 was paid out in local currency, but its receipt prints the price in USD.
(def price-in-usd #{"EVT-0042"})
;; Known from the two messages of 1 January 2027. Older events do not say, so they stay null.
(def known {"EVT-0072" {:agent "meta/meta-ai" :lotUnitsBefore "194.84922631"}
            "EVT-0073" {:agent "anthropic/claude" :lotUnitsBefore "0.41604686"}})

(defn migrate [{:keys [_id action fee] :as o}]
  (let [k      (known _id)
        n      (comp old o)
        out?   (#{"SELL" "WITHDRAW"} action)
        flow   (n :usdcEqCashFlow)
        amount (when (and flow (#{"BUY" "SELL" "WITHDRAW"} action) (not (zero? (exact flow)))) (str/replace flow "-" ""))
        before (when out? (n :anchorUsdc))
        after  (or (n :anchorAfterUsdc) (when-not out? (n :anchorUsdc)))
        fee-q  (old (:qty fee))
        usd?   (or (dollars (:quoteAsset o)) (price-in-usd _id))
        name*  (@tickers (:asset o))
        left   (cond-> (apply dissoc o moved)
                 (and (:assetName o) (not= name* (:assetName o))) (assoc :assetName (:assetName o))
                 (seq (dissoc fee :asset :qty)) (assoc :fee (dissoc fee :asset :qty)))]
    (array-map
     :_id _id :schema "trade/2"
     :agent (:agent k) :transactionType (when k "hybrid") :executionType (when k "instant")
     :action action :harvest (:harvest o)
     :ticker (:asset o) :assetName name* :assetClass (:assetClass o)
     :venue ({"Lemon Cash" "Lemon" "Robinhood (self-custody wallet)" "Robinhood"} (:venue o) (:venue o))
     :method (:method o) :quoteTicker (:quoteAsset o)
     :executedAt (:executedAt o) :executedAtLocal (:executedAtLocal o) :executedAtPrecision (:executedAtPrecision o)
     :decided (get-in o [:exact :theta])
     :amount (formula true amount)
     :executionPrice (formula usd? (n :executionPrice))
     :markPrice (formula usd? (n :markPrice))
     :anchorBefore (formula true before)
     :anchorAfter (formula true after)
     :units (formula false (n :units))
     :lotUnitsBefore (formula false (:lotUnitsBefore k))
     :fee (when fee {:ticker (:asset fee) :qty (formula (dollars (:asset fee)) fee-q)})
     :printed (some-vals (array-map :units (dec128 (n :units)) :amount (dec128 amount) :executionPrice (dec128 (n :executionPrice))
                                    :markPrice (dec128 (n :markPrice)) :anchorBefore (dec128 before) :anchorAfter (dec128 after)
                                    :lotUnitsBefore (dec128 (:lotUnitsBefore k)) :fee (dec128 fee-q)))
     :flows {:units (:signedUnits o) :usd (:usdcEqCashFlow o) :usdc (:usdcWalletFlow o) :usdt (:usdtWalletFlow o)}
     :slot (get-in o [:slots :first])
     :lots (if k (:relatedEvents o) []) :relatedEvents (if k [] (:relatedEvents o))
     :venueOrderId (:venueOrderId o)
     :notes (:notes o) :bookedAt (:bookedAt o) :bookedBy (:bookedBy o)
     :v1 left)))

(defn -main [& [cmd file id]]
  (let [in #(json/parse-string (slurp file) true)
        out #(println (json/generate-string % {:pretty true}))]
    (try
      (case cmd
        "check"   (if-let [p (seq (problems (in)))]
                    (do (println (str "NOT READY\n- " (str/join "\n- " p))) (System/exit 1))
                    (println "Message is good."))
        "book"    (out (event (in) id))
        "migrate" (out (map migrate (in)))
        (println "use: check FILE | book FILE EVT-NUMBER | migrate FILE"))
      (catch clojure.lang.ExceptionInfo e
        (println (str "NOT READY\n- " (str/replace (ex-message e) "\n" "\n- "))) (System/exit 1)))))

(when (= *file* (System/getProperty "babashka.file"))
  (apply -main *command-line-args*))
