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

(defn- walk-path
  [path-cycle input]
  (->> input
       (partition 2 1)
       frequencies
       (map (fn [[[s e] f]] [(count (step-path path-cycle s e)) f]))
       (map (fn [[d c]] (* d c)))
       (reduce +)
       ))

(defn part-1 [input]
  (let [path-cycle (map (comp keyword str) (take 12 (cycle "roygbv")))]
    (->> input
         (map (comp keyword str))
         (cons :r)
         (walk-path path-cycle)
         )))

(defn part-2 [input]
  (let [path-cycle (map (comp keyword str) (take 12 (cycle "roygbv")))
        sorted-list [:r :v :b :g :y :o]
        freqs (->> input
                         (map (comp keyword str))
                         (cons :r)
                         frequencies)]
    (->> sorted-list
         (reduce
          (fn [acc color] (concat acc (repeat (or (freqs color) 0) color)))
          [])
         (walk-path path-cycle)
         )))

(comment

  (->> "day-2.txt"
       c/read-resource
       str/trim
       part-1)
  ;; => 3840

  (->> "day-2.txt"
       c/read-resource
       str/trim
       part-2)
  ;; => 6493






  )
