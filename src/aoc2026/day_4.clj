(ns aoc2026.day-4
  (:require
   [aoc2026.core :as c]
   [clojure.string :as str]
   [clojure.math.combinatorics :as combo]
   [clojure.set :as set]))

;; i finally read the clojure slack to find a working efficient algorithm.
;; i tried not to just count, and instead find the actual pattern.
;; that was ok for part-1, but then part-2 still didn't need actual patterns.

(defn step-mod
  "collect sets of every n items with every offset 0..n"
  [s n]
  (let [sv (vec s)]
    (for [i (range n)]
      (into #{}
            (for [j (range i (count sv) n)
                  :let [c (get sv j)]
                  :when (not= c :?)]
              c)))))

(defn cycles?
  "do the colors cycle in n steps?"
  [colors n]
  (->> (step-mod colors n)
       (every? (complement next))))

(defn cost
  "how long is the pattern that would match the cycle of colors?"
  [colors]
  (->> (iterate inc 1)
       (drop-while (complement (partial cycles? colors)))
       first))

(defn part-1 [input]
  (->> input
       str/split-lines
       (map (partial map (comp keyword str)))
       (map cost)
       (reduce +)))

(defn part-2 [input]
  (->> input
       str/split-lines
       str/join
       (map (comp keyword str))
       cost))

(comment

  (->> "day-4.txt"
       c/read-resource
       part-1
       )
  ;; => 8157


  (->> "day-4.txt"
       c/read-resource
       part-2
       )
  ;; => 1675




  .)

