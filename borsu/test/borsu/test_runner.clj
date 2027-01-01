(ns borsu.test-runner
  (:require [clojure.test :as t]
            borsu.book-test
            borsu.http-test))

(defn -main [& _]
  (let [{:keys [fail error]} (t/run-tests 'borsu.book-test 'borsu.http-test)]
    (System/exit (if (zero? (+ fail error)) 0 1))))
