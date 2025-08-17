(ns cad.core
  (:require [clojure.java.io :refer [make-parents]]
            [scad-clj.scad :refer [write-scad]]
            [scad-clj.model :refer [cube cylinder union translate difference with-fn]])
  (:gen-class))

(defn degrees [n] (* n (/ Math/PI 180)))

(defn render!
  [file-name part]
  (let [file-path (str "out/" file-name ".scad")]
    (make-parents file-path)
    (spit file-path
          (write-scad part))))

(defn config
  ([] (config {:x 80
               :y 20
               :z 15
               :top-bottom-thickness 3
               :internal-thickness 8
               :pole-radius 2
               :strings 6
               :string-spacing 10

               }))
  ([opts]
  (let [opts (merge {:pretty? false }
                    opts)]

    opts)))

(defn thing [{:keys [x y z top-bottom-thickness internal-thickness pole-radius strings string-spacing]}]
  ; (union
  (difference

    (union
      (translate [(- (/ x 2) (/ y 2)) 0 0] 
      (with-fn 100
        (cylinder (/ y 2) z)))
      (translate [(- (- (/ x 2) (/ y 2))) 0 0] 
      (with-fn 100
        (cylinder (/ y 2) z)))
      (cube (- x y) y z)
      )




  (let [start (* strings string-spacing)
        start (- (/ start 2))]
  (for [string (range strings)]
    (translate [(+ start (* string string-spacing) (/ string-spacing 2)) 0 0] 
      (with-fn 100
      (cylinder pole-radius (* z 2))))
    ))
  

  (translate
    [0 (+ (/ y 2) (/ internal-thickness 2)) 0]
  (cube x y (- z (* 2 top-bottom-thickness))))
  (translate
    [0 (- 0 (/ y 2) (/ internal-thickness 2)) 0]
  (cube x y (- z (* 2 top-bottom-thickness))))

  (translate
    [(- (/ x 2) (/ y 4) -0.1)  0 0]
  (cube (/ y 2) y (- z (* 2 top-bottom-thickness))))
  (translate
    [(- (- (/ x 2) (/ y 4) -0.1)) 0 0]
  (cube (/ y 2) y (- z (* 2 top-bottom-thickness))))
  ))
    
  ; )

(render! "thing" (thing (config)))


(defn -main
  "I don't do a whole lot ... yet."
  [& args]
  (println "Hello, World!"))
