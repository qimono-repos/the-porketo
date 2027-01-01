(ns borsu.paths
  "Find the member folders without hard-coding the repository name or an
  absolute path. The folder the-porketo keeps its name after the rename."
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn- exists? [f] (.exists (io/file f)))

(defn- walk-up [start]
  (take-while some? (iterate #(.getParentFile ^java.io.File %) start)))

(defn home
  "The borsu folder: BORSU_HOME, else the folder that holds schema.graphql."
  []
  (or (System/getenv "BORSU_HOME")
      (some (fn [^java.io.File dir]
              (let [here (io/file dir "schema.graphql")
                    nested (io/file dir "borsu" "schema.graphql")]
                (cond
                  (.isFile here) (.getAbsolutePath dir)
                  (.isFile nested) (.getAbsolutePath (.getParentFile nested)))))
            (walk-up (.getAbsoluteFile (io/file (System/getProperty "user.dir")))))
      (System/getProperty "user.dir")))

(defn repo-root
  "The monorepo root: the parent of the borsu folder, unless BORSU_REPO is set."
  []
  (or (System/getenv "BORSU_REPO")
      (.getParent (io/file (home)))))

(defn trade-message-dir []
  (or (System/getenv "BORSU_TRADE_MESSAGE")
      (let [dev (io/file (repo-root) "the-porketo" "no-sql" "the_porketo_db" "trade-message")
            deployed (io/file (home) "extra" "trade-message")]
        (.getAbsolutePath (if (exists? deployed) deployed dev)))))

(defn scripts-dir []
  (or (System/getenv "BORSU_SCRIPTS")
      (let [dev (io/file (repo-root) "the-porketo" "SCRIPTS")
            deployed (io/file (home) "extra" "scripts")]
        (.getAbsolutePath (if (exists? deployed) deployed dev)))))

(defn docs-root
  "Where README, AGENTS.md and the wiki live, for the offline summary."
  []
  (let [deployed (io/file (home) "extra" "docs")]
    (if (exists? deployed) (.getAbsolutePath deployed) (repo-root))))

(defn slurp-if [path]
  (let [f (io/file path)]
    (when (.isFile f) (slurp f))))
