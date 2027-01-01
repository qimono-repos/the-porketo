# AGENTS.md: borsu

Read the root [AGENTS.md](../AGENTS.md) first, then [HANDOFF.md](HANDOFF.md).

borsu is the group's MCP and GraphQL server. Clojure on the JVM. Read-only
on the trade book.

```bash
clojure -M:test
clojure -M:run
```

The connection string lives in `/etc/borsu/borsu.env`. Never print it, log it
or commit it. Bind to `127.0.0.1` only, unless the asset holder opens
milestone 3.
