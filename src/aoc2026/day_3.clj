(ns aoc2026.day-3
  (:require [aoc2026.core :as c]
            [clojure.string :as str]
            [aoc2026.day-1 :as d]))

(defn square-coords [size c]
  (skew-coords size 0 c))

(defn skew-coords [size step upper-left]
  (when (>= step size)
    (throw (ex-info "step must be less than size" {})))
  (let [[al ac] upper-left
        [bl bc] [(+ al step) (+ ac (- size step))]
        [cl cc] [(+ (- size step) bl) (- bc step)]
        [dl dc] [(- cl step) (- cc (- size step))]]
    #{[al ac] [bl bc] [cl cc] [dl dc]}))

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
  (let [g (->> input
               c/parse-grid
               (filter (fn [[c _ _]] (#{\#} c)))
               (map rest))
        size (reduce max 1 (flatten g))
        candidates (for [c g
                         s (range 1 (inc size))
                         turn (range s)]
                     (skew-coords s turn c))
        in-grid? (set g)]
    (->> candidates
         (filter (fn [c] (->> c
                           vec
                           flatten
                           (every? (fn [x] (<= 0 x size))))))
         (filter (fn [cand] (every? in-grid? cand)))
         count
         ))
  )

(comment

  (->> "day-3.txt"
       c/read-resource
       part-1)

  (->> "day-3.txt"
       c/read-resource
       part-2))
