(ns tompierce.tuples-test
  (:require [tompierce.tuples :as sut]
            [clojure.test :as t]))

(t/deftest tuples-test
  (t/testing "A tuple with w=1.0 is a point"
    (let [tuple (sut/tuple 4.3 -4.2 3.1 1.0)]
      (t/is (= (:x tuple) 4.3))
      (t/is (= (:y tuple) -4.2))
      (t/is (= (:z tuple) 3.1))
      (t/is (= (:w tuple) 1.0))
      (t/is (sut/is-point tuple))
      (t/is (not (sut/is-vector tuple)))))

  (t/testing "A tuple with w=0.0 is a vector"
    (let [tuple (sut/tuple 4.3 -4.2 3.1 0.0)]
      (t/is (= (:x tuple) 4.3))
      (t/is (= (:y tuple) -4.2))
      (t/is (= (:z tuple) 3.1))
      (t/is (= (:w tuple) 0.0))
      (t/is (not (sut/is-point tuple)))
      (t/is (sut/is-vector tuple))))

  (t/testing "point creates a point"
    (let [point (sut/point 4 -4 3)]
      (t/is (= (:x point) 4.0))
      (t/is (= (:y point) -4.0))
      (t/is (= (:z point) 3.0))
      (t/is (= (:w point) 1.0))))

  (t/testing "point creates a tvector"
    (let [thevector (sut/tvector 4 -4 3)]
      (t/is (= (:x thevector) 4.0))
      (t/is (= (:y thevector) -4.0))
      (t/is (= (:z thevector) 3.0))
      (t/is (= (:w thevector) 0.0))))

  (t/testing "tuple equality"
    (let [t1 (sut/point 1 2 3)
          t2 (sut/tuple 1.0 2.0 3.0 1.0)]
      (t/is (sut/tuple= t1 t2))))

  (t/testing "adding 2 tuples"
    (let [t1 (sut/tuple 3 -2 5 1)
          t2 (sut/tuple -2 3 1 0)]
      (t/is (sut/tuple= (sut/tuple+ t1 t2) (sut/tuple 1 1 6 1)))))

  (t/testing "subtracting 2 points"
    (let [t1 (sut/point 3 2 1)
          t2 (sut/point 5 6 7)]
      (t/is (sut/tuple= (sut/tuple- t1 t2) (sut/tvector -2 -4 -6)))))

  (t/testing "subtracting a vector from a point"
    (let [t1 (sut/point 3 2 1)
          t2 (sut/tvector 5 6 7)]
      (t/is (sut/tuple= (sut/tuple- t1 t2) (sut/point -2 -4 -6)))))

  (t/testing "subtracting 2 vectors"
    (let [t1 (sut/tvector 3 2 1)
          t2 (sut/tvector 5 6 7)]
      (t/is (sut/tuple= (sut/tuple- t1 t2) (sut/tvector -2 -4 -6)))))

  (t/testing "subtracting a vector from the zero vector"
    (let [t1 (sut/tvector 0 0 0)
          t2 (sut/tvector 1 -2 3)]
      (t/is (sut/tuple= (sut/tuple- t1 t2) (sut/tvector -1 2 -3)))))

  (t/testing "negating a tuple"
    (t/is (sut/tuple= (sut/tuple-negate (sut/tuple 1 -2 3 -4))
                      (sut/tuple -1 2 -3 4))))

  (t/testing "multiplying a tuple by a scalar"
    (t/is (sut/tuple=
           (sut/tuple* (sut/tuple 1 -2 3 -4) 3.5)
           (sut/tuple 3.5 -7 10.5 -14))))

(t/testing "multiplying a tuple by a fraction"
    (t/is (sut/tuple=
           (sut/tuple* (sut/tuple 1 -2 3 -4) 0.5)
           (sut/tuple 0.5 -1 1.5 -2))))

  (t/testing "Dividing a tuple by a scalar"
    (t/is (sut/tuple=
           (sut/tuple-div (sut/tuple 1 -2 3 -4) 2)
           (sut/tuple 0.5 -1 1.5 -2)))))
