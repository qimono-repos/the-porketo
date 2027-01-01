(ns borsu.http-test
  (:require [borsu.book :as book]
            [borsu.http :as http]
            [borsu.store :as store]
            [borsu.book-test :as fixtures]
            [cheshire.core :as json]
            [clojure.java.io :as io]
            [clojure.test :refer [deftest is use-fixtures]]
            [org.httpkit.server :as hk])
  (:import (java.net URI)
           (java.net.http HttpClient HttpRequest HttpRequest$BodyPublishers HttpResponse$BodyHandlers)))

(def ^:dynamic *port* nil)
(def ^:dynamic *stop* nil)

(defn- with-server [f]
  (book/set-store! (store/memory fixtures/fixtures))
  (let [server (http/start {:host "127.0.0.1" :port 0})
        port (hk/server-port server)]
    (try
      (binding [*port* port]
        (f))
      (finally
        (hk/server-stop! server)
        (book/set-store! nil)))))

(use-fixtures :each with-server)

(defn- url [path] (str "http://127.0.0.1:" *port* path))

(defn- get* [path]
  (let [client (HttpClient/newHttpClient)
        req (-> (HttpRequest/newBuilder (URI/create (url path))) (.GET) (.build))]
    (.send client req (HttpResponse$BodyHandlers/ofString))))

(defn- post [path body]
  (let [client (HttpClient/newHttpClient)
        req (-> (HttpRequest/newBuilder (URI/create (url path)))
                (.header "Content-Type" "application/json")
                (.header "Accept" "application/json, text/event-stream")
                (.POST (HttpRequest$BodyPublishers/ofString body))
                (.build))]
    (.send client req (HttpResponse$BodyHandlers/ofString))))

(deftest health-ok
  (let [r (get* "/health")]
    (is (= 200 (.statusCode r)))
    (is (= "ok" (get (json/parse-string (.body r)) "status")))))

(deftest graphql-and-mcp-same-trade
  (let [g (post "/graphql" (json/generate-string
                            {:query "{ trade(id: \"EVT-0073\") { id units amount anchorAfter } }"}))
        gql (get-in (json/parse-string (.body g)) ["data" "trade"])
        init (post "/mcp" (json/generate-string
                           {:jsonrpc "2.0" :id 1 :method "initialize"
                            :params {:protocolVersion "2025-11-25"
                                     :capabilities {}
                                     :clientInfo {:name "test" :version "0"}}}))
        call (post "/mcp" (json/generate-string
                           {:jsonrpc "2.0" :id 2 :method "tools/call"
                            :params {:name "get_trade" :arguments {:id "EVT-0073"}}}))
        mcp (json/parse-string (get-in (json/parse-string (.body call))
                                       ["result" "content" 0 "text"]))]
    (is (= 200 (.statusCode init)))
    (is (= "borsu" (get-in (json/parse-string (.body init)) ["result" "serverInfo" "name"])))
    (is (= (get gql "units") (get mcp "units")))
    (is (= (get gql "amount") (get mcp "amount")))
    (is (= (get gql "anchorAfter") (get mcp "anchorAfter")))
    (is (= "25837/3125000" (get gql "units")))))

(deftest mcp-check-and-prompt
  (let [sol (slurp (io/file ".." "the-porketo" "no-sql" "the_porketo_db" "trade-message" "example-sol-harvest.json"))
        msg (json/parse-string sol)
        call (post "/mcp" (json/generate-string
                           {:jsonrpc "2.0" :id 3 :method "tools/call"
                            :params {:name "check_trade_message" :arguments msg}}))
        result (json/parse-string (get-in (json/parse-string (.body call))
                                          ["result" "content" 0 "text"]))
        prompt (post "/mcp" (json/generate-string
                             {:jsonrpc "2.0" :id 4 :method "prompts/get"
                              :params {:name "summarize_this_project"}}))]
    (is (true? (get result "good")))
    (is (re-find #"BORSO" (.body prompt)))))

(deftest mcp-get-is-405
  (is (= 405 (.statusCode (get* "/mcp")))))

(deftest graphql-check-with-variables
  (let [sol (slurp (io/file ".." "the-porketo" "no-sql" "the_porketo_db" "trade-message" "example-sol-harvest.json"))
        r (post "/graphql" (json/generate-string
                            {:query "query($m:String!){ checkTradeMessage(message:$m){ good problems } }"
                             :variables {:m sol}}))
        body (json/parse-string (.body r))]
    (is (true? (get-in body ["data" "checkTradeMessage" "good"])))))
