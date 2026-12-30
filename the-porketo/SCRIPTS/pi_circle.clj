(ns pi-circle
  "Draw the circular cheat sheet as SVG, in a light and a dark version.
    bb circle        writes ../protocols/pi-circle-light.svg and -dark.svg"
  (:require [clojure.string :as str]
            [pi-notation :as p]))

(def themes
  {:light {:bg "#ffffff" :ink "#1f2328" :soft "#59636e" :line "#d1d9e0" :third "#0969da" :unit "#bc4c00" :fill "#ddf4ff"}
   :dark  {:bg "#0d1117" :ink "#f0f6fc" :soft "#9198a1" :line "#3d444d" :third "#58a6ff" :unit "#f0883e" :fill "#12263f"}})

(def stops "The 16 easy angles of one full turn, in USD (1 USD = π)."
  (sort (distinct (concat (map #(/ % 6) (range 12)) (map #(/ % 4) (range 8))))))

(def cx 450) (def cy 470) (def r 285)

(defn- at [v radius]
  (let [a (* Math/PI (double v))]
    [(+ cx (* radius (Math/cos a))) (- cy (* radius (Math/sin a)))]))

(defn- f [x] (String/format java.util.Locale/ROOT "%.1f" (into-array Object [(double x)])))

(defn- text [[x y] size color anchor weight s]
  (str "<text x='" (f x) "' y='" (f y) "' font-size='" size "' fill='" color "' text-anchor='" anchor
       "' font-weight='" weight "'>" s "</text>"))

(defn- line [[x1 y1] [x2 y2] color width]
  (str "<line x1='" (f x1) "' y1='" (f y1) "' x2='" (f x2) "' y2='" (f y2)
       "' stroke='" color "' stroke-width='" width "'/>"))

(defn- plural [v] (if (< 0 v 101/100) " unit" " units"))

(defn svg [{:keys [bg ink soft third unit fill] :as t}]
  (str/join
   "\n"
   (concat
    [(str "<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 900 880' role='img' "
          "font-family='-apple-system, Segoe UI, Helvetica, Arial, sans-serif'>")
     "<title>Unit circle: angle, stored text, USD to type and units</title>"
     (str "<rect width='900' height='880' rx='12' fill='" bg "'/>")
     (text [cx 48] 26 ink "middle" 700 "One turn of the circle is 2 USD")
     (text [cx 76] 16 soft "middle" 400 "1 USD = π · 1 unit = π/4 · a slot is 3 units")
     (str "<path d='M" (+ cx r) " " cy " A" r " " r " 0 0 0 " (- cx r) " " cy " Z' fill='" fill "'/>")
     (str "<circle cx='" cx "' cy='" cy "' r='" r "' fill='none' stroke='" ink "' stroke-width='2.5'/>")]
    (for [v stops] (line [cx cy] (at v r) (:line t) 1))
    (mapcat
     (fn [v]
       (let [unit? (integer? (* 4 v))
             color (if unit? unit third)
             [px py] (at v r)
             [lx ly] (at v (+ r 24))
             c (Math/cos (* Math/PI (double v)))
             anchor (cond (> c 0.1) "start" (< c -0.1) "end" :else "middle")
             ;; top and bottom labels need their two lines clear of the rim
             ly (cond (= v 1/2) (- ly 22) (= v 3/2) (+ ly 14) :else ly)
             [dx dy] (at v (- r 30))
             units (/ v p/unit)]
         [(str "<circle cx='" (f px) "' cy='" (f py) "' r='" (if unit? 7 5) "' fill='" color "'/>")
          (text [dx (+ dy 4)] 12 soft "middle" 400 (str (* 180 v) "°"))
          (text [lx ly] 19 color anchor 700 (p/angle v))
          (text [lx (+ ly 19)] 13.5 ink anchor 400
                (str (p/to-type v) " USD · " (p/number units) (plural units)))]))
     stops)
    [(text [cx (- cy 62)] 15 ink "middle" 600 "harvest fractions")
     (text [cx (- cy 42)] 13 soft "middle" 400 "the upper half, up to π")
     (text [cx (+ cy 56)] 13 soft "middle" 400 "a second dollar,")
     (text [cx (+ cy 74)] 13 soft "middle" 400 "then the next turn")
     (str "<circle cx='300' cy='856' r='7' fill='" unit "'/>")
     (text [314 861] 14 ink "start" 400 "whole units (π/4)")
     (str "<circle cx='480' cy='856' r='5' fill='" third "'/>")
     (text [492 861] 14 ink "start" 400 "thirds and sixths")
     "</svg>"])))

(defn -main [& _]
  (doseq [[k t] themes]
    (spit (str "../protocols/pi-circle-" (name k) ".svg") (str (svg t) "\n")))
  (println "wrote ../protocols/pi-circle-light.svg and pi-circle-dark.svg"))
