(ns day-1
  (:require [scicloj.kindly.v4.kind :as kind]
            [scicloj.tableplot.v1.plotly :as plotly]
            [tablecloth.api :as tc]
            [aoc2026.core :as util]))

;; # day 1

(defn parse-groups
  "Parse blank-line-delimited groups of integers."
  [text]
  (mapv parse-long (util/read-lines text)))

;; part 1
(->> "day-1.txt"
     util/read-resource
     parse-groups
     frequencies
     (sort-by second)
     reverse
     (take 3)
     (map first)
     (reduce *))

;; part 2
(->> "day-1.txt"
     util/read-resource
     parse-groups
     frequencies
     (sort-by second)
     (take 3)
     (map first)
     (reduce *))
