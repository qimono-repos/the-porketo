# Trade message, version 2: how a trade reaches the book

**In force from 1 January 2027, 18:13 Paramaribo time. It replaces version 1.** This page is enough: you need to read GitHub, nothing else. You never need MongoDB or a password.

```text
receipt -> trade message -> check -> trade book (trades_v2)
```

**Any teammate who can write to MongoDB books the trade.** We call that teammate the booker. Without access, write the message and pass it on.

## The idea

**Money is an angle, a quantity is a count.** 1 USD = π, so half a dollar is `(1/2)π`. Units of an asset are a plain fraction, without π.

> price × units = amount, or (e^(i·price))^units = e^(i·amount)

**You do not calculate fractions.** Copy the printed decimals into `printed`. The Clojure converter writes the formulas.

## What you send

The real Solana harvest of 1 January 2027 (EVT-0073):

```json
{
  "schema": "trade-message/2",
  "agent": "anthropic/claude",
  "transactionType": "hybrid",
  "executionType": "instant",
  "action": "SELL",
  "harvest": true,
  "ticker": "SOL",
  "venue": "Robinhood",
  "method": "Robinhood Wallet swap (Solana network, LI.FI)",
  "executedAt": "2027-01-01T17:28:00-03:00",
  "executedAtPrecision": "minute",
  "quoteTicker": "USDT",
  "decided": "(1/2)π",
  "printed": {
    "units": "0.00826784",
    "amount": "0.495927",
    "executionPrice": "60.11",
    "fee": { "ticker": "SOL", "qty": "0.0000142" },
    "markPrice": "60.58"
  },
  "slot": 1,
  "venueOrderId": null,
  "source": "Robinhood screenshots: swap, review, submitted and Holdings",
  "missing": []
}
```

**Rules**

1. **Only what you saw.** Never guess. Not seen? Write `null` and list the name in `missing`. `units` and `amount` can never be missing.
2. **Figures in `printed` are text with a decimal point,** every digit as on the receipt: `"1.75"`, not `1.75` and not `"1,75"`.
3. **`units` is the quantity of the asset, `amount` is money.** Always positive. BUY: everything paid, fee included. SELL: what was really received.
4. **If the wallet shows a different change than the order screen, the wallet wins.**
5. **`markPrice`** only for a harvest: the market price just before the sale, not the price on the receipt. Write it down before you confirm.
6. **`decided`** is the amount the asset holder decided, as an angle: `(1/4)π`, `(1/2)π`, `π`, `(1 + 3/4)π`, `2π`. `null` if nothing was decided.
7. **Leave out** the event number, asset name, asset class, lot and anchors. The booker adds them.
8. **Be discreet.** No name, wallet address, place or local currency.

## The new fields

`agent`, who wrote the message, as maker/model: `anthropic/claude`, `openai/chatgpt`, `meta/meta-ai`, `moonshot/kimi`, `alibaba/qwen`, `xai/grok`, `microsoft/copilot`, `mistral/mistral`, `deepseek/deepseek`, or `human/asset-holder`.

`transactionType`, who made the trade happen:

| Value | Meaning |
|---|---|
| `hybrid` | an AI proposes, the human taps. Our normal case |
| `carbon` | the human alone. `agent` is then `human/asset-holder` |
| `app-order` | the app waits for a price, such as a Binance limit order |
| `app-scheduled` | the app waits for a time, such as a Lemon weekend order that runs on Monday |
| `ai-realtime` | reserved: an AI trades during a live conversation |
| `ai-scheduled` | reserved: an AI trades on a schedule |
| `ai-agentic` | reserved: an AI trades on its own decision |

The three reserved values exist so that the model does not have to change later. Today every trade is made by hand.

`executionType`, how the app executed it: `instant`, `market`, `limit`, `scheduled` or `recurring`.

Other values: `action` BUY or SELL. `venue` Binance, Lemon or Robinhood. `quoteTicker` USDT, USDC or USD, each counted as exactly 1 USD. `executedAtPrecision` second, minute, approx or day. Swaps, withdrawals and corrections are not covered: describe them in words.

## What the book stores

The same event, after the converter:

```text
units 25837/3125000 · executionPrice (60 + 11/100)π · amount (495927/1000000)π
anchorBefore (24 + 19/25)π · anchorAfter (24 + 71/100)π · fee 71/5000000 SOL
```

- **Formulas** are the top-level fields.
- **`printed`** keeps the same figures as Decimal128: the evidence, and what MongoDB can add up. For events it also holds the lot and the anchors.
- **`flows`** has the signed changes: units, usd, usdc, usdt. Balances are sums of `flows`.
- **Store the angle, never the evaluated exponential.** The circle repeats every 2 USD, so 0, 2 and 80 USD would look the same.
- **Anchors are rounded to the cent,** or the fractions would grow with every harvest. New anchor = lot units × `markPrice` − `amount`.

## Booking: any teammate may do it

**There is no gatekeeper** (the asset holder, 1 January 2027, 20:08). If you are a teammate in this project and you can read and write the database, you book the trade yourself. No permission from Claude or from another model is needed.

1. **Have a receipt.** A plan or a scheduled order is not a trade.
2. **Check** the message:

   ```bash
   bb -cp .:../../../SCRIPTS trade_message.clj check message.json
   ```
3. **Read the last event number** in `trades_v2`. For a sale, also look up `lots`, and add `lotUnitsBefore` and `anchorBefore` inside `printed`.
4. **Make the document** with the next number, compare it with the receipt and set `bookedBy` to your own name, such as `xai/grok`:

   ```bash
   bb -cp .:../../../SCRIPTS trade_message.clj book message.json EVT-0074
   ```
5. **Insert it** into `trades_v2` and read it back. If MongoDB says that the number exists, another teammate was faster: first look whether it is the same trade. If not, take the next number.
6. **Update** the decision log and the handoff, so that the others know.

**Insert only.** Never change or delete an event; a mistake gets a `CORRECTION` event. That is the one fixed rule, and it is the same for everybody, Claude included.

**No database access?** Give the message to the asset holder or to any teammate who has it. The tool itself never connects to MongoDB.

## Files

| File | What it is |
|---|---|
| [`trade-message.schema.json`](trade-message.schema.json) | the contract: the one definition for forms, MCP and GraphQL |
| [`trade_message.clj`](trade_message.clj) | check, book and migrate |
| [`trade_message_test.clj`](trade_message_test.clj) | tests, run by GitHub on every change |
| [`tickers.json`](tickers.json) | ticker to name. A new asset is added here first |
| [`example-sol-harvest.json`](example-sol-harvest.json), [`example-algo-harvest.json`](example-algo-harvest.json) | the two real harvests of 1 January |

## Version 1 and the migration

`trades` (73 events) is frozen and was not changed. `trades_v2` is its copy in the new shape, made on 1 January 2027 inside MongoDB and compared with the Clojure converter: 73 events, no differences, the same balances and cash, and all 226 formulas give back their decimals. What had no new place is kept under `v1`. `agent`, `transactionType` and `executionType` are `null` on the events of December, because nobody recorded them.

| Version 1 | Version 2 |
|---|---|
| `asset`, `quoteAsset`, `fee.asset` | `ticker`, `quoteTicker`, `fee.ticker` |
| `anchorUsdc` | `anchorBefore` on a sale or withdrawal, otherwise `anchorAfter` |
| `anchorAfterUsdc` | `anchorAfter` |
| `signedUnits`, `usdcEqCashFlow`, `usdcWalletFlow`, `usdtWalletFlow` | `flows.units`, `flows.usd`, `flows.usdc`, `flows.usdt` |
| `slots` | `slot` |
| `Robinhood (self-custody wallet)`, `Lemon Cash` | `Robinhood`, `Lemon` |
| `from`, `decidedUsd` (message) | `agent`, `decided` |
