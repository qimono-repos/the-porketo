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
