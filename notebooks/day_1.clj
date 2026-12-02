(ns day-1
  (:require [aoc2026.core :as c]))

;; # day 1

;; part 1
(->> "day-1.txt"
     c/read-resource
     c/read-lines
     (mapv parse-long)
     frequencies
     (sort-by second)
     reverse
     (take 3)
     (map first)
     (reduce *))

;; part 2
(->> "day-1.txt"
     c/read-resource
     c/read-lines
     (mapv parse-long)
     frequencies
     (sort-by second)
     (take 3)
     (map first)
     (reduce *))
