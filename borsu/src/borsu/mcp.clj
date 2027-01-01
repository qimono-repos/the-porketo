(ns borsu.mcp
  "MCP over streamable HTTP, without sessions.
  Spec: 2025-11-25 Streamable HTTP. A session id is not assigned.
  GET on the endpoint returns 405: this server does not offer a standalone SSE stream."
  (:require [borsu.book :as book]
            [borsu.howto :as howto]
            [borsu.paths :as paths]
            [cheshire.core :as json]
            [clojure.java.io :as io]
            [clojure.string :as str]))

(def protocol-versions
  #{"2024-11-05" "2025-03-26" "2025-06-18" "2025-11-25" "2026-07-28"})

(def default-protocol "2025-11-25")

(defn- input-schema []
  (json/parse-string
   (slurp (io/file (paths/trade-message-dir) "trade-message.schema.json"))))

(defn tools []
  [{:name "borsu_howto"
    :description "Answers topics. summarize_this_project comes first and works offline."
    :inputSchema {:type "object"
                  :properties {:topic {:type "string"
                                       :description "Topic name. Default summarize_this_project."}}
                  :additionalProperties false}}
   {:name "list_trades"
    :description "Lists trades, newest first. Filters: ticker, venue, harvest, first (at most 100)."
    :inputSchema {:type "object"
                  :properties {:ticker {:type "string"}
                               :venue {:type "string"}
                               :harvest {:type "boolean"}
                               :first {:type "integer" :minimum 1 :maximum 100}}
                  :additionalProperties false}}
   {:name "get_trade"
    :description "One event by number, for example EVT-0073."
    :inputSchema {:type "object"
                  :properties {:id {:type "string"}}
                  :required ["id"]
                  :additionalProperties false}}
   {:name "list_positions"
    :description "Units per ticker and venue. Unknown units are null, never zero."
    :inputSchema {:type "object" :additionalProperties false}}
   {:name "check_trade_message"
    :description "Runs the check of trade_message.clj. Saves nothing."
    :inputSchema (input-schema)}])

(defn- text-result [data]
  {:content [{:type "text" :text (if (string? data) data (json/generate-string data))}]
   :structuredContent (when-not (string? data) data)
   :isError false})

(defn- error-result [msg]
  {:content [{:type "text" :text msg}]
   :isError true})

(defn- call-tool [name args]
  (let [args (or args {})]
    (case name
      "borsu_howto" (text-result (howto/answer (get args "topic")))
      "list_trades" (text-result
                     (book/list-trades {:ticker (get args "ticker")
                                        :venue (get args "venue")
                                        :harvest (get args "harvest")
                                        :first (get args "first")}))
      "get_trade" (if-let [t (book/get-trade (get args "id"))]
                    (text-result t)
                    (error-result (str "no event " (get args "id"))))
      "list_positions" (text-result (book/list-positions))
      "check_trade_message" (text-result (book/check-trade-message (json/generate-string args)))
      (throw (ex-info "Unknown tool" {:code -32602 :message (str "Unknown tool: " name)})))))

(defn- negotiate [requested]
  (if (contains? protocol-versions requested)
    requested
    default-protocol))

(defn- initialize [params]
  {:protocolVersion (negotiate (get params "protocolVersion"))
   :capabilities {:tools {:listChanged false}
                  :prompts {:listChanged false}}
   :serverInfo {:name "borsu" :version "0.1.0"}
   :instructions "Read-only trade book. Call borsu_howto with summarize_this_project first."})

(defn- rpc-result [id result]
  {:jsonrpc "2.0" :id id :result result})

(defn- rpc-error [id code message]
  {:jsonrpc "2.0" :id id :error {:code code :message message}})

(defn handle
  "One JSON-RPC message -> {:status n :body map-or-nil}."
  [msg]
  (let [id (get msg "id")
        method (get msg "method")
        params (or (get msg "params") {})
        notification? (nil? id)]
    (try
      (cond
        notification?
        {:status 202 :body nil}

        (= method "initialize")
        {:status 200 :body (rpc-result id (initialize params))}

        (= method "ping")
        {:status 200 :body (rpc-result id {})}

        (= method "tools/list")
        {:status 200 :body (rpc-result id {:tools (tools)})}

        (= method "tools/call")
        {:status 200 :body (rpc-result id (call-tool (get params "name") (get params "arguments")))}

        (= method "prompts/list")
        {:status 200
         :body (rpc-result id {:prompts [{:name "summarize_this_project"
                                          :description "One page about this group. Works offline."
                                          :arguments []}]})}

        (= method "prompts/get")
        (if (= "summarize_this_project" (get params "name"))
          {:status 200
           :body (rpc-result id {:description "One page about this group."
                                 :messages [{:role "user"
                                             :content {:type "text"
                                                       :text (howto/summarize-this-project)}}]})}
          {:status 200 :body (rpc-error id -32602 "Unknown prompt")})

        :else
        {:status 200 :body (rpc-error id -32601 (str "Method not found: " method))})
      (catch clojure.lang.ExceptionInfo e
        {:status 200 :body (rpc-error id (or (:code (ex-data e)) -32603) (ex-message e))})
      (catch Exception e
        {:status 200 :body (rpc-error id -32603 (.getMessage e))}))))

(defn allowed-origin?
  "DNS-rebinding guard. A missing Origin is allowed for local clients."
  [origin]
  (or (str/blank? origin)
      (boolean (re-matches #"https?://(127\.0\.0\.1|localhost|\[::1\])(:[0-9]+)?" origin))))
