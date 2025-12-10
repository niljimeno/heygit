(ns heygit.git
  (:require [clojure.java.shell :refer [sh]]
            [clojure.string :as str]))

(def config
  {:git-dir "/var/git/"})

(defn get-repositories
  []
  (str/split-lines
   (:out (sh "ls" "-1a" "-A" (:git-dir config)))))

(defn get-repository-info
  [name]
  (let [branch "main"]
    (str/split-lines
     (:out (sh "git"
               "-C" (str (:git-dir config) name)
               "ls-tree"
               "--name-only"
               "-r"
               branch)))))

