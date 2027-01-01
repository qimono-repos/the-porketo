(ns borsu.book
  "The one service layer. MCP and GraphQL both call these functions.
  No calculation lives in a door."
  (:require [borsu.convert :as c]
            [borsu.store :as store]
            [cheshire.core :as json]
            [clojure.string :as str]
            [trade-message :as tm])
  (:import (java.math BigDecimal)))

(defonce ^:private store-atom (atom nil))

(defn set-store! [s] (reset! store-atom s))
(defn current-store [] @store-atom)

(defn- trades []
  (if-let [s (current-store)]
    (store/all-trades s)
    []))

(defn- printed-of [t]
  (let [p (or (:printed t) {})]
    {:units (c/decimal-text (:units p))
     :amount (c/decimal-text (:amount p))
     :executionPrice (c/decimal-text (:executionPrice p))
     :markPrice (c/decimal-text (:markPrice p))
     :anchorBefore (c/decimal-text (:anchorBefore p))
     :anchorAfter (c/decimal-text (:anchorAfter p))
     :lotUnitsBefore (c/decimal-text (:lotUnitsBefore p))
     :fee (c/decimal-text (:fee p))}))

(defn- fee-of [t]
  (when-let [f (:fee t)]
    {:ticker (or (:ticker f) (:asset f))
     :qty (or (:qty f) (:quantity f))}))

(defn- action-of [t]
  (let [a (:action t)]
    (cond
      (keyword? a) a
      (string? a) (keyword a)
      :else a)))

(defn present
  "One book document as the GraphQL Trade type."
  [t]
  {:id (or (:id t) (:_id t))
   :agent (:agent t)
   :transactionType (:transactionType t)
   :executionType (:executionType t)
   :action (action-of t)
   :harvest (boolean (:harvest t))
   :ticker (or (:ticker t) (:asset t))
   :assetName (or (:assetName t) "")
   :assetClass (or (:assetClass t) "")
   :venue (:venue t)
   :method (:method t)
   :quoteTicker (or (:quoteTicker t) (:quoteAsset t))
   :executedAt (str (:executedAt t))
   :executedAtPrecision (:executedAtPrecision t)
   :decided (:decided t)
   :amount (:amount t)
   :executionPrice (:executionPrice t)
   :markPrice (:markPrice t)
   :anchorBefore (:anchorBefore t)
   :anchorAfter (:anchorAfter t)
   :units (:units t)
   :lotUnitsBefore (:lotUnitsBefore t)
   :fee (fee-of t)
   :printed (printed-of t)
   :slot (:slot t)
   :lots (vec (or (:lots t) []))
   :notes (:notes t)})

(defn- id-of [t] (or (:id t) (:_id t)))

(defn list-trades
  "Newest first. first is at most 100, default 20."
  [{:keys [ticker venue harvest first] :as _filters}]
  (let [n (min 100 (max 1 (or first 20)))]
    (->> (trades)
         (filter (fn [t]
                   (and (or (nil? ticker) (= ticker (or (:ticker t) (:asset t))))
                        (or (nil? venue) (= venue (:venue t)))
                        (or (nil? harvest) (= (boolean harvest) (boolean (:harvest t)))))))
         (sort-by id-of)
         reverse
         (take n)
         (mapv present))))

(defn get-trade [id]
  (some (fn [t] (when (= id (id-of t)) (present t))) (trades)))

(defn- flow-units [t]
  (c/decimal-text (get-in t [:flows :units])))

(defn- unknown-event?
  "True when this event does not give a unit count."
  [t]
  (or (= "unknown" (:unitsStatus t))
      (= "unknown" (get-in t [:v1 :unitsStatus]))
      (nil? (flow-units t))))

(defn- add-plain [a b]
  (.add (if (instance? BigDecimal a) a (BigDecimal. (str a)))
        (if (instance? BigDecimal b) b (BigDecimal. (str b)))))

(defn list-positions
  "Units per ticker and venue. If any event has unknown units, the position
  is unknown: units is null, never zero, and the known part is not added up."
  []
  (->> (trades)
       (group-by (juxt #(or (:ticker %) (:asset %)) :venue))
       (map (fn [[[ticker venue] evs]]
              (let [ordered (sort-by id-of evs)
                    last-e (last ordered)
                    unknown? (boolean (some unknown-event? evs))
                    total (when-not unknown?
                            (.toPlainString
                             ^BigDecimal
                             (reduce add-plain "0" (map flow-units evs))))]
                {:ticker ticker
                 :assetName (or (:assetName last-e) "")
                 :venue venue
                 :units total
                 :unitsStatus (if unknown? "unknown" "known")
                 :lastEvent (id-of last-e)})))
       (sort-by (juxt :ticker :venue))
       vec))

(defn check-trade-message
  "The same check as trade_message.clj. Nothing is saved."
  [message]
  (try
    (let [parsed (if (string? message)
                   (json/parse-string message true)
                   message)
          problems (vec (or (tm/problems parsed) []))]
      {:good (empty? problems) :problems problems})
    (catch Exception e
      {:good false :problems [(str "message: " (.getMessage e))]})))

(defn health []
  {:service "borsu" :status "ok"})

(defn ready []
  (if-let [s (current-store)]
    (try
      (if (store/ping s)
        {:service "borsu" :status "ready"}
        {:service "borsu" :status "not_ready" :detail "MongoDB ping failed"})
      (catch Exception _
        {:service "borsu" :status "not_ready" :detail "MongoDB ping failed"}))
    {:service "borsu" :status "not_ready" :detail "MONGODB_URI is not configured"}))

(defn event-count []
  (count (trades)))

(defn last-event-id []
  (id-of (last (sort-by id-of (trades)))))
