(ns aoc2026.day-4
  (:require
   [aoc2026.core :as c]
   [clojure.string :as str]
   [clojure.math.combinatorics :as combo]
   [clojure.set :as set]))

(defn color-matches [a b]
  (boolean (or (some #{:?} [a b]) (= a b))))

(defn colors-match [pattern barcode]
  (let [color-checks (map
                      (fn [a' b'] (color-matches a' b'))
                      (cycle pattern)
                      barcode)]
    (every? true? color-checks)))

(defn make-patterns [max-length colors]
  (->> max-length
       inc
       (range 1)
       (mapcat
        (partial
         combo/permuted-combinations
         (take (* max-length (count colors))
               (cycle colors))))
       (filter (fn [c] (set/intersection (set colors) (set c))))))

(defn min-pattern [barcode]
  (let [parsed (->> barcode
                    (map (comp keyword str)))
        length (count parsed)
        present-colors (->> parsed set (remove #{:?}))]
    (cond
      (zero? (count present-colors)) '(:r)
      (= 1 (count present-colors)) present-colors
      :else
      (let [patterns (make-patterns length present-colors)]
        (->> patterns
             (filter (fn [pattern] (colors-match pattern parsed)))
             (first))))))

(defn part-1 [input]
  (->> input
       str/split-lines
       (map min-pattern)
       (map count)
       (reduce + 0)))

(defn part-2 [input]
  (->> input
       str/split-lines
       (take 6)
       str/join
       min-pattern
       ))


(comment

  (make-patterns 5 [:a :b])

  (->> "day-4.txt"
       c/read-resource
       part-1)

  (->> "day-4.txt"
       c/read-resource
       part-2))
