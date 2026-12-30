# Opening balances, 29 December 2026

The restart of the book after the November pause. Read off Albert's dashboard
screenshots of Lemon Cash, Binance and Robinhood, taken 2026-12-29 19:34–19:36
Paramaribo time (UTC−3). Nothing is estimated: a figure the apps don't show is `null`
with its status set to `unknown`.

| Venue | Positions | Value (USD, as displayed) |
|---|---|---|
| Lemon Cash | 14 stocks, SOL, digital dollars | 220.94 |
| Binance | 4 US stocks, ALGO, DOT, USD dust | 45.56 (cents add to 45.55) |
| Robinhood wallet | USDT, ZEC, CARDS, HYPE, PUMP | 38.99 |
| **Total** | 28 documents | **≈ 305.48** |

## How each position is booked

One `RECON` event per position, tagged `relatedEvents: ["OPENING-2026-12-29"]`,
`usdcEqCashFlow: 0` (no money moved). Extra fields: `openingValueUsd`,
`venueUnrealizedPnlUsd`, `costBasisUsdc`, `costBasisStatus`, `unitsStatus`,
`anchorBasis`, `markPrice`, `assetName`.

| | Units | Cost basis | Anchor (`anchorUsdc`) |
|---|---|---|---|
| Lemon stocks | **unknown** (app doesn't show them) | derived: value − P&L shown | = cost basis |
| ANT (Anthropic) | unknown | derived 65.58 | **100**, Albert's own harvest anchor |
| Lemon SOL | 0.54404182 | **unknown** | opening value |
| Binance | known | derived: value − unrealized P&L | = cost basis |
| Robinhood | known | **unknown** | opening value (Albert, 7 Nov: all of Robinhood counts as first funding) |
| Cash rows | = value | not applicable | = value |

Derived costs inherit the cent rounding of the screenshots. Not booked: IBM dust
(0.00000028 USDT) on Binance. Trades made between November and today are not
in the screenshots, so they are not in the book.

## Importing

`opening-balances.json` has no `_id`s; `import.mongosh.js` gives them the next
free `EVT-####` numbers, refuses to run twice, and prints a per-venue check.

## Status

**Imported 2026-12-29 ~22:50 UTC** through the MongoDB Atlas connector as
`EVT-0001` … `EVT-0028` (the collection was empty before). Fields that are `null`
in the JSON were left out of the stored documents. Checked after import: 28
documents, Lemon 220.94, Binance 45.55, Robinhood 38.99, all values Decimal128.
