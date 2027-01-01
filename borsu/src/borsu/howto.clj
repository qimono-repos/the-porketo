(ns borsu.howto
  "Offline topics for borsu_howto and the prompt summarize_this_project.
  The summary is read from the repository itself. No network, no secrets."
  (:require [borsu.paths :as paths]
            [clojure.java.io :as io]
            [clojure.string :as str]))

(defn- read-doc [root & parts]
  (paths/slurp-if (apply io/file root parts)))

(defn summarize-this-project
  "One page: what the group is, its members, honest status, where to go next."
  []
  (let [root (paths/docs-root)
        readme (or (read-doc root "README.md") "")
        agents (or (read-doc root "AGENTS.md") "")
        wiki (or (read-doc root "wiki" "index.md") "")]
    (str
     "# BORSO\n\n"
     "BORSO is Esperanto for stock exchange. It is the finance group of Qimono (TM): "
     "the trading lab, the book, and the apps around it.\n\n"
     "## Members\n\n"
     "- THE-PORKETO (`the-porketo/`): trading, investment and financial automation laboratory.\n"
     "- QimonoPortfolio: native SwiftUI iPad app for the trading book.\n"
     "- porketo76qimono76: watchlist dashboard, kept for its history.\n"
     "- borsu: this server. MCP and GraphQL over the trade book.\n\n"
     "None of the other members ships its own MCP server.\n\n"
     "## Status\n\n"
     "borsu reads the trade book and offers it as MCP and as GraphQL. "
     "It listens on loopback only. It cannot trade, and it cannot write to the book. "
     "Opening it to the outside is a decision for the asset holder.\n\n"
     "## Where to go next\n\n"
     "- README.md\n"
     "- AGENTS.md\n"
     "- wiki/index.md\n"
     "- Linear initiative BORSO\n\n"
     "## From the repository\n\n"
     (when (seq readme) (str "README opens with:\n\n" (str/join "\n" (take 8 (str/split-lines readme))) "\n\n"))
     (when (seq agents) (str "AGENTS.md names the members and the rules.\n\n"))
     (when (seq wiki) (str "The wiki index is at wiki/index.md.\n")))))

(def topics
  {"summarize_this_project" summarize-this-project
   "trades" (fn [] "Use list_trades or get_trade. Newest first. At most 100.")
   "positions" (fn [] "Use list_positions. Unknown units stay null, never zero.")
   "check_trade_message" (fn [] "Use check_trade_message. It saves nothing.")
   "health" (fn [] "GET /health is the process. GET /ready pings MongoDB.")})

(defn topic-names []
  (into ["summarize_this_project"] (remove #{"summarize_this_project"} (sort (keys topics)))))

(defn answer
  ([topic] (answer topic nil))
  ([topic _args]
   (if-let [f (get topics (or topic "summarize_this_project"))]
     (f)
     (str "Unknown topic. Topics: " (str/join ", " (topic-names))))))
