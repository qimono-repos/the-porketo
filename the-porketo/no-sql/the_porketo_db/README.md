# the_porketo_db — the trade book from November 2026

From **1 November 2026** every booked event (stocks *and* crypto, one stream) goes into
MongoDB Atlas, not the Google Sheet.

| | |
|---|---|
| Atlas org / project | Qimono / the-porketo |
| Cluster | `the-porketo-nosql` |
| Database | `the_porketo_db` |
| Collection | **`trades_v2`** since 1 January 2027. `trades` is frozen |
| October and earlier | stays in the Google Sheet, now **archive / sample**. Not migrated. |

> **Version 2 is in force.** Fields, rules and migration: [trade-message/README.md](trade-message/README.md). Everything below describes version 1, the frozen collection `trades`.

The Sheet tabs `Trades-October` (stocks) and `Crypto Trades` (crypto) had almost the same
columns. `trades` keeps those columns and merges the two books with `assetClass`.

## Files

- `trades.validator.json` — the `$jsonSchema` validator (strict, rejects bad inserts).
- `setup.mongosh.js` — creates or updates the collection, validator and indexes. Idempotent.
- [`trade-message/`](trade-message/README.md) — how an AI teammate without MongoDB access hands over a trade, and the script that turns it into a document.
- `example-trade.json` — one illustrative document (not a real fill).

## Setup state (2026-10-31)

- Database, collection and the 5 indexes below were created on the cluster.
- **The validator still has to be attached** (the tool used to create the collection could
  not set it). Do one of:
  - Atlas → Data Explorer → `the_porketo_db.trades` → **Validation** tab → paste the
    contents of the `$jsonSchema` object from `trades.validator.json`, action *Error*, level *Strict*.
  - or `mongosh "$MONGODB_URI" --file no-sql/the_porketo_db/setup.mongosh.js` from the repo root.

## Field mapping (Sheet column → field)

| Sheet column (Trades-October / Crypto Trades) | Field | Type |
|---|---|---|
| Event ID | `_id` | string `EVT-0001`, `EVT-0002`, … (one sequence for everything) |
| Executed At (Halifax/Paramaribo / UTC-3) | `executedAt` (UTC date) + `executedAtLocal` (text as on receipt) + `executedAtPrecision` | date / string / `second`·`minute`·`approx`·`day` |
| — (new, from 1 Jan 2027) | `anchorAfterUsdc` | decimal, on every harvest: what is left, the new anchor ([rule](../../protocols/harvest-ladder.md)) |
| — (new) | `assetClass` | `stock` · `crypto` · `cash` |
| Asset | `asset` | string, ticker as held (TSLAB, MU, BTC, USDC) |
| — (was "Proxy For" in Notes) | `underlying` | string or null (TSLAB → TSLA) |
| Action | `action` | `BUY` `SELL` `FUND` `WITHDRAW` `RECON` `CORRECTION` `PENALTY` `FX` |
| — (new) | `harvest` | bool, true when a SELL is a harvest |
| — (new) | `lotId` | `TICKER@price!!yyyyMMddHHmmss` — lot opened (BUY) or drawn from (SELL) |
| Quote Asset | `quoteAsset` | string |
| Report Amount / Anchor (USDC eq.) | `anchorUsdc` | decimal |
| Execution Price (native quote) | `executionPrice` | decimal |
| Units | `units` | decimal |
| Signed Units | `signedUnits` | decimal (+ buy, − sell) |
| Fee Asset + Fee Qty | `fee: {asset, qty}` | object |
| Platform (crypto tab) | `venue` | Binance, Lemon Cash, Robinhood… |
| Method | `method` | Binance Convert, Binance Stocks (market)… |
| — (was in Notes) | `venueOrderId` | Order No. / Tx id, if any |
| Related Event | `relatedEvents` | array of strings |
| Notes | `notes` | string |
| USDC-eq Portfolio Cash Flow | `usdcEqCashFlow` | decimal |
| USDC Wallet Flow | `usdcWalletFlow` | decimal |
| USDT Wallet Flow | `usdtWalletFlow` | decimal |
| Tier (at slot) | `tier` | string |
| Trading slot # (e.g. `20`, `11–18`) | `slots: {first, last}` | ints; one slot → first == last |
| Forecast Range / Forecast Value / Target Time / Result / Square Error / SPE | `forecast: {range, value, targetTime, result, squareError, spe}` | object |
| — (new, from 1 Jan 2027) | `exact: {usd, theta, fee}` | optional object, see [Exact amounts](#exact-amounts-from-1-january-2027) |
| — (new) | `bookedAt`, `bookedBy` | when and by whom the document was written |

Required: `_id, executedAt, executedAtLocal, assetClass, asset, action, venue, method, anchorUsdc, usdcEqCashFlow`.
Extra fields are allowed.

## Booking rules

- **Money, prices and units as Decimal128** (`{"$numberDecimal": "0.00355672"}`, or
  `NumberDecimal("…")` in mongosh). The validator also accepts plain numbers so a hand insert
  from Data Explorer is not blocked, but decimals are the norm. Never round or truncate a
  receipt figure.
- **Append-only.** A mistake is fixed with a new `CORRECTION` event that points at the
  original in `relatedEvents`, not by editing history.
- **Time**: November slots follow Paramaribo time (UTC−3). Store `executedAt` in UTC and
  keep the receipt text in `executedAtLocal`.
- **January 2027 cadence**: 2 slots/day (11:30 and 23:30 Paramaribo), 3 units × 0.25 = **0.75 USD per slot**.
- **November cadence**: 6 checkpoints/day (every 4 h), 2 units × 0.75 = **1.50 USDC per slot**. Before 2027 one money unit was 0.75.
  `slots` numbers count from 1 within the exercise (see the Sheet's `Slots` tab for October).
- Tokenized stocks (…B on Binance) are `assetClass: "stock"` with `underlying` set.
- USDC/USDT funding, transfers and reconciliations are `assetClass: "cash"`.

## Exact amounts, from 1 January 2027

Decided by Albert, 2026-12-30: money we decide on is kept as an exact expression, 1 unit = 0.25 USD = π/4 ([protocol](../../protocols/pi-radian-monetary-unit.md)). A trade from 1 January 2027 can carry one optional sub-document, `exact`. **The receipt fields do not change:** they stay as printed, in Decimal128. Older events are not rewritten.

Example (invented figures): a 0.75 USD decision that filled at 0.7493, with a 0.5% fee shown by the app.

```json
"exact": {
  "usd": { "num": 3, "den": 4 },
  "theta": "(3/4)π",
  "fee": {
    "asset": "USD",
    "rate": { "num": 1, "den": 200 },
    "base": { "num": 7493, "den": 10000 },
    "expr": "7493/10000 × 1/200",
    "amount": { "num": 7493, "den": 2000000 }
  }
}
```

| Field | Rule |
|---|---|
| `usd` | The amount decided, in USD. For a harvest, the exact fraction (4 + 1/3 is 13/3), even though the app was given 4.33. `null` when nothing was decided, as in clean-up sales and swaps. |
| `theta` | θ = usd × π, so 4 units = π. It comes from `usd` alone and is not an independent field: never edit one without the other. π stays a symbol, and the angle is never reduced to one turn. Allowed forms below. |
| `fee` | Only when the app shows its rate, otherwise `null`. `base` is the gross amount printed on the receipt, not the amount decided. `asset` is what the fee is charged in (usually `USD`). |

**How `theta` is written.** Plain Unicode text (π is U+03C0), no decimals, lowest terms:

| Amount in USD | `theta` |
|---|---|
| nothing was decided | `null` |
| zero | `0` |
| below 1 | `(1/2)π` |
| exactly 1 | `π` |
| whole | `80π` |
| mixed | `(46 + 1/2)π` |

Decided amounts are never negative: `action` says whether money went in or out. [`SCRIPTS/pi_notation.clj`](../../SCRIPTS/pi_notation.clj) writes both fields (`(record "0.75")`, the same in its Python twin), and makes the LaTeX for Jupyter and Markdown reports. LaTeX is not stored. Queries and sums use `num` and `den`.

- `num` and `den` are whole numbers, never decimals.
- With neither a decided amount nor a visible fee rate, leave `exact` out.
- **Money units are not stored:** they are 4 × `usd`. The field `units` is the quantity of the asset.
- **The rounding is not stored:** it is `exact.fee.amount` minus the printed fee, worked out when read.
- The validator file includes these fields. Extra fields are allowed anyway, so booking does not wait for Albert to attach it.
- `EVT-0031` to `EVT-0040` (Robinhood, 30 December 2026) hold only the fee cents that the app printed. They stay as they are.

## Handy queries

```js
use the_porketo_db
db.trades.find().sort({ executedAt: -1 }).limit(5)                    // latest moves
db.trades.find({ assetClass: "crypto" }).sort({ executedAt: -1 })     // crypto only
db.trades.find({ asset: "TSMB" }).sort({ executedAt: 1 })             // one asset's history
db.trades.find({ "slots.first": { $lte: 12 }, "slots.last": { $gte: 12 } }) // what paid slot 12
// January 2027: USD paid into slots so far. Units still owed = 3 x slots due - 4 x this number
db.trades.aggregate([
  { $match: { action: "BUY", "slots.first": { $gte: 1 }, executedAt: { $gte: ISODate("2027-01-01T03:00:00Z"), $lt: ISODate("2027-02-01T03:00:00Z") } } },
  { $group: { _id: null, usd: { $sum: "$anchorUsdc" } } }
])
db.trades.aggregate([{ $group: { _id: "$assetClass", cash: { $sum: "$usdcEqCashFlow" } } }])
```

## Indexes

`_id` (event id), `executedAt_desc`, `asset_executedAt`, `assetClass_executedAt`, `lotId`, `slots_first`.
