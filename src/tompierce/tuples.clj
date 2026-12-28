(ns tompierce.tuples
  (:require
    [tompierce.math-util :refer [approx=]]))

(defn tuple [^double x ^double y ^double z ^double w]
  {:x x :y y :z z :w w})

(defn is-point [tuple]
  (approx= (:w tuple) 1.0))

(defn is-vector [tuple]
  (approx= (:w tuple) 0.0))

(defn point [x y z]
  (tuple x y z 1.0))

(defn tvector [x y z]
  (tuple x y z 0.0))
