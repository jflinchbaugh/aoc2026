(ns aoc2026.core-test
  (:require [sample :as sample]
            [taoensso.telemere :as tel]
            [clojure.test :as t]
            [aoc2026.core :as sut]))

(t/deftest helpers-test
  (t/testing "line, block, and integer parsing helpers"
    (t/is (= [] (sut/read-lines "")))
    (t/is (= ["a" "b"] (sut/read-lines "a\nb\n")))
    (t/is (= ["1\n2" "3"]
                             (sut/split-blocks "1\n2\n\n3\n")))
    (t/is (= [10 -3 42]
                             (sut/parse-longs "x=10, y=-3, z=42"))))
  (t/testing "grid helpers"
    (t/is (= 6 (sut/manhattan [1 2] [4 -1])))
    (t/is (= #{[0 1] [2 1] [1 0] [1 2]}
                             (set (sut/neighbors-4 [1 1]))))))

(t/deftest sample-test
  (t/testing "Sample notebook summary calculations"
    (let [input (sut/read-resource "sample.txt")]
      (t/is (= 24000 (sample/max-group-total input)))
      (t/is (= 45000 (sample/top-3-total input))))))

(t/deftest logging-interop-test
  (t/testing "SLF4J and tools.logging route to Telemere"
    (let [interop (tel/check-interop)]
      (t/is
       (true? (get-in interop [:slf4j :telemere-receiving?])))
      (t/is
       (true? (get-in interop [:tools-logging :telemere-receiving?]))))))
