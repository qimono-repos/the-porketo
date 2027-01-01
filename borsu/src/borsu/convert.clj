(ns borsu.convert
  "Turn MongoDB values into plain Clojure data. Decimals become text with
  toPlainString, never a float and never scientific notation."
  (:import (java.math BigDecimal)
           (java.time Instant)
           (java.util Date List Map)
           (org.bson Document)
           (org.bson.types Decimal128 ObjectId)))

(defn decimal-text
  "Decimal128, BigDecimal or decimal text -> plain text. A float is refused."
  [x]
  (cond
    (nil? x) nil
    (instance? Decimal128 x) (.toPlainString (.bigDecimalValue ^Decimal128 x))
    (instance? BigDecimal x) (.toPlainString ^BigDecimal x)
    (or (instance? Double x) (instance? Float x))
    (throw (ex-info "a float is not allowed" {:value x}))
    (map? x) (decimal-text (or (:$numberDecimal x) (get x "$numberDecimal")))
    (string? x) x
    (integer? x) (str x)
    (ratio? x) (.toPlainString (.stripTrailingZeros (bigdec x)))
    :else (throw (ex-info "not a decimal" {:value x :class (class x)}))))

(defn- kw [k]
  (cond
    (keyword? k) k
    (string? k) (keyword k)
    :else (keyword (str k))))

(defn from-bson
  "Document, Decimal128, Date and lists -> Clojure maps, text and vectors."
  [x]
  (cond
    (nil? x) nil
    (instance? Document x) (from-bson (into {} ^Document x))
    (instance? Map x) (into {} (map (fn [[k v]] [(kw k) (from-bson v)]) x))
    (instance? List x) (mapv from-bson x)
    (sequential? x) (mapv from-bson x)
    (instance? Decimal128 x) (decimal-text x)
    (instance? BigDecimal x) (decimal-text x)
    (instance? Date x) (str (.toInstant ^Date x))
    (instance? Instant x) (str x)
    (instance? ObjectId x) (str x)
    (or (instance? Double x) (instance? Float x))
    (throw (ex-info "a float is not allowed" {:value x}))
    :else x))
