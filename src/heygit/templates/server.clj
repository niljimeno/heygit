(ns heygit.templates.server)

(defn respond
  "Template for HTTP responses"
  [body & {:keys [status headers] :or {status 200
                                       headers {"content-type" "text/HTML"}}}]
  {:status status
   :headers headers
   :body body})
