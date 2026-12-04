(ns aoc2026.day-2
  (:require [aoc2026.core :as c]
            [clojure.string :as str]
            [taoensso.telemere :as tel]))

(defn step-path [path curr dest]
  (->> path
       (drop-while (complement #{curr}))
       rest
       (take-while (complement #{dest}))
       reverse
       (cons dest)
       reverse))

(defn part-1 [input]
  (let [path-cycle (map (comp keyword str) (take 12 (cycle "roygbv")))]
    (->> input
         str/trim
         (map (comp keyword str))
         (cons :r)
         (partition 2 1)
         frequencies
         (map (fn [[[s e] f]] [(count (step-path path-cycle s e)) f]))
         (map (fn [[d c]] (* d c)))
         (reduce +))))

(defn part-2 [input])

(comment

  (->> "day-2.txt"
       c/read-resource
       part-1)
  ;; => 3840









  )
