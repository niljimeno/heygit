(ns heygit.templates.sxml)

(defn head
  []
  (list
   [:h1 "HeyGit!"]
   [:nav
    [:a {:href "/"} "Home"]
    [:a {:href "/explore"} "Explore"]
    [:a {:href "/join"} "Join"]]))

