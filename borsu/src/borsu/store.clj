(ns borsu.store
  "Read the trade book. The live store talks to MongoDB. Tests use memory."
  (:require [borsu.convert :as c])
  (:import (com.mongodb.client MongoClients MongoClient)
           (org.bson Document)))

(defprotocol Store
  (ping [this])
  (all-trades [this])
  (close-store [this]))

(defn- sort-id [trades]
  (sort-by :id trades))

(defrecord MemoryStore [trades]
  Store
  (ping [_] true)
  (all-trades [_] (sort-id (map c/from-bson trades)))
  (close-store [_] nil))

(defn memory [trades]
  (->MemoryStore (vec trades)))

(defrecord MongoStore [^MongoClient client db-name]
  Store
  (ping [_]
    (let [db (.getDatabase client db-name)
          result (.runCommand db (Document. "ping" 1))]
      (= 1.0 (double (or (.get result "ok") 0)))))
  (all-trades [_]
    (let [coll (.getCollection (.getDatabase client db-name) "trades_v2")]
      (->> (.find coll)
           (map c/from-bson)
           sort-id
           vec)))
  (close-store [_]
    (.close client)))

(defn mongo
  "Open a client. The URI is never logged."
  [uri db-name]
  (when (and uri (not (.isBlank ^String uri)))
    (->MongoStore (MongoClients/create uri) db-name)))

(defn try-write
  "Used only by the acceptance test: a read-only login must refuse this."
  [^MongoStore store]
  (let [coll (.getCollection (.getDatabase ^MongoClient (:client store) (:db-name store)) "trades_v2")]
    (.insertOne coll (doto (Document.)
                       (.append "_id" "EVT-BORSU-WRITE-TEST")
                       (.append "notes" "must be refused")))))
