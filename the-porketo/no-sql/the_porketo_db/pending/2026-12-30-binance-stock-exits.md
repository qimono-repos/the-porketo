# Pending: Binance stock exits of 30 December 2026 (NOT yet in `trades`)

Status: **draft, waiting for Binance's order history** (fill prices and per-order fees).
Nothing here is inserted. Ids are provisional: at insert time use the next free id
and keep this order. EVT-0041 is already used by the ALGO buy that these sales paid for (16:24); `executedAt` keeps the real order.

Source: Albert's screenshots, phone clock 15:55 to 16:10 local (UTC-3), so about
18:55 to 19:10 UTC on 30 December. They show balances and order screens, not receipts.
Unknown values are left empty (`null`), never estimated. Every order preview showed
a fee of 0.17 USDC per stock order; the receipts must confirm it.

Binance held no USDC before these orders (opening balances, EVT-0017 to EVT-0023).

| # | Action | Asset | Units | Price | USDC after (screen) | Links |
|---|---|---|---|---|---|---|
| 1 | SELL | IONQ | 0.30497795 (all) | null | 16.32 after 1 and 2 together | opening EVT-0018 |
| 2 | SELL | XNDU | 2 (all) | null | (see 1) | opening EVT-0019 |
| 3 | BUY | OKLO | 0.27 (limit 19.2) | null | 10.97 | opening EVT-0022; minimum sell was 0.263020833 |
| 4 | SELL | OKLO | 0.40855088 (all = 0.13855088 + 0.27) | null | 18.64 | 3 |
| 5 | BUY | PSQL | 1.05 (limit 5.10, placed 15:59:56) | null | not seen | opening EVT-0020; minimum sell was 1.025390625 |
| 6 | SELL | PSQL | 1.918 (all = 0.868 + 1.05) | null | 22.84 | 5 |

Cash checks (from the balances only, each includes its 0.17 fee): 3 cost 5.35;
4 gave 7.67; 5 and 6 together gave 9.73 net. IONQ and XNDU have only the combined 16.32.

For every row: `assetClass` stock, `venue` "Binance", `quoteAsset` USDC,
`harvest` false, `relatedEvents` includes "JANUARY-2027-CLEANUP", `fee` 0.17 USDC
per order until the receipt says otherwise. These events are before 1 January 2027,
so no `exact` sub-document. `usdcEqCashFlow` = the receipt's net amount
(positive for sells, negative for buys).

**Update 16:15:** Open Orders showed 0, so the IBM order was gone. Albert then cleared the IBM dust by buying and selling IBM; USDC went from 22.84 to 22.50. No receipts yet, so two more rows will be added here (BUY IBM, SELL IBM, fills empty). Then 7.30 USDC bought ALGO (EVT-0041), leaving 15.20 USDC and 257.11580648 ALGO.

**Not booked:** IBM limit buy of 0.018 at 283.76, placed 16:04:12, at 0% filled.
At 16:08 it was still an **open order**; the IBM line (0.000000001 share, about
0.00000028 USDT) is old dust, not this order. Check that it was cancelled, or it
can fill and spend about 5.1 USDC.

After these orders Binance holds ALGO 194.84922631 and USDC 22.84
(screen at 16:10), plus USD fiat 0.00516471 and IBM dust.
