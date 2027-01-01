(ns trade-message-test
  "bb -cp .:../../../SCRIPTS trade_message_test.clj"
  (:require [cheshire.core :as json] [clojure.test :refer [deftest is run-tests]] [trade-message :as t]))

(def sol  (json/parse-string (slurp "example-sol-harvest.json") true))
(def algo (json/parse-string (slurp "example-algo-harvest.json") true))
(defn with-lot [m units anchor] (update m :printed assoc :lotUnitsBefore units :anchorBefore anchor))

(deftest real-harvests
  (let [e (t/event (with-lot sol "0.41604686" "24.76") "EVT-0073")]
    (is (= ["(495927/1000000)π" "(60 + 11/100)π" "25837/3125000" "(24 + 71/100)π" "71/5000000" "Solana"]
           [(:amount e) (:executionPrice e) (:units e) (:anchorAfter e) (-> e :fee :qty) (:assetName e)]))
    (is (= "-0.00826784" (-> e :flows :units :$numberDecimal))))
  (is (= "(20 + 11/100)π" (:anchorAfter (t/event (with-lot algo "194.84922631" "20.69") "EVT-0072")))))

(deftest a-buy
  (let [e (t/event (-> algo (assoc :action "BUY" :harvest false :quoteTicker "USDC" :decided "(3/4)π")
                       (update :printed merge {:units "6.7" :amount "0.75" :executionPrice "0.1119"}) (update :printed dissoc :markPrice)) "EVT-0074")]
    (is (= ["(3/4)π" nil "-0.75" "-0.75" "0"] [(:anchorAfter e) (:anchorBefore e) (-> e :flows :usd :$numberDecimal) (-> e :flows :usdc :$numberDecimal) (-> e :flows :usdt :$numberDecimal)]))))

(def order (json/parse-string (slurp "example-fslr-order.json") true))
(defn flow [e k] (-> e :flows k :$numberDecimal bigdec))
(defn sides [e] [(flow e :usdt) (flow e :onOrder) (flow e :usd)])
(defn closes [action amount extra]
  (t/event (-> order (assoc :action action :order "EVT-0074" :runsAt nil :executionType "scheduled")
               (update :printed merge {:amount amount :orderAmount "1.50"} extra)) "EVT-0075"))

(deftest an-order-has-two-sides
  (let [placed (t/event order "EVT-0074")
        fill   {:units "0.01015" :executionPrice "147.05" :fee {:ticker "USDT" :qty "0.01"}}]
    (is (= [-1.5M 1.5M 0M] (sides placed)) "the free money goes down, the money on order goes up")
    (is (= 0M (flow placed :units)))
    (is (nil? (:anchorAfter placed)) "no lot yet")
    (doseq [[what e cash usd] [["filled exactly" (closes "BUY" "1.50" fill) 0M -1.5M]
                               ["filled for less, the rest comes back" (closes "BUY" "1.49" fill) 0.01M -1.49M]
                               ["cancelled" (closes "CANCEL" "1.50" {}) 1.5M 0M]
                               ["cancelled, with a cost" (closes "CANCEL" "1.48" {}) 1.48M -0.02M]]]
      (is (== cash (flow e :usdt)) what)
      (is (== usd (flow e :usd)) what)
      (is (zero? (+ (flow placed :onOrder) (flow e :onOrder))) what))
    (doseq [e [placed (closes "BUY" "1.49" fill) (closes "CANCEL" "1.48" {})]]
      (is (== (flow e :usd) (+ (flow e :usdt) (flow e :usdc) (flow e :onOrder))) "both sides agree")))
  (is (thrown? Exception (t/event (assoc order :action "CANCEL" :order "EVT-0074") "EVT-0075")) "needs the amount of the order")
  (doseq [m [(assoc order :action "CANCEL") (assoc order :order "EVT-0001") (assoc-in order [:printed :units] "1") (assoc order :harvest true) (assoc order :action "BUY")]]
    (is (seq (t/problems m)))))

(deftest mistakes-are-caught
  (is (empty? (t/problems sol)))
  (doseq [m [(assoc-in sol [:printed :amount] "0,49") (assoc-in sol [:printed :amount] 0.49) (assoc-in sol [:printed :amount] "4.95")
             (assoc-in sol [:printed :markPrice] nil) (assoc sol :missing ["markPrice"]) (assoc sol :action "BUY")
             (assoc sol :ticker "SOLANA") (assoc sol :asset "SOL") (dissoc sol :agent) (assoc sol :transactionType "carbon")
             (assoc sol :transactionType "app-order") (assoc sol :venue "Robinhood (self-custody wallet)") (assoc sol :decided "0.50")
             (assoc sol :executedAt "2027-02-31T17:28:00-03:00") (assoc sol :schema "trade-message/1")]]
    (is (seq (t/problems m)) (pr-str m)))
  (is (thrown? Exception (t/event sol "EVT-0073")) "a sale needs its anchor"))

(let [{:keys [fail error]} (run-tests)] (when (pos? (+ fail error)) (System/exit 1)))
