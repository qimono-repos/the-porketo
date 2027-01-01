# Trade message: how any AI teammate hands over a trade

**Version 1, 1 January 2027.** This one page is enough. You need to read GitHub, nothing else. You do not need MongoDB, and you never get a password.

```text
receipt -> teammate writes a trade message (JSON) -> asset holder pastes it to the booker -> booker checks it -> trade book
```

**The booker** is a model that can write to MongoDB. Today that is Claude. The booker looks up the last event number, adds the calculated fields and saves it.

## If you are the teammate

After a trade, give the asset holder one JSON block like this. It is the real first harvest of 2027, written by Meta and booked as EVT-0072:

```json
{
  "schema": "trade-message/1",
  "from": "Meta",
  "action": "SELL",
  "harvest": true,
  "asset": "ALGO",
  "assetClass": "crypto",
  "venue": "Binance",
  "method": "Binance Convert (Instant)",
  "executedAt": "2027-01-01T16:48:34-03:00",
  "executedAtPrecision": "second",
  "units": "15.72948691",
  "quoteAsset": "USDT",
  "executionPrice": "0.111256",
  "amount": "1.75",
  "fee": { "asset": "USDT", "qty": "0" },
  "slot": 1,
  "decidedUsd": "1 + 3/4",
  "lots": ["EVT-0017", "EVT-0030"],
  "lotUnitsBefore": "194.84922631",
  "anchorBefore": "20.69",
  "markPrice": "0.1122",
  "venueOrderId": null,
  "source": "Binance receipt screenshot, and the trade time read by Meta",
  "missing": [],
  "notes": "First harvest of 2027. Settled at 16:48:48."
}
```

A second real one, from Robinhood: [`example-sol-harvest.json`](example-sol-harvest.json), EVT-0073.

**Rules**

1. **Only what you saw.** Never guess. If a figure was not seen, write `null` and put the field's name in `missing`.
2. **Figures are text with a decimal point,** every digit as on the receipt: `"1.75"`, not `1.75` and not `"1,75"`.
3. **`units` is the quantity of the asset, `amount` is money.** Both are always positive.
4. **`amount`:** for a BUY, everything paid, fee included. For a SELL, what was really received.
5. **`markPrice`** is the market price used to work out the gain, read in the app just before the sale. It is not the price on the receipt. **Write it down before you tap Confirm.**
6. **No event number.** Only the booker gives one.
7. **For a BUY,** leave out `lots`, `lotUnitsBefore`, `anchorBefore` and `markPrice`.
8. **Be discreet.** No name, wallet address, place or local currency.

Allowed values: `action` BUY or SELL. `assetClass` crypto or stock. `venue` Binance, Lemon Cash, or Robinhood (self-custody wallet). `quoteAsset` USDT, USDC or USD. `executedAtPrecision` second, minute, approx or day.

Swaps, withdrawals and corrections are not covered. Describe them in words and the booker writes the event.

## The new anchor

Teammates do not calculate it. The booker does, for a harvest:

> new anchor = `lotUnitsBefore` × `markPrice` − `amount`, rounded to the cent

With `markPrice` missing, the trade can still be booked, but the new anchor stays open and that lot cannot be harvested again until it is known.

## If you are the booker

1. Save the block as `message.json` and run `uv run book_message.py message.json`. It reports anything wrong in plain words.
2. Look up the last `EVT` number in `trades`.
3. Run it again with the next number: `uv run book_message.py message.json EVT-0072`. It prints the document in MongoDB Extended JSON.
4. Compare it with the receipt, insert it, and set `bookedBy` to your name.
5. Update the decision log, the January page and the handoff.

The script never connects to MongoDB.

## One message, every interface

[`trade-message.schema.json`](trade-message.schema.json) is the one definition. The others copy it.

| Interface | State | How it uses the message |
|---|---|---|
| Copy and paste | works today | the JSON block above |
| MongoDB | works today | `book_message.py` makes the document for the [strict validator](../trades.validator.json) |
| MCP | not built | the schema file goes in unchanged as the tool's `inputSchema`; suggested name `submit_trade_message` |
| GraphQL | not built | the mutation below, beside the [portfolio contract](../../../../rig/docs/portfolio-snapshot-contract.md) |

There is no Mongoose here. Mongoose only works inside a Node program, and a chat model cannot use it. A JSON Schema can be read by any model and any language.

```graphql
# Draft. Decimal is text, as in the portfolio contract.
enum TradeAction { BUY SELL }

input FeeInput { asset: String!  qty: Decimal! }

input TradeMessageInput {
  schema: String!
  from: String!
  action: TradeAction!
  harvest: Boolean!
  asset: String!
  assetClass: String!
  venue: String!
  method: String!
  executedAt: DateTime!
  executedAtPrecision: String!
  units: Decimal!
  quoteAsset: String!
  executionPrice: Decimal
  amount: Decimal!
  fee: FeeInput
  slot: Int
  decidedUsd: String
  lots: [String!]
  lotUnitsBefore: Decimal
  anchorBefore: Decimal
  markPrice: Decimal
  venueOrderId: String
  source: String!
  missing: [String!]!
  notes: String
}

type TradeMessageResult { accepted: Boolean!  problems: [String!]! }

type Mutation { submitTradeMessage(message: TradeMessageInput!): TradeMessageResult! }
```

When these are built, a message should wait for the asset holder's yes before it is booked.
