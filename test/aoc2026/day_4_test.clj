(ns aoc2026.day-4-test
  (:require  [clojure.test :as t]
             [aoc2026.core :as c]
             [aoc2026.day-4 :as sut]
             [clojure.string :as str]))

(t/deftest colors-match-test
  (t/are [pattern barcode] (sut/colors-match pattern barcode)
    [:a] [:a]
    [:a] [:a :a]
    [:a] [:?]
    [:a] [:a :a :?]
    [:a :a] [:a :a :?]
    )

  (t/are [a b] (not (sut/colors-match a b))
    [:a] [:a :b]
    [:b] [:a :b]
    [:b :a] [:a :b]
    ))

(t/deftest min-pattern-test
  (t/are [expected barcode] (= expected (sut/min-pattern barcode))
    [:r :g :b] "rgbrgbrgbr"
    [:v :r] "?rv"
    [:o :v :y :v :o] "o??v???y"
    [:b :v :b :g] "??bg?v??"
    [:b] "??b?????"
    [:r] "???"))

(t/deftest part-1-test
  (t/is (= 8157 (->> "day-4.txt"
                  c/read-resource
                  sut/part-1))))

#_(t/deftest part-2-test
  (t/is (= 8157 (->> "day-4.txt"
                     c/read-resource
                     sut/part-2))))

