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

(defn tuple= [t1 t2]
  (and
   (approx= (:x t1) (:x t2))
   (approx= (:y t1) (:y t2))
   (approx= (:z t1) (:z t2))
   (approx= (:w t1) (:w t2))))

(defn tuple+ [t1 t2]
  (tuple
   (+ (:x t1) (:x t2))
   (+ (:y t1) (:y t2))
   (+ (:z t1) (:z t2))
   (+ (:w t1) (:w t2))))

(defn tuple- [t1 t2]
  (tuple
   (- (:x t1) (:x t2))
   (- (:y t1) (:y t2))
   (- (:z t1) (:z t2))
   (- (:w t1) (:w t2))))

(defn tuple-negate [t]
  (tuple- (tuple 0 0 0 0) t))

(defn tuple* [t ^double scalar]
  (tuple
   (* (:x t) scalar)
   (* (:y t) scalar)
   (* (:z t) scalar)
   (* (:w t) scalar)))

(defn tuple-div [t ^double scalar]
  (tuple
   (/ (:x t) scalar)
   (/ (:y t) scalar)
   (/ (:z t) scalar)
   (/ (:w t) scalar)))
