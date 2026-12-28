(ns tompierce.math-util)

(def ^:const epsilon 1e-5)

(defn approx= [^double a ^double b]
  (< (abs (- a b)) epsilon))
