(ns borsu.http
  (:require [borsu.book :as book]
            [borsu.graphql :as graphql]
            [borsu.mcp :as mcp]
            [cheshire.core :as json]
            [clojure.string :as str]
            [org.httpkit.server :as hk]))

(defn- json-response
  ([status body] (json-response status body {}))
  ([status body headers]
   {:status status
    :headers (merge {"Content-Type" "application/json; charset=utf-8"} headers)
    :body (if (string? body) body (json/generate-string body))}))

(defn- read-body [req]
  (when-let [b (:body req)]
    (slurp b)))

(defn- header [req name]
  (get-in req [:headers (str/lower-case name)]))

(defn- graphql-handler [req]
  (let [raw (read-body req)
        payload (if (str/blank? raw) {} (json/parse-string raw))
        query (or (get payload "query") "")
        variables (into {} (map (fn [[k v]] [(keyword k) v]) (or (get payload "variables") {})))
        result (graphql/execute query variables)]
    (json-response 200 result)))

(defn- mcp-handler [req]
  (let [origin (header req "origin")]
    (cond
      (not (mcp/allowed-origin? origin))
      (json-response 403 {:jsonrpc "2.0" :error {:code -32000 :message "Origin not allowed"}})

      (= :get (:request-method req))
      {:status 405 :headers {"Allow" "POST"} :body ""}

      (not= :post (:request-method req))
      {:status 405 :headers {"Allow" "POST"} :body ""}

      :else
      (let [raw (read-body req)
            msg (json/parse-string raw)
            {:keys [status body]} (mcp/handle msg)]
        (if (nil? body)
          {:status status :headers {} :body ""}
          (json-response status body))))))

(defn handler [req]
  (let [uri (:uri req)
        method (:request-method req)]
    (try
      (cond
        (and (= uri "/health") (= method :get))
        (json-response 200 (book/health))

        (and (= uri "/ready") (= method :get))
        (let [r (book/ready)]
          (json-response (if (= "ready" (:status r)) 200 503) r))

        (and (= uri "/graphql") (= method :post))
        (graphql-handler req)

        (= uri "/mcp")
        (mcp-handler req)

        :else
        (json-response 404 {:error "not found"}))
      (catch Exception e
        (json-response 500 {:error (.getMessage e)})))))

(defn start [{:keys [host port]}]
  (hk/run-server handler {:ip host :port port :legacy-return-value? false}))
