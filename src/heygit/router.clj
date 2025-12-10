(ns heygit.router
  (:require [heygit.routes.main :as route-main]
            [heygit.routes.explore :as route-explore]
            [heygit.routes.not-found :as route-not-found]
            [heygit.routes.repository.main :as route-repository-main]
            [clojure.string :as clstr]
            [aleph.http :as http]))

(defn route-repositories [req subsections]
  (let [name (first subsections)]
    (cond (nil? name) (route-not-found/handle req)
          :else (route-repository-main/handle name))))

(defn handler
  "Handle http requests and send them to the correct route function"
  [req]
  (let [uri (:uri req)
        sections (drop 1 (clstr/split uri #"/"))
        main-section (first sections)]
    (cond (nil? main-section) (route-main/handle req)
          (= main-section "explore") (route-explore/handle req)
          (= main-section "repository") (route-repositories req (rest sections))
          :else route-not-found/handle)))

(defn run-server []
  (println "Starting server")
  (http/start-server handler {:host "0.0.0.0" :port 8080}))

