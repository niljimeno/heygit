(ns heygit.routes.not-found
  (:require [heygit.templates.server :as server]))

(defn handle [_]
  (server/respond "not found!" :status 404))
