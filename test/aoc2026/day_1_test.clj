(ns aoc2026.day-1-test
  (:require  [clojure.test :as t]
             [aoc2026.core :as c]
             [aoc2026.day-1 :as sut]))

(t/deftest day-1-test
  (t/testing "part 1"
    (t/is (= 239018234 (sut/part-1 (c/read-resource "day-1.txt")))))

  (t/testing "part 2"
    (t/is (= 136246968 (sut/part-2 (c/read-resource "day-1.txt")))))
  (t/testing "part 2"))
