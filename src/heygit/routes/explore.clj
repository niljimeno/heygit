(ns heygit.routes.explore
  (:require [hiccup2.core :as h]
            [heygit.templates.server :as server]
            [heygit.templates.sxml :as templates]
            [heygit.git :as git]))

(defn page []
  (str
   (h/html
    (templates/head)
    [:p "Welcome to the explore page!"]
    (map
     (fn [x] [:a {:href (str "/repository/" x)} x])
     (git/get-repositories)))))

(defn handle [_]
  (server/respond (page)))
