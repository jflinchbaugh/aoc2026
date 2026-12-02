(ns aoc2026.day-1
  (:require [aoc2026.core :as c]))

(defn part-1 [text]
  (->> text
       c/read-lines
       (mapv parse-long)
       frequencies
       (sort-by second)
       reverse
       (take 3)
       (map first)
       (reduce *)))

(defn part-2 [text]
  (->> text
       c/read-lines
       (mapv parse-long)
       frequencies
       (sort-by second)
       (take 3)
       (map first)
       (reduce *)))

(comment
  (->> "day-1.txt"
       c/read-resource
       part-1)
  ;; => 239018234

  (->> "day-1.txt"
       c/read-resource
       part-2)
  ;; => 136246968
  )
