(ns borsu.book-test
  (:require [borsu.book :as book]
            [borsu.convert :as c]
            [borsu.store :as store]
            [cheshire.core :as json]
            [clojure.java.io :as io]
            [clojure.test :refer [deftest is use-fixtures]]
            [trade-message :as tm])
  (:import (org.bson.types Decimal128)))

(def fixtures
  [{:_id "EVT-0001" :ticker "ANT" :assetName "Anthropic" :assetClass "stock"
    :venue "Lemon" :action "RECON" :harvest false
    :executedAt "2026-12-29T22:35:00Z"
    :units nil :unitsStatus "unknown"
    :printed {:units nil}
    :flows {:units nil}}
   {:_id "EVT-0072" :ticker "ALGO" :assetName "Algorand" :assetClass "crypto"
    :venue "Binance" :action "SELL" :harvest true
    :executedAt "2027-01-01T19:48:34Z"
    :units "15.72948691" :amount "(1 + 3/4)π" :anchorAfter "(20 + 11/100)π"
    :printed {:units "15.72948691" :amount "1.75" :anchorAfter "20.11"}
    :flows {:units "-15.72948691"}}
   {:_id "EVT-0073" :ticker "SOL" :assetName "Solana" :assetClass "crypto"
    :venue "Robinhood" :action "SELL" :harvest true
    :executedAt "2027-01-01T20:28:00Z"
    :units "25837/3125000" :amount "(495927/1000000)π" :anchorAfter "(24 + 71/100)π"
    :printed {:units "0.00826784" :amount "0.495927" :anchorAfter "24.71"}
    :flows {:units "-0.00826784"}}
   {:_id "EVT-0002" :ticker "ALGO" :assetName "Algorand" :assetClass "crypto"
    :venue "Binance" :action "RECON" :harvest false
    :executedAt "2026-12-29T22:35:00Z"
    :printed {:units "257.11580648"}
    :flows {:units "257.11580648"}}
   {:_id "EVT-0003" :ticker "SOL" :assetName "Solana" :assetClass "crypto"
    :venue "Robinhood" :action "RECON" :harvest false
    :executedAt "2026-12-29T22:35:00Z"
    :printed {:units "0.41604686"}
    :flows {:units "0.41604686"}}])

(defn- with-store [f]
  (book/set-store! (store/memory fixtures))
  (try (f) (finally (book/set-store! nil))))

(use-fixtures :each with-store)

(deftest decimal-plain
  (is (= "0.000000086" (c/decimal-text (Decimal128/parse "8.6E-8"))))
  (is (thrown? Exception (c/decimal-text 0.1))))

(deftest positions-unknown-and-known
  (let [ps (book/list-positions)
        by (into {} (map (juxt (juxt :ticker :venue) identity) ps))]
    (is (= "241.38631957" (:units (by ["ALGO" "Binance"]))))
    (is (= "known" (:unitsStatus (by ["ALGO" "Binance"]))))
    (is (= "0.40777902" (:units (by ["SOL" "Robinhood"]))))
    (is (nil? (:units (by ["ANT" "Lemon"]))))
    (is (= "unknown" (:unitsStatus (by ["ANT" "Lemon"]))))))

(deftest trades-and-events
  (let [t (book/get-trade "EVT-0073")]
    (is (= "25837/3125000" (:units t)))
    (is (= "(495927/1000000)π" (:amount t)))
    (is (= "(24 + 71/100)π" (:anchorAfter t))))
  (is (= "(20 + 11/100)π" (:anchorAfter (book/get-trade "EVT-0072"))))
  (is (= "EVT-0073" (:id (first (book/list-trades {:first 1}))))))

(deftest check-messages
  (let [sol (slurp (io/file ".." "the-porketo" "no-sql" "the_porketo_db" "trade-message" "example-sol-harvest.json"))
        bad (json/generate-string (assoc-in (json/parse-string sol true) [:printed :amount] "0,49"))]
    (is (true? (:good (book/check-trade-message sol))))
    (is (empty? (:problems (book/check-trade-message sol))))
    (let [r (book/check-trade-message bad)]
      (is (false? (:good r)))
      (is (seq (:problems r)))
      (is (re-find #"amount" (apply str (:problems r)))))))

(deftest health-without-store
  (book/set-store! nil)
  (is (= "ok" (:status (book/health))))
  (is (= "not_ready" (:status (book/ready)))))
