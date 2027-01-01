(ns borsu.graphql
  (:require [borsu.book :as book]
            [borsu.howto :as howto]
            [clojure.edn :as edn]
            [clojure.java.io :as io]
            [com.walmartlabs.lacinia :as lacinia]
            [com.walmartlabs.lacinia.schema :as schema]
            [com.walmartlabs.lacinia.util :as util]))

(defn- parse-string [s] (when s (str s)))
(defn- serialize-string [s] (when s (str s)))

(defn- attach-query [schema field f]
  (assoc-in schema [:objects :Query :fields field :resolve] f))

(def compiled
  (delay
    (-> (io/resource "borsu/schema.edn")
        slurp
        edn/read-string
        (util/attach-scalar-transformers
         {:scalar/parse-string parse-string
          :scalar/serialize-string serialize-string})
        (attach-query :trades
                      (fn [_ args _]
                        (book/list-trades {:ticker (:ticker args)
                                           :venue (:venue args)
                                           :harvest (:harvest args)
                                           :first (:first args)})))
        (attach-query :trade
                      (fn [_ args _] (book/get-trade (:id args))))
        (attach-query :positions
                      (fn [_ _ _] (book/list-positions)))
        (attach-query :checkTradeMessage
                      (fn [_ args _] (book/check-trade-message (:message args))))
        (attach-query :summarizeThisProject
                      (fn [_ _ _] (howto/summarize-this-project)))
        schema/compile)))

(defn execute
  ([query] (execute query nil))
  ([query variables]
   (lacinia/execute @compiled query variables nil)))
