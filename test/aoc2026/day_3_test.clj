(ns aoc2026.day-3-test
  (:require  [clojure.test :as t]
             [aoc2026.core :as c]
             [aoc2026.day-3 :as sut]
             [clojure.string :as str]))

(t/deftest part-1-examples-test
  (t/are [grid] (= 0 (sut/part-1 (str/trim grid)))
    ""
    "#")

  (t/are [grid] (= 1 (sut/part-1 (str/trim grid)))
    "
##
##"
    "
#...#
.....
.....
.....
#...#"
    "
.#..#
.....
.....
.#..#
....."
    "
.....
.....
.##..
.##..
....."
    "
#.###
.##.#
##.##
.#.#.
.##.#")

  (t/are [grid] (= 2 (sut/part-1 (str/trim grid)))
    "
#..#
.##.
.##.
#..#"
    "
#...#
.....
..#.#
.....
#.#.#"
    "
#...#..
.......
..#...#
.......
#...#..
.......
..#...#"
    "
.##..
.##.#
.....
#.##.
..##.")

  (t/are [grid] (= 5 (sut/part-1 (str/trim grid)))
    "
#.#.#
.....
#.#.#
.....
#.#.#"
    )

  (t/are [grid] (= 30 (sut/part-1 (str/trim grid)))
    "
#####
#####
#####
#####
#####"
))

(t/deftest part-1-test
  (t/is (= 349 (->> "day-3.txt"
                     c/read-resource
                     sut/part-1))))

(t/deftest square-coords-test
  (t/are [expected size c]
      (= expected (sut/square-coords size c))
    #{[0 0] [0 1] [1 1] [1 0]} 1 [0 0]
    #{[0 0] [0 2] [2 2] [2 0]} 2 [0 0]
    #{[0 0] [0 5] [5 5] [5 0]} 5 [0 0]
    ))

(t/deftest skew-coords-test
  (t/are [expected size step c]
      (= expected (sut/skew-coords size step c))
    #{[0 0] [0 4] [4 4] [4 0]} 4 0 [0 0]
    #{[0 0] [1 3] [4 2] [3 -1]} 4 1 [0 0]
    #{[0 0] [2 2] [4 0] [2 -2]} 4 2 [0 0]
    #{[0 0] [3 1] [4 -2] [1 -3]} 4 3 [0 0]
    )

  (t/is (thrown-with-msg? RuntimeException #"step must be less than size"
                          (sut/skew-coords 1 1 [0 0])))
  )

(t/deftest part-2-examples-test
    (t/are [grid] (= 0 (sut/part-2 (str/trim grid)))
      ""
      "#")

    (t/are [grid] (= 1 (sut/part-2 (str/trim grid)))
    "
#...#
.....
.....
.....
#...#"
    "
.#...
....#
.....
#....
...#."
    "
..#..
.....
#...#
.....
..#.."
    "
....#..
.......
#......
.......
......#
.......
..#...."

)

  (t/are [grid] (= 6 (sut/part-2 (str/trim grid)))
    "
#..#..#
.......
.......
#..#..#
.......
.......
#..#..#"
    "
..#....
....#..
.#....#
...#...
#....#.
..#....
....#.."
    )

  (t/are [grid] (= 5 (sut/part-2 (str/trim grid)))
    "
#.###
.##.#
##.##
.#.#.
.##.#"
    )

  (t/are [grid] (= 196 (sut/part-2 (str/trim grid)))
    "
#######
#######
#######
#######
#######
#######
#######
"
    ))

(t/deftest part-2-test
  (t/is (= 1862 (->> "day-3.txt"
                     c/read-resource
                     sut/part-2))))

