(ns heygit.core
  (:require [heygit.router :as router])
  (:gen-class))

(defn -main
  "Absolute main function"
  [& _]
  (router/run-server))
