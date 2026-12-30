# Binance stock exits of 30 December 2026 (BOOKED: EVT-0052 to EVT-0059)

Status: **BOOKED 30 Dec 20:45 UTC as EVT-0052 to EVT-0059** from Binance's order history (screenshots 17:40 Paramaribo time). Kept as the working record. The text below is the earlier draft. Ids are provisional: at insert time use the next free id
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

## Order history, part 1 (Binance My Trades > Stocks, screenshot 17:40 Paramaribo time)

All 30 Dec, times Paramaribo time. The screen shows no fees.

| Time | Order | Asset | Shares | Price | Value | Status |
|---|---|---|---|---|---|---|
| 16:18:58 | Market sell | IBM | 0.019501633 | 283.494 | 5.53 (0.019501633 × 283.494 = 5.5286, calculated) | Filled |
| 16:18:28 | Market buy | IBM | null (not shown) | 283.566 | 5.53 | Filled |
| 16:10:31 | Limit sell | PSQL | 1.918 | 5.16 | 9.90 (1.918 × 5.16 = 9.89688, calculated) | Filled |
| 16:04:12 | Limit buy | IBM | 0 of 0.018 | 283.76 | 0 | Canceled: nothing to book |

The IBM sell (0.019501633) is larger than the buy alone, so it also cleared the IBM dust from the opening balances.

Check (calculated, not on screen): USDC 22.84 − 5.53 + 5.5286 = 22.8386, against 22.50 read after the IBM round trip. The gap of about 0.34 matches two minimum stock fees of 0.17.

Still needed (scroll further down): PSQL buy, OKLO buy and sell, XNDU sell, IONQ sell. Book the group only when all rows are known.

## Order history, part 2, and booking

Earlier orders (30 Dec, Paramaribo time, all filled): 15:54:24 IONQ market sell 0.304977958 at 34.164; 15:54:55 XNDU limit sell 2 at 3.121; 15:56:57 OKLO limit buy 0.27 at 19.198; 15:58:03 OKLO limit sell 0.408550884 at 19.192; 15:59:56 PSQL limit buy 1.05 at 5.10. Below them is a QBTS sale of 23 Dec, before the opening balances: no entry.

Fee 0.17 USDC per order, **calculated** (Binance's minimum; not printed on these screens). With it every balance on screen matches:

| Event | Order | Net USDC | USDC after (calc) | Screen | Realized vs anchor |
|---|---|---|---|---|---|
| EVT-0052 | SELL IONQ | +10.2493 | 10.2493 | | -0.35 (anchor 10.599) |
| EVT-0053 | SELL XNDU | +6.0720 | 16.3213 | 16.32 | -0.35 (anchor 6.426) |
| EVT-0054 | BUY OKLO | -5.3535 | 10.9678 | 10.97 | |
| EVT-0055 | SELL OKLO | +7.6709 | 18.6387 | 18.64 | -2.85 (anchor 5.17 + 5.3535) |
| EVT-0056 | BUY PSQL | -5.5250 | 13.1137 | | |
| EVT-0057 | SELL PSQL | +9.7269 | 22.8406 | 22.84 | -1.04 (anchor 5.2438 + 5.525) |
| EVT-0058 | BUY IBM | -5.7000 | 17.1406 | | |
| EVT-0059 | SELL IBM | +5.3586 | 22.4992 | 22.50 | -0.34 (dust clean-up) |
| EVT-0041 | BUY ALGO | -7.30 | 15.1992 | 15.20 | |

Fees in total: 8 x 0.17 = 1.36. Realized loss on the Binance stock exits: about 4.93, accepted for concentration (decision of 29 Dec). IBM buy units are calculated (sell minus the old dust of 0.000000001).
