(ns aoc2026.day-2-test
  (:require  [clojure.test :as t]
             [aoc2026.core :as c]
             [aoc2026.day-2 :as sut]
             [clojure.string :as str]))

(t/deftest step-path-test
  (t/are [expected start end]
      (=  expected (sut/step-path (cycle "roygbv") start end))
    [\o \y \g \b \v \r] \r \r
    [\y \g \b \v \r \o] \o \o
    [\y \g] \o \g
    [\r \o \y \g] \v \g))

(t/deftest part-1-examples-test
  (t/are [dist pgm] (= dist (sut/part-1 pgm))
    16 "obbvb"
    11 "roygbv"
    30 "vbgyor"
    35 "vvvvvv"
    77 "vvvvvvvvvvvvv"))

(t/deftest part-1-test
  (t/is (= 3840 (->> "day-2.txt"
                     c/read-resource
                     str/trim
                     sut/part-1))))

(t/deftest part-2-test
  (t/is (= 6493 (->> "day-2.txt"
                     c/read-resource
                     str/trim
                     sut/part-2))))

