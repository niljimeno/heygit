(ns heygit.routes.main
  (:require [hiccup2.core :as h]
            [heygit.templates.server :as server]
            [heygit.templates.sxml :as templates]))

(defn page []
  (str
   (h/html
    (templates/head)
    [:p "Welcome to the mafia"]
    (map (fn [x] [:div x]) ["Road" "to" "Success!"]))))

(defn handle [_]
  (server/respond (page)))

