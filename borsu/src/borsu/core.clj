(ns borsu.core
  (:require [borsu.book :as book]
            [borsu.http :as http]
            [borsu.store :as store]
            [clojure.string :as str])
  (:gen-class))

(defn- env [k default]
  (let [v (System/getenv k)]
    (if (str/blank? v) default v)))

(defn -main [& _]
  (let [host (env "HOST" "127.0.0.1")
        port (Integer/parseInt (env "PORT" "8090"))
        uri (System/getenv "MONGODB_URI")
        db (env "MONGODB_DATABASE" "the_porketo_db")
        mongo (store/mongo uri db)]
    (when-not (= host "127.0.0.1")
      (binding [*out* *err*]
        (println "borsu binds to 127.0.0.1 only"))
      (System/exit 1))
    (book/set-store! mongo)
    (http/start {:host host :port port})
    (println (str "borsu listening on " host ":" port))
    (.addShutdownHook (Runtime/getRuntime)
                      (Thread. #(when mongo (store/close-store mongo))))))
