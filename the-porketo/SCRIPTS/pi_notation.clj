(ns pi-notation
  "Read and write THE-PORKETO's exact notation: (46 + 1/2)π.

  The stored text is plain Unicode. 1 USD = π, so the number in front of π is
  the amount in USD, and 1 unit is (1/4)π. Clojure has exact fractions built in
  (type 3/4 and you get 3/4), so nothing here is ever rounded.

  Terminal, from the SCRIPTS folder:
    bb pi_notation.clj                    demo, a Markdown report
    bb pi_notation.clj \"(46 + 1/2)π\"      one expression
    bb pi_notation.clj harvest 89 80      worth 89, anchor 80
    bb test                               tests

  REPL: start `bb repl` (or `clojure`) in this folder, then
    (require '[pi-notation :as p] :reload)
  and try the lines in the comment at the end of this file."
  (:require [clojure.string :as str]))

(def unit "One unit in USD, from 1 January 2027." 1/4)

(def friendly
  "The easy angles of the half circle, as parts of π, largest first."
  [5/6 3/4 2/3 1/2 1/3 1/4 1/6 0])

(defn- refuse [& words]
  (throw (ex-info (apply str words) {:type ::refused})))

;; ---- numbers in

(defn exact
  "A whole number, a ratio, a decimal such as 0.75M, or text (\"0.75\", \"3/4\"),
  as an exact fraction. A float is refused: 0.1 as a float is not one tenth."
  [x]
  (cond
    (or (integer? x) (ratio? x)) x
    (decimal? x) (rationalize x)
    (string? x) (let [[_ n d] (re-matches #"(-?\d+)(?:/(\d+))?" x)]
                  (cond
                    (and d (zero? (bigint d))) (refuse "cannot divide by 0: " x)
                    n (/ (bigint n) (bigint (or d "1")))
                    (re-matches #"-?\d+\.\d+" x) (rationalize (bigdec x))
                    :else (refuse "not a number: " (pr-str x))))
    :else (refuse "not exact: " (pr-str x) ". Pass text, such as \"0.75\"")))

(defn- whole-part [v] (bigint (quot v 1)))

;; ---- a small parser. Regular expressions cut the text into pieces;
;; ---- the functions below put the pieces together. No eval, so text from
;; ---- the database can never run as code.
;; An expression becomes a polynomial in π: {power coefficient}.
;; Each function takes the remaining pieces and returns [value remaining].

(defn- clean [p] (into {} (remove (comp zero? val)) p))
(defn- add [a b] (clean (merge-with + a b)))
(defn- mul [a b]
  (let [r (clean (apply merge-with + {} (for [[i x] a, [j y] b] {(+ i j) (* x y)})))]
    (if (some #(> % 20) (keys r)) (refuse "power too large") r)))

(defn- pieces [text]
  (when (> (count text) 200) (refuse "expression too long"))
  (when (re-find #"\d\s*[.,]\s*\d" text)
    (refuse "no decimals in the notation: " text ". Write 46 + 1/2, not 46.5"))
  (let [s (reduce (fn [s [a b]] (str/replace s a b)) text
                  [["pi" "π"] ["−" "-"] ["×" "*"] ["·" "*"] ["²" "^2"] ["³" "^3"]])]
    (when-not (re-matches #"[0-9π+\-*/^()\s]*" s) (refuse "unknown symbol in " (pr-str text)))
    (re-seq #"[0-9]+|[π+\-*/^()]" s)))

(defn- digits? [t] (boolean (and t (re-matches #"[0-9]+" t))))

(declare sum)

(defn- atom* [[t & more]]
  (cond
    (= t "(") (let [[v [close & more]] (sum more)]
                (if (= close ")") [v more] (refuse "a bracket is not closed")))
    (= t "π") [{1 1} more]
    (digits? t) [(clean {0 (bigint t)}) more]
    :else (refuse "cannot read this expression")))

(defn- power [ts]
  (let [[v [op n & more :as after]] (atom* ts)]
    (cond
      (not= op "^") [v after]
      (and (digits? n) (<= (bigint n) 20)) [(reduce mul {0 1} (repeat (parse-long n) v)) more]
      :else (refuse "powers must be whole numbers up to 20"))))

(defn- signed [[t & more :as ts]]
  (case t
    "+" (signed more)
    "-" (let [[v more] (signed more)] [(mul {0 -1} v) more])
    (power ts)))

(defn- product [ts]
  (loop [[v [t & more :as ts]] (signed ts), divided? false]
    (cond
      (contains? #{nil "+" "-" ")"} t) [v ts]
      (= t "*") (let [[w more] (signed more)] (recur [(mul v w) more] false))
      (= t "/") (let [[w more] (signed more)]
                  (if (= [0] (keys w))
                    (recur [(mul v {0 (/ 1 (w 0))}) more] true)
                    (refuse "can only divide by a number other than 0")))
      divided? (refuse "ambiguous. Write (1/2)π, with brackets")
      (digits? t) (refuse "cannot read this expression")
      :else (let [[w more] (power ts)] (recur [(mul v w) more] false)))))

(defn- sum [ts]
  (loop [[v [t & more :as ts]] (product ts)]
    (case t
      "+" (let [[w more] (product more)] (recur [(add v w) more]))
      "-" (let [[w more] (product more)] (recur [(add v (mul {0 -1} w)) more]))
      [v ts])))

(defn parse
  "Text -> polynomial in π. \"(3/4)π\" -> {1 3/4}, \"(π + 1)²\" -> {2 1, 1 2, 0 1}."
  [text]
  (let [[v more] (sum (pieces text))]
    (if (seq more) (refuse "cannot read " (pr-str text)) v)))

(defn usd
  "Stored text -> exact USD. The turns are kept: 80π is 80, not 0."
  [text]
  (let [p (parse text)]
    (if (every? #{1} (keys p))
      (get p 1 0)
      (refuse "not an amount of money: " (pr-str text) ". It must be a number times π"))))

;; ---- text out

(defn- parts [v] (let [w (whole-part v)] [w (- v w)]))

(defn number
  "9/2 -> \"4 + 1/2\". Never a decimal."
  [v]
  (let [v (exact v), [w r] (parts (abs v))
        s (str/join " + " (cond-> [] (or (pos? w) (zero? r)) (conj w) (pos? r) (conj r)))]
    (cond (not (neg? v)) s
          (and (pos? w) (pos? r)) (str "−(" s ")")
          :else (str "−" s))))

(defn- wrap [v minus pi open close body]
  (let [v (exact v), a (abs v)]
    (if (zero? v)
      "0"
      (str (when (neg? v) minus)
           (cond (= a 1) pi, (integer? a) (str a pi), :else (str open (body a) close pi))))))

(defn angle
  "USD -> the text we store. 93/2 -> \"(46 + 1/2)π\"."
  [v] (wrap v "−" "π" "(" ")" number))

(defn- frac [r] (str "\\frac{" (numerator r) "}{" (denominator r) "}"))

(defn latex
  "USD -> LaTeX, for Jupyter and Markdown. Made when needed, never stored."
  [v]
  (wrap v "-" "\\pi" "\\left(" "\\right)"
        (fn [a] (let [[w r] (parts a)] (if (pos? w) (str w " + " (frac r)) (frac r))))))

(defn record
  "What the trade book stores for a decided amount."
  [v]
  (let [v (exact v)]
    {:usd   (if (integer? v) {:num v :den 1} {:num (bigint (numerator v)) :den (bigint (denominator v))})
     :theta (angle v)}))

(defn to-type
  "What to type in an app: USD rounded down to the cent, as text."
  [v]
  (let [cents (whole-part (* 100 (exact v)))]
    (str (.movePointLeft (bigdec cents) 2))))

;; ---- the harvest

(defn harvest
  "150% of the gain above the anchor, rounded down to an easy angle. In USD.
  worth: quantity × price now. anchor: what was paid, or what was left after the last harvest.
  Never more than half of the position. Keep the whole dollars, then the largest of
  5/6 3/4 2/3 1/2 1/3 1/4 1/6 that fits."
  [worth anchor]
  (let [worth (exact worth), gain (- worth (exact anchor))]
    (if (pos? gain)
      (let [[whole rest] (parts (min (* 3/2 gain) (/ worth 2)))]
        (+ whole (first (filter #(<= % rest) friendly))))
      0)))

(defn new-anchor
  "What is left after the harvest. Without a harvest the anchor stays."
  [worth anchor]
  (let [h (harvest worth anchor)]
    (if (pos? h) (- (exact worth) h) (exact anchor))))

;; ---- reports

(defn show [v]
  (let [{{:keys [num den]} :usd theta :theta} (record v)]
    (str "stored text  " theta "\nnum, den     " num ", " den "\nUSD          " (number v)
         "\ntype in app  " (to-type v) "\nunits        " (number (/ v unit)) "\nLaTeX        " (latex v))))

(defn report []
  (str/join "\n"
            (concat ["| What | Stored text | Formula | USD | Units |" "|---|---|---|---|---|"]
                    (for [[what v] [["One unit" unit] ["One slot" 3/4] ["One day" 3/2] ["January, 62 slots" 93/2]
                                    ["Eighty dollars" 80] ["Fee of 1/200 on one unit" (/ unit 200)]
                                    ["Harvest: worth 89, anchor 80" (harvest 89 80)]
                                    ["Harvest: worth 88.90, anchor 80" (harvest "88.90" 80)]]]
                      (str "| " what " | `" (angle v) "` | $" (latex v) "$ | " (number v) " | " (number (/ v unit)) " |")))))

(defn table
  "Many harvests as plain lines, to compare with pi_notation.py."
  []
  (str/join "\n" (for [cents (range 7900 9300)
                       :let [h (harvest (/ cents 100) 80)]]
                   (str/join " | " [cents (angle h) (number h) (latex h) (to-type h)]))))

(defn run [args]
  (cond
    (empty? args) (report)
    (= ["table"] args) (table)
    (= "harvest" (first args)) (if (= 3 (count args))
                                 (show (harvest (nth args 1) (nth args 2)))
                                 (refuse "use: harvest WORTH ANCHOR"))
    :else (show (usd (str/join " " args)))))

(defn -main [& args]
  (try
    (println (run args))
    (catch clojure.lang.ExceptionInfo e
      (binding [*out* *err*] (println "Error:" (ex-message e)))
      (System/exit 1))))

(when (= *file* (System/getProperty "babashka.file"))
  (apply -main *command-line-args*))

(comment ; put the cursor on a line and evaluate it
  (+ 1/4 1/2)                  ; 3/4, one unit and two units are a slot
  (harvest 89 80)              ; 27/2
  (new-anchor 89 80)           ; 151/2
  (angle (harvest 89 80))      ; "(13 + 1/2)π"
  (record 9/2)                 ; {:usd {:num 9N, :den 2N}, :theta "(4 + 1/2)π"}
  (latex 9/2)
  (usd "(46 + 1/2)π")          ; 93/2
  (parse "(π + 1)²")           ; {2 1, 1 2, 0 1}
  (map #(harvest % 80) [81 82 83 84]))
