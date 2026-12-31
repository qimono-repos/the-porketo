(ns pi-notation-test
  (:require [clojure.test :refer [deftest is are run-tests]]
            [pi-notation :as p]))

(deftest text
  (are [v s] (and (= s (p/angle v)) (= v (p/usd s)))
    93/2 "(46 + 1/2)π", 3/4 "(3/4)π", 1/4 "(1/4)π", 1/6 "(1/6)π", 1 "π", 80 "80π", 0 "0"
    -1 "−π", -93/2 "−(46 + 1/2)π", 1/800 "(1/800)π"))

(deftest round-trip
  (is (every? #(= % (p/usd (p/angle %)))
              (for [n (range -300 300), d [1 3 4 6 10 800]] (/ n d)))))

(deftest other-ways-to-write-it
  (are [s] (= 3/4 (p/usd s))
    "3π/4" "3*pi/4" "(3/4) × π" "π × 3/4" "(1/2 + 1/4)π" "π − π/4" "3(1/4)π")
  (is (= {2 1, 1 2, 0 1} (p/parse "(π + 1)²"))))

(deftest refused
  (doseq [s ["46.5π" "46,5π" "1/2π" "π/0" "π/(1 − 1)" "1/π" "" "()" "(3/4π" "3 4π" "(System/exit 0)"
             "#=(+ 1 1)" "e" "π^99" "2π)" "3/4" "π²" "p" "ip" (apply str (repeat 300 "9"))]]
    (is (thrown? clojure.lang.ExceptionInfo (p/usd s)) s))
  (doseq [x [0.1 true nil "abc" "1/0" "1e5"]]
    (is (thrown? clojure.lang.ExceptionInfo (p/exact x)) (pr-str x))))

(deftest latex-and-record
  (is (= "\\left(46 + \\frac{1}{2}\\right)\\pi" (p/latex 93/2)))
  (is (= "−(46 + 1/2)" (p/number -93/2)))
  (is (= {:usd {:num 3 :den 4} :theta "(3/4)π"} (p/record "0.75")))
  (is (= {:usd {:num 80 :den 1} :theta "80π"} (p/record 80)))
  (is (= 7493/2000000 (* (p/exact "0.7493") 1/200)))
  (are [v s] (= s (p/to-type v)) 1/6 "0.16", 13/3 "4.33", 9/2 "4.50", 80 "80.00"))

(deftest harvest
  (are [worth h] (= h (p/harvest worth 80))
    89 27/2, 86 9, "88.90" 40/3, "81.70" 5/2, 81 3/2, "80.40" 1/2, "80.10" 0, 80 0, 78 0)
  (is (= 1/6 (p/harvest 721/9 80)) "the first harvest, at a gain of 1/9")
  (are [worth a] (= a (p/new-anchor worth 80)) 89 151/2, "80.10" 80, 78 80)
  (is (= 0 (p/harvest 151/2 151/2)) "the same price never harvests twice")
  (is (= 150 (p/harvest 300 100)) "never more than half of the position")
  (is (every? (fn [cents] (let [goal (* 3/2 (- (/ cents 100) 80))]
                            (<= 0 (- goal (p/harvest (/ cents 100) 80)) 1/6)))
              (range 8000 9000))
      "never more than 150% of the gain, and never more than 1/6 below it"))

(defn -main [& _]
  (let [{:keys [fail error]} (run-tests 'pi-notation-test)]
    (System/exit (if (zero? (+ fail error)) 0 1))))
