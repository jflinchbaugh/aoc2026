(ns aoc2026.day-4-test
  (:require  [clojure.test :as t]
             [aoc2026.core :as c]
             [aoc2026.day-4 :as sut]
             [clojure.string :as str]))

(t/deftest step-mod-test
  (t/is (= [#{:a :b :c}] (sut/step-mod [:a :b :c] 1)))
  (t/is (= [#{:a :c} #{:b}] (sut/step-mod [:a :b :c] 2)))
  (t/is (= [#{:a} #{:b} #{:c}] (sut/step-mod [:a :b :c] 3))))

(t/deftest cycles?-test
  (t/is (not (sut/cycles? [:a :b :c] 1)))
  (t/is (not (sut/cycles? [:a :b :c] 2)))
  (t/is (sut/cycles? [:a :b :c] 3))

  (t/is (sut/cycles? [:a :a :a] 1)))

(t/deftest cost-test
  (t/is (= 2 (sut/cost [:a :b :? :b])))
  (t/is (= 1 (sut/cost [:a])))
  (t/is (= 1 (sut/cost [:?])))
  (t/is (= 1 (sut/cost [:a :?]))))

(t/deftest part-1-test
  (t/is (= 8157 (->> "day-4.txt"
                  c/read-resource
                  sut/part-1))))

(t/deftest part-2-test
  (t/is (= 1675 (->> "day-4.txt"
                     c/read-resource
                     sut/part-2))))
