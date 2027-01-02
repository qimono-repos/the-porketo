# Wrapped assets count as the stock

**Decided by the asset holder:** 2 January 2027, 02:46 Paramaribo time (UTC-3).

## The rule

1. **A wrapped asset means the stock itself for this experiment.** Its price follows the real stock almost exactly, and that is good enough here.
2. **One form per asset, never both.** Hold IBM or its wrapped form, not the two at once. One form, one app, one set of lots.
3. **A closed market is no reason to skip a stock.** Buy the wrapped form on Binance at any hour, or schedule the order in Lemon for the next opening.

4. **New stock positions go through Binance, as wrapped assets** (the asset holder, 2 January, 02:58). Lemon already holds a large part of the money, so no new asset is opened there. Lemon is only for harvesting, and adding to, what it already holds: Anthropic and the solar names. IonQ is also held there; it was not named.
   *Consequence:* a stock without a wrapped form on Binance cannot be opened for now. The First Solar order for 4 January stays valid.

## Which forms we use

| App | Form | Trades |
|---|---|---|
| Lemon | CDR, a certificate for the share | market hours; an order can be scheduled |
| Binance | bStock, the ticker plus B (IBMB = IBM) | day and night, weekends too |
| Binance Stocks | the share itself, not wrapped | market hours; avoid it: 0.17 USD per order, about 5 USD minimum |

## Checked on 2 January 2027

| | Wrapped, CoinGecko, about 02:45 | Stock, close of 31 December | Difference |
|---|---|---|---|
| IBM | 278.11 | 279.22 | −0.4% |
| Anthropic | 140.46 | 143.01 | −1.8% |

The correlation itself was not calculated. At weekends the wrapped form moves while the stock stands still, so a gap then is normal. It shows what traders expect for the next opening.

## Limits to remember

- It is a certificate from an issuer: no votes, and a risk that the issuer or the app fails.
- Use the stock for news and for the 2-month high. Use the app's own price for the trade, the lot and the harvest.
- Not every stock has a wrapped form on Binance. D-Wave has none there now (checked in the app, 2 January), and none was found for Oklo. Both exist from another issuer, Ondo, on the Solana network.
- In the trade book the ticker is the one traded: `IBMB`, not `IBM`.

Earlier rules this builds on: [price reference](2026-10-03-price-reference-protocol.md), [fees and minimums](../../RESEARCH/market-structure/2026-12-30-app-fees-and-minimums.md).
