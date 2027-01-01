# borsu

The group's MCP and GraphQL server. It reads the trade book and does not write
to it. Clojure on the JVM.

The name is Esperanto: *borso* is the noun, *borsu* is the command.

## Run the tests

```bash
clojure -M:test
```

The trade-message checker runs on the JVM. Money stays text. A float is refused.

## Run on this machine

```bash
HOST=127.0.0.1 PORT=8090 clojure -M:run
```

`GET /health` works without a database. `GET /ready` pings MongoDB.

| Door | Path |
|---|---|
| Health | `GET /health` |
| Ready | `GET /ready` |
| GraphQL | `POST /graphql` |
| MCP | `POST /mcp` |

MCP uses streamable HTTP and does not assign a session.

## The database login

The asset holder types the connection string into `/etc/borsu/borsu.env`.
Never put it in Git, the chat or a log.

```text
MONGODB_URI=
MONGODB_DATABASE=the_porketo_db
HOST=127.0.0.1
PORT=8090
```

The login must have the built-in role `read` on `the_porketo_db` only.

## The service

```bash
sudo bash deploy/install.sh
sudo bash deploy/install.sh --rollback
```

The unit is `borsu.service`. It listens on `127.0.0.1:8090` only.
