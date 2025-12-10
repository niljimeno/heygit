(ns heygit.routes.repository.main
  (:require [hiccup2.core :as h]
            [heygit.templates.server :as server]
            [heygit.templates.sxml :as templates]
            [heygit.git :as git]))

(defn page [name]
  (str
   (h/html
    (templates/head)
    [:p (str "hello " name "!")]
    [:ul
     (map
      (fn [x]
        [:li [:a {:href (str "/repository/" name "/tree/" x)} x]])
      (git/get-repository-info name))])))

(defn handle [name]
  (server/respond (page name)))
