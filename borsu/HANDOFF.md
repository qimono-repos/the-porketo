# Handoff to the agent on the VPS: build borsu

**For:** Claude Code, OpenCode or Grok, running on the VPS (`GVATTURO`).
**Written by:** anthropic/claude, 1 January 2027, 18:25 Paramaribo time (UTC-3), from a chat that cannot reach the VPS.
**The person:** call them the asset holder, never by name. They often listen instead of reading: short, plain British English. They are the only one who decides.

## The task

Build and run **borsu**: one small Clojure server that reads the trade book and offers it as **MCP** and as **GraphQL**. The name is Esperanto: the root `bors-`, with `-o` for the noun (*borso*, the exchange) and `-u` for the command form (*borsu*, "do it!"). **The `-u` replaces the ending, it is not added to it.** [P14](https://github.com/qimono-repos/fundamento/blob/trunk/wiki/policies/P14-mcp-out-of-the-box.md) sets the rule and the language, a Lisp; its table still says `borsou`, which is a mistake.

Work in milestones. **Stop after each one, show the evidence, and wait for a yes.**

| | Milestone | Done when |
|---|---|---|
| 0 | Look, change nothing | You have reported the facts in "First, look" |
| 1 | Read-only server on loopback | The acceptance tests below pass on `127.0.0.1` |
| 2 | A service | It runs under systemd as its own user, survives a restart and can be rolled back |
| 3 | Reachable from outside, with a login | **Only after the asset holder decides**, see "Decisions" |
| 4 | Book trades | `submit_trade_message` works on loopback, see "Booking through borsu" |

Milestones 1 and 2 are tonight's goal, before the slot at 23:30 if possible. **If it is not ready, the slot goes ahead without it.** Trading never waits for this server.

## Read these first

1. [`trade-message/README.md`](../the-porketo/no-sql/the_porketo_db/trade-message/README.md): the data contract. Money is an angle (1 USD = π), a quantity is a plain fraction.
2. [`trade_message.clj`](../the-porketo/no-sql/the_porketo_db/trade-message/trade_message.clj) and [`pi_notation.clj`](../the-porketo/SCRIPTS/pi_notation.clj): **reuse them, do not rewrite them.** Put both folders on the classpath.
3. [`schema.graphql`](schema.graphql): the GraphQL contract.
4. The VPS rules in `qimono-repos/dotfiles`: `vps-ubuntu/NEXT_STEPS_VPS.md`, section 3.
5. [P3, post-quantum only](https://github.com/qimono-repos/fundamento/blob/trunk/wiki/policies/P3-fail-fast.md).

## First, look (milestone 0, read only)

These facts come from notes of December. Check them, they may have changed.

- Ubuntu 26.10, 1 vCPU, 3.8 GiB memory and 4 GiB swap. Repositories under `~/source/repos/qimono-repos/`.
- Java 21 from Ubuntu; the Guix profile also lists OpenJDK 25, Clojure and Babashka.
- `porketo-api.service`, the older Kotlin service, on `127.0.0.1:8080`. Its settings are in `/etc/porketo-api/porketo.env`.
- Nginx for `qimono.online`, TLS 1.3 with `X25519MLKEM768` only.
- UFW was inactive.

Report: free memory and disk, `java -version`, `clojure --version`, `bb --version`, the listening ports, the state of `porketo-api` and nginx. **Show variable names only, never the values in an environment file.**

## Traps already found

1. **The collection is `trades_v2`** in the database **`the_porketo_db`**. `trades` is frozen. The old service says `MONGODB_DATABASE=porketo`: that is the wrong name for this.
2. **Port 8080 is taken.** Use `127.0.0.1:8090`, or the next free port.
3. **`dotfiles/vps-ubuntu/scripts/deploy-porketo-api.sh` expects the old repository layout** (`no-sql/` at the top). It is now `the-porketo/no-sql/`, so the script will refuse to run. Do not repair it as a side job. Borrow its ideas: releases, rollback, limits.
4. **Babashka has no MongoDB driver built in.** Use Clojure on the JVM with the official Java sync driver. Keep the heap small, for example `-Xmx256m`.
5. **`trade_message.clj` was tested with Babashka, not yet on the JVM.** It finds its JSON files on the classpath. Run its tests on the JVM first.
6. **Opening units are unknown for some stocks.** Then `units` is `null` and `unitsStatus` is `unknown`. Never show zero, and never add up only the known part.
7. **The repository is renamed to `borso` on 9 January 2027, 15:00.** Do not hard-code its name or path.
8. **Decimal128 to text with `toPlainString`.** Otherwise a small number appears as `8.6E-8`. Never use a float.

## Design

- **One service layer, two doors.** MCP and GraphQL call the same functions. No calculation lives in a door.
- **Suggested libraries:** the MongoDB Java sync driver, Lacinia for GraphQL, a small HTTP server such as http-kit, Cheshire for JSON. Look up current versions and pin them in `deps.edn`. Fewer is better.
- **Files:** `borsu/deps.edn`, `borsu/src/borsu/`, `borsu/test/borsu/`, `borsu/README.md`, `borsu/deploy/`.
- **Routes:** `GET /health` (process only), `GET /ready` (MongoDB ping), `POST /graphql`, `POST /mcp` (streamable HTTP, without sessions). Read the current MCP specification before writing this: do not do it from memory.

| MCP tool | Does |
|---|---|
| `borsu_howto` | answers topics; `summarize_this_project` comes first and works offline |
| `list_trades` | filters: ticker, venue, harvest, first (at most 100) |
| `get_trade` | one event by number |
| `list_positions` | units per ticker and venue |
| `check_trade_message` | runs the check of `trade_message.clj`; saves nothing |

Also offer the MCP prompt `summarize_this_project`. `check_trade_message` uses [`trade-message.schema.json`](../the-porketo/no-sql/the_porketo_db/trade-message/trade-message.schema.json) as its input schema.

## The database login

The asset holder creates it in Atlas: a user for borsu with the built-in role **`read` on `the_porketo_db` only**. They type the connection string into the file themselves, with `sudoedit /etc/borsu/borsu.env`. **Never ask for it in the chat, print it, log it or commit it.** Network access in Atlas: the VPS address only, never `0.0.0.0/0`.

```text
MONGODB_URI=
MONGODB_DATABASE=the_porketo_db
HOST=127.0.0.1
PORT=8090
```

Until the login exists, build against the example messages and the tests. `/health` must work without a database.

## Acceptance tests

State of the book on 1 January 2027, 18:25. If event 74 or later exists, the count is higher: check these events themselves.

| Test | Expected |
|---|---|
| Events in `trades_v2` | 73, the last one EVT-0073 |
| Position ALGO, Binance | `241.38631957`, known |
| Position SOL, Robinhood | `0.40777902`, known |
| Position ANT, Lemon | units `null`, unknown |
| EVT-0073 `units`, `amount`, `anchorAfter` | `25837/3125000`, `(495927/1000000)π`, `(24 + 71/100)π` |
| EVT-0072 `anchorAfter` | `(20 + 11/100)π` |
| `check_trade_message` with `example-sol-harvest.json` | good, no problems |
| The same with `"amount": "0,49"` | not good, and it says why |
| GraphQL and MCP for the same trade | the same values |
| `ss -ltnp` | borsu listens on `127.0.0.1` only |
| A write with borsu's database login | refused by MongoDB |

Try it with a real client on the VPS:

```bash
claude mcp add --transport http borsu http://127.0.0.1:8090/mcp
```

## The service (milestone 2)

A systemd unit `borsu.service`, with its own user without a shell, `Restart=on-failure`, `MemoryMax=512M`, `CPUQuota=75%`, `NoNewPrivileges`, `ProtectSystem=strict`, `ProtectHome=true`. The environment file belongs to root, group borsu, mode 0640. Releases in a folder each, with a `current` link, so that rollback is one command. Put the install script in `borsu/deploy/` and make it safe to run twice. Measure memory before and after, and write it down.

Leave `porketo-api` running. Whether to retire it is a decision for later.

## Decisions for the asset holder (milestone 3)

Do not choose these yourself. Present them with a recommendation.

1. **Is this VPS allowed to serve the book to the outside?** The decision of 3 October 2026 calls it the private vault, with no public web ports. Nginx has been public on it since 11 December. Opening borsu changes that decision, so it needs a clear yes and a note in `the-porketo/DECISIONS/`.
2. **How do clients log in?** Suggestion: one long random token for each client, sent as a bearer token, so that one can be removed without touching the others. Some chat apps only accept OAuth for MCP. Check each client.
3. **Who can connect at all?** Nginx accepts post-quantum key exchange only, and the policy forbids a classical fallback. Some phones and cloud chat services may fail. **Test each one and report. Never weaken TLS to make a client work.** An SSH tunnel works for the computers of the fleet.

Suggested address: `https://qimono.online/borsu/`, with `/mcp` and `/graphql` behind it. Validate with `nginx -t` before a reload, and keep a copy of the working configuration.

## Booking through borsu (milestone 4)

**New on 1 January 2027, 20:20:** two more actions, `ORDER` and `CANCEL`, and the field `flows.onOrder` ([two sides, two events](../the-porketo/no-sql/the_porketo_db/trade-message/README.md#orders-that-wait-two-sides-two-events)). Both are already in the GraphQL schemas; redeploy, because EVT-0074 is an `ORDER`. When `submit_trade_message` gets a `BUY` or `CANCEL` with `order`, it takes `orderAmount` from that event and refuses if the order is already closed. Please add `order`, `runsAt` and `flows` to the GraphQL type, and a tool that lists open orders.

**Changed on 1 January 2027, 20:08, by the asset holder: any teammate may book.** So `submit_trade_message` writes straight into `trades_v2`. There is no inbox and no approval by another model. It may be built on loopback, without waiting for milestone 3.

It does what [the booking steps](../the-porketo/no-sql/the_porketo_db/trade-message/README.md#booking-any-teammate-may-do-it) say: check the message, fill in the lot and the anchor of a sale from the book, take the next event number, insert, read back, and return the event. If the number is taken, try the next one. The same message sent twice must not make two events: compare ticker, venue, time, units and amount first, and return the existing event.

**The database login:** a custom role in Atlas with only `find` and `insert` on `the_porketo_db.trades_v2`. Then the database itself guarantees that nobody, borsu included, changes or deletes an event. It replaces the read-only login, and the test becomes: an update and a delete are refused. Do not test with a real insert.

## Rules

- **Never trade, and never say that a trade happened.** borsu has no keys to any trading app and never gets one.
- **The book is append-only.** Insert, never change or delete.
- **No secrets** in Git, logs, the chat or the shell history.
- **Be discreet.** No name, place or local currency in the repository.
- **Do not** reboot, change SSH, change the firewall or touch other services. If one of these seems necessary, stop and ask.
- **One agent builds at a time.** A second one can review. Commit small steps to `trunk` and pull before you push. Commit author: see [P4 and the agent rules](https://github.com/qimono-repos/fundamento/blob/trunk/AGENTS.md).

## When you finish a milestone

Update this table in the same commit, then give the asset holder three sentences: what works, what does not, what you need from them.

| Milestone | Agent | Date and time | Evidence | Open |
|---|---|---|---|---|
| 0 | xai/grok | 1 January 2027, 18:50 Paramaribo time | Looked, changed nothing. Ubuntu 26.10, 2.9 GiB free, Java 21 and Guix Java 25, Clojure 1.12.6, Babashka 1.13.226. `porketo-api` on 8080, nginx on 80 and 443, UFW inactive. Untracked leftover `no-sql/` kept. | |
| 1 | xai/grok | 1 January 2027, 19:18 Paramaribo time | Loopback `127.0.0.1:8090`. `/health` ok. JVM tests of `trade_message.clj` passed. `check_trade_message` good on the Solana example, and not good with `"0,49"`. Claude MCP connected. | Live book tests wait for the read-only login in `/etc/borsu/borsu.env`. |
| 2 | xai/grok | 1 January 2027, 19:22 Paramaribo time | `borsu.service` as user `borsu`, restart, second install, rollback. Memory in `deploy/MEMORY.md`. | `/ready` waits for the same login. Milestone 3 needs a decision. |
