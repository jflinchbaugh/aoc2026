(ns aoc2026.day-3
  (:require [aoc2026.core :as c]
            [clojure.string :as str]
            [aoc2026.day-1 :as d]))

(defn square-coords [size [l c]]
  #{[l c]
   [l (+ size c)]
   [(+ size l) c]
   [(+ size l) (+ size c)]})

(defn rotate [step square]
  (-> square
      sort))

(defn part-1 [input]
  (let [g (->> input
               c/parse-grid
               (filter (fn [[c _ _]] (#{\#} c)))
               (map rest))
        size (reduce max 1 (flatten g))
        candidates (for [c g
                         s (range 1 (inc size))]
                     (square-coords s c))]
    (->> candidates
         (filter (fn [cand] (every? (set g) cand)))
         count)))

(defn part-2 [input]
  )

(comment

  (->> "day-3.txt"
       c/read-resource
       part-1)

  (->> "day-3.txt"
       c/read-resource
       part-2))
