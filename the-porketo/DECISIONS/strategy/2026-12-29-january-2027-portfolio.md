# January 2027 portfolio: from 22 assets to six

**Status:** in force from 2026-12-29. Items marked *lean* or *open* are not final.
**Decided by:** Albert (operator), in writing and on a voice call, 2026-12-29 between 19:33 and 20:48 Paramaribo time (GMT-3). Voice transcripts may contain mishearings.
**Written by:** Claude, so that any person or model can continue from here.
**Trades done so far (30 December):** all of them, and all are booked (up to EVT-0071). See "Now" in section 4. No receipts are missing.
**1 January 2027, 16:48:** first harvest, 15.72948691 ALGO for 1.75 USDT (EVT-0072), booked from the first [trade message](../../no-sql/the_porketo_db/trade-message/README.md). The new anchor of the big lot is 20.11, from the market price 0.1122 seen at 16:47.
**1 January 2027, 17:28:** second harvest, 0.00826784 SOL for 0.495927 USDT (EVT-0073). The three Solana lots are now one, with anchor 24.71.
**2 January 2027, 03:22:** PAX Gold, 0.00014045 PAXG for 0.50 USDC on Binance (EVT-0075). First outsider of January; anchor 0.50.
**1 January 2027, about 20:05:** First Solar ordered for 1.50 USDT on Lemon, for the open of 4 January (EVT-0074). Set aside, not filled yet.
**Supersedes, for January:** November's cadence of 6 slots a day at 1.50 USDC. January runs 2 slots a day at 0.75 USD (section 5a).
**Unit:** from 1 January 2027, 1 unit = 0.25 USD = π/4, so a slot is 3 units (decision 13). Where a dated note below says "1 unit of 0.75", it uses the unit of 2026.

## 1. Decided

1. **Six assets only:** Anthropic (ANT), IonQ (IONQ), First Solar (FSLR), Jinko (JKS, added by Albert on 30 December), Solana (SOL) and Algorand (ALGO). Ronin was the sixth until 20:44, when Albert moved it to the [gaming bench](../../WATCHLISTS/gaming-bench.md), to be kept in view for later with Take-Two and Gala.
2. **One quantum company.** Only IonQ stays of the eight held, because of the low budget.
3. **Self-funding.** No new money from outside. Slots spend the reserve of about 50 USD, and harvests refill it. A small part of each harvest stays as cash (percentage open).
4. **Everything outside the six is sold, accepting the losses.** This breaks the October rule of selling only at the anchor, for this clean-up only. The rule stands for the six.
5. **Stuck Binance positions** (value below the order minimum, such as OKLO) may be topped up above the minimum and then sold whole. DOT has a similar problem.
6. **Each app holds its own players** (20:48). Robinhood: SOL. Binance: ALGO. Lemon: ANT, IONQ, FSLR and JKS. This replaces the earlier decision to close Robinhood.
7. **Anthropic harvest rule:** anchor 80 USD (agreed by Albert, 20:19; in force since the cut on 30 December); the harvest follows decision 21: 86 gives 9.00; 89 gives 13.50. At or below the anchor, no harvest.
8. **The split, approved 20:26, without Ronin since 20:44:** ANT 80, IONQ 80, ALGO 30, FSLR 15 (now 12, see 17) and, since the 20:48 layout, SOL about 29, now about 25 (see 11). Reserve about 74, now about 50 (see 17 and section 4). Schedule in section 5a.
9. **Two slots a day,** 0.75 USD each (3 units since decision 13), at 11:30 and 23:30 Paramaribo ([calendar file](../../calendar/porketo-january-2027.ics)).
10. **No special rule for Anthropic below 80** (Albert, 20:34). It is treated like the others: the slots may buy it lower, and harvesting waits until a lot is back above its anchor. There is no exit rule. The slots limit what can be added to 0.75 at a time.
11. **The parked USDT goes to work** (Albert, 20:54 and 20:59). It was "sitting there doing nothing", and Albert accepts losing some fee. It becomes USDC on Solana together with PUMP, so Robinhood has about 14 free instead of 4, which was too little to choose freely. SOL is about 25, from ZEC, CARDS and HYPE only.
12. **Two pockets in every app** (Albert, 20:59, keeping the direction the repository already had):
    - **USDC is the money to invest. USDT is where harvests land.**
    - Never swap one pocket into the other: on Robinhood that costs almost 1%.
    - Clean-up sales, including the cut of Anthropic to 80, are not harvests. Their proceeds go to USDC where the app allows it.
    - Lemon shows one digital dollar balance (USDt), so all its cash is one balance there and the harvested part is tracked as a number in MongoDB.
    - *Claude's reading, not yet confirmed by Albert:* once an app's USDC is used up, slots there buy directly from its USDT.
13. **The money unit is 0.25 USD, or π/4 radians** (Albert, 2026-12-30, 00:03), following the [π-radian protocol](../../protocols/pi-radian-monetary-unit.md):
    - Still 2 slots a day and 0.75 USD a slot, now counted as **3 units**. January is 186 units, 46.50 USD.
    - Each slot is split as **3** on one asset, **2 + 1**, or **1 + 1 + 1**.
    - The angle is stored in full (80 USD is 80π). Reducing it to one turn is data loss, done only when needed.
14. **Slots can borrow units from each other** to reach an app's minimum order (Albert, 2026-12-30, 00:24). One running [balance](../../protocols/catch-up-process.md#borrowing-between-slots) keeps count, with a calculator and the calendar.
15. **No decimals in our own notation** (same message): (46 + 1/2)π, never 46.5π, stored as plain Unicode text. Decimals stay at the edge, for what an app asks you to type and what a receipt prints.
16. *(Replaced by decision 21 before it started.)* **Harvest half of the gain, rounded down to an easy angle of π** (Albert, 2026-12-30, 00:39 and 00:53). The steps of 0.30, 0.45 and so on are dropped. Keep the whole dollars, then use π/6, π/4, π/3, π/2, 2π/3, 3π/4 or 5π/6 for the rest: 89 against 80 gives 4 + 1/2, and 88.90 gives 4 + 1/3. The first harvest is possible at a gain of 1/3 USD, if the app accepts the size. Same rule for all the assets ([harvest protocol](../../protocols/harvest-ladder.md)).
17. **A solar pair, 12 USD each** (Albert, 2026-12-30, 17:15): First Solar and Jinko start even, so that the two can be compared day by day. Following Jinko is also a reason to learn about politics in Asia. Solar is 24 in total instead of 15, and Lemon's reserve, planned at about 45, came to 34.63 after all the sales, then 25.63 after 9.00 was withdrawn from Lemon. Albert ruled out fossil fuels, so not Chevron or Duke. Claude had suggested 9 and 6, because Jinko is losing money and is down about 75% in a year.
18. **Oklo is sold, and may come back in small pieces** (Albert, 2026-12-30, 17:30). Albert sells the whole position (about 6.35, cost about 12.19) to start January with more cash. From 1 January, if OKLO trades below 19 USD, a slot may buy it one unit (0.25 USD) at a time, as a new lot with its own anchor. The app showed 19.07 when Albert decided. US markets are closed on 1 January, so the first normal session is Monday 4 January. *Claude's suggestion, not confirmed by Albert:* at most 3 USD of OKLO during January.
19. **Anchors for IonQ and First Solar** (Albert, 2026-12-30, 17:44): IonQ keeps two lots, 4.23 and 75.33; First Solar is one lot at 12.94. All the anchors for 1 January are in section 4a.
20. **One expert per couple** (2026-12-31): each model covers one held asset and one outsider, and every turn ends in one order, invest or harvest. At every slot all six couples speak, then the asset holder picks, within 0.75 USD a slot or 1.50 a day. Outsiders on the [couples list](../../AI/coverage/README.md) may be bought, as an exception to decision 1. Rules: [daily protocol](../../protocols/six-voices-daily.md).
21. **Harvest 150% of the gain, and move the anchor** (31 December, 03:08). What is left after a harvest is the new anchor. Never more than half of a position at once. The opening anchors in section 4a stay. [Decision and case study](2026-12-31-harvest-150-moving-anchor.md).
22. **Wrapped assets count as the stock** (2 January 2027, 02:46). A bStock on Binance or a CDR on Lemon is the stock for us. One form per asset, never both. A closed market is no reason to skip a stock. [Rule](2027-01-02-wrapped-assets.md).

## 2. Leans from the first call

The gaming coin was settled as Ronin later the same evening, then moved to the bench at 20:44. This section is kept for when gaming returns.

- **Gaming coin: Ronin (RONIN/RON) over Immutable (IMX).** Reason given: infrastructure rather than one game, and a 2027 quantum path through Optimism.
- **Gala is out.** Its lack of a quantum plan is the reason given. In his view a hack often leaves a project more secure, so the hack alone did not rule it out. It stays followed, with Take-Two Interactive, on the [gaming bench](../../WATCHLISTS/gaming-bench.md).
- **8 USD is too little for the gaming coin.** He wants the roughly 300 USD spread with more weight across the chosen assets.

### Claude's advice against Ronin, recorded beside the lean

- 24-hour volume on CoinGecko, 2026-12-29 about 19:42 Paramaribo time: RON about 0.34 M USD, IMX about 4.1 M, AXS about 15.2 M. Readings taken minutes apart differ slightly.
- Price change over 7 days (CoinMarketCap, same time): RON -12.0%, IMX +0.7%. Over 30 days: RON -20.9%, IMX -24.2%.
- Thin trading means a wider gap between buy and sell prices, which eats small harvests.
- On Binance alone, the pair showed 103,084 RONIN traded in 24 hours, roughly 2,750 USD at 0.0267 ([Cryptometer](https://www.cryptometer.io/data/binance/ronin/usdt), 2026-12-29 20:08 Paramaribo time). The page labels it "$103.08K" too, so the unit is unclear. Check the order book in the app.
- Prices on that page move in steps of 0.0001, which is about 0.37% of the price. If that is the pair's real step, it is the smallest possible gap between buying and selling.
- The quantum comparison of RON, IMX and GALA came from search headlines only. Since then one article was read: Optimism targets 2027 for the network and 2029 for wallets, still needs governance approval, and [does not name Ronin](https://crypto.news/optimism-post-quantum-upgrade-2027-wallet-migration-2029/). So Ronin's quantum date is an inference, not a Ronin commitment.

## 3. Opening position, 2026-12-29 19:34 to 19:36 Paramaribo time

Source: Albert's screenshots. Stored in MongoDB `the_porketo_db.trades` as EVT-0001 to EVT-0028. Total about 305 USD. Profit or loss in brackets, where the app shows it.

| Venue | Stays | Goes |
|---|---|---|
| Lemon, 220.94 | ANT 100.41 (+34.83), SOL 32.19, FSLR 9.28 (-0.68), IONQ 4.40 (+0.17), cash 0.74 | RGTI 9.66 (-6.35), DUK 9.61 (+0.22), QNT 9.07 (+0.37), QBTS 8.80 (-7.53), OKLO 6.69 (-5.50), XNDU 6.54 (-14.50), INFQ 6.38 (+0.03), NXT 5.84 (-0.14), ENPH 5.16 (-0.82), ALB 4.42 (-0.50), QUBT 1.75 (-0.46) |
| Binance, 45.56 | ALGO 18.92 (+1.28), IONQ 9.74 (-0.86) | XNDU 6.50 (+0.07), PSQL 4.54 (-0.70), DOT 3.05 (-3.00), OKLO 2.79 (-2.38) |
| Robinhood, 38.99 | nothing | USDT 9.99 on Ethereum; on Solana: ZEC 9.01, CARDS 8.00, HYPE 7.67, PUMP 4.32 |

Selling everything in the "Goes" column on Lemon and Binance turns about 41 USD of paper loss into real loss.

**Unexplained:** Albert says he invested 100 USD in ANT, but Lemon shows 100.41 with a gain of 34.83, which implies a remaining cost near 65.58. Earlier harvests may explain it. Not checked.

## 4. Order of moves

Each app holds its own players, with no transfers between apps (approved by Albert, 20:48).

**The real distribution at the start of January** (asked for by Albert, 30 December, 17:41):

![Pie chart of what is really held at the start of January: Anthropic 79.01, IonQ 79.29, First Solar 12.02, Jinko 12.03, Algorand 30.23, Solana 24.50, cash 49.99, total 287.07 USD](2026-12-30-january-2027-start-pie.png)

| Asset | USD | Share | App |
|---|---|---|---|
| IonQ | 79.29 | 27.6% | Lemon |
| Anthropic | 79.01 | 27.5% | Lemon |
| Algorand | 30.23 | 10.5% | Binance |
| Solana | 24.50 | 8.5% | Robinhood |
| Jinko | 12.03 | 4.2% | Lemon |
| First Solar | 12.02 | 4.2% | Lemon |
| Cash | 49.99 | 17.4% | Lemon 25.63, Binance 10.20, Robinhood 14.16 |
| **Total** | **287.07** | | Lemon 207.98, Binance 40.43, Robinhood 38.66 |

Read from the apps between 16:48 and 17:41 on 30 December. Robinhood's own total shows 38.65; the cent is rounding. Shares are rounded. Prices move, so 1 January will differ slightly.

**Now, 30 December, 17:34 Paramaribo time** (screenshots and Albert's readings; Robinhood confirmed on screen at 17:41):

| App | In place | Cash | Still to do |
|---|---|---|---|
| Robinhood | SOL 0.41604686 (about 25) | 14.16 USDC | nothing |
| Binance | ALGO 257.11580648 (about 30) | 10.20 USDC (17:34, after 5.00 withdrawn from Binance) | nothing |
| Lemon | IONQ 79.29, ANT 79.01 (both 16:48; IONQ receipt: 2.196483516 at 34.13, 75.33 USDt debited); JKS 12.03, FSLR 12.02 (17:20) | 25.63 USDt (read by Albert, 17:32, after 9.00 withdrawn from Lemon) | nothing. DUK, NXT, ENPH, ALB and OKLO are sold; the sales are booked from cash totals, so no more receipts are needed (Albert, 17:42) |

The steps as they were planned and done:

1. **Robinhood: DONE 29 Dec 22:20-22:51 Paramaribo time** (EVT-0031 to EVT-0040). ZEC, CARDS and HYPE became 0.41604686 SOL (24.79); PUMP and the 10 USDT became 14.164229 USDC on Solana. Fees paid 0.34, network fees covered. Was: **Robinhood, as soon as possible.** It covers the network fee on swaps. The end date of 31 December, seen in an October copy, is [no longer on its page](https://robinhood.com/us/en/support/articles/covered-network-fees-robinhood-wallet/), but the cover can stop without notice.
   - Swap ZEC, CARDS and HYPE into SOL and leave it there (24.68 before fees).
   - Swap the 10 USDT on Ethereum into USDC on Solana. (Done, no ETH was needed.) It crosses networks (0.73% plus about 0.12%); the bridge fee is not covered and not known yet, and a first-time approval may ask for ETH, which the wallet does not hold. If it asks for ETH, stop and look for another route.
   - Swap PUMP (4.32) into USDC on Solana. With the USDT, that makes about 14 free to invest.
2. **Binance: DONE 30 December.** All its stocks are sold. Stock fee [0.17 per order, minimum investment 5](https://www.binance.com/en/fee/stocks), so 5.17 in all.
   - Sell all of IONQ (0.30497795) and all of XNDU (two whole shares).
   - For OKLO and PSQL, try a plain full sale first. Whether a sale under 5 USD is allowed is not confirmed. If it is blocked, buy just enough to pass the minimum, then sell everything; that costs 0.34 per stock in fees.
   - ~~Try Convert for DOT before topping it up.~~ **Done, the first clean-up move (30 Dec, ~01:05 UTC, EVT-0029/0030):** 5.88 DOT to 26.75795755 ALGO with Binance Convert, fee 0. ALGO is now 194.84922631 (about 22.02). Loss about 3.00, accepted. A 24 Oct limit sell (DOT/USDC 1.15) had locked the DOT and was cancelled first.
   - **ALGO done in one go:** 7.30 USDC bought 62.26658017 ALGO (EVT-0041), which brings it to about 30. The second buy planned for 19 January is no longer needed.
3. **Lemon, sell: DONE 30 December.** SOL, the six other quantum stocks (RGTI, QBTS, QNT, XNDU, INFQ, QUBT) and about 20 of ANT are sold. **Last step:** DUK, NXT, ENPH and ALB are sold (30 December, by 17:28). OKLO is sold too (by 17:32, decision 18).
4. **Lemon, invest.** **The solar pair is done** (30 December, receipts): 1.783590963 JKS at 6.73, 12.06 USDt debited (17:18); 0.020347761 FSLR at 145.96, 2.98 USDt debited (17:19). These prices are the start of the comparison. **IONQ done:** Albert bought it up to 79.29 in one go on 30 December, instead of two halves on 5 and 19 January. Both dates are cancelled.

Lemon's fee is 0.5% per trade, as shown on the receipts of 30 December. App preview screens have the final word.

## 4a. Anchors on 1 January

A lot can be harvested only when its value is above its anchor.

| Asset | Anchor, USD | Note |
|---|---|---|
| Anthropic | 80 | agreed 29 December |
| IonQ | 4.23 and 75.33 | two lots: the old one, and the 2.196483516 shares of 30 December. Harvested separately |
| First Solar | 12.94 | one lot, everything paid (9.96 + 2.98) |
| Jinko | 12.06 | the amount paid |
| Algorand | 20.69 and 7.30 | two lots, harvested separately |
| Solana | 8.91, 8.21 and 7.64 | three lots: EVT-0032, EVT-0034 and EVT-0036 |

## 5. Open

- The percentage of each harvest kept as cash.

## 5a. The split, approved by Albert at 20:26, and how it was reached

**Update, 2026-12-29 20:11 Paramaribo time (Albert, by voice):** Anthropic stays at 100. Ronin is the gaming coin, as the smallest position but above 10 USD. He questioned Algorand at 25, and the other amounts are still under discussion. The table below is the first proposal.

**Update, 20:13 Paramaribo time (Albert, by voice):** IonQ should be second strongest, at 100 USD if possible, for an even race between the AI proxy (Anthropic) and the quantum proxy (IonQ). Each one stands for its whole theme. This also settles what "proxy protocol" means.

**Update, 20:15 Paramaribo time (Albert, by voice):** he likes buying in two halves and wants it applied to other assets too. First Solar and Ronin are the two smallest, each above 10 USD. Solana is not fixed at 32.

**Update, 20:18 Paramaribo time (Albert, by voice):** Anthropic and IonQ at 80 each instead of 100, to keep more money to reinvest during the rest of January, not only 8.

**Current split and layout, approved by Albert at 20:48, with the solar pair of 30 December (decision 17):** about 288 USD in total.

| App | Players at the end | Reserve | Notes |
|---|---|---|---|
| Robinhood wallet | SOL about 25 | about 14, only for SOL | SOL from ZEC, CARDS and HYPE; reserve from the 10 USDT and PUMP |
| Binance | ALGO 30 | about 10 | Everything else there is sold, IonQ included |
| Lemon | ANT 80, IONQ 80, FSLR 12, JKS 12 | about 26 | Its SOL is sold; Solana now lives in Robinhood |

Checked on 29 December against the opening balances, before the solar pair, with fees of 0.17 per Binance stock order (six orders assumed), 0.5% on Lemon and 0.85% on Robinhood: 24.47 in SOL, and a reserve of 14.54 on Binance, 44.90 on Lemon and 14.19 on Robinhood. It fits. The bridge fee for the USDT is not known yet and comes off the Robinhood reserve.

![Pie chart of the approved split: Anthropic 80, IonQ 80, Solana 25, Algorand 30, First Solar 12, Jinko 12, cash about 50](2026-12-29-january-2027-split-pie.png)

*The plan of 29 December, kept for the record. IonQ and Algorand were bought in one go on 30 December, so there are no buys left for 5 or 19 January.*

| Asset | On 29 December | Target | First step | Second buy, about 19 January (cancelled) |
|---|---|---|---|---|
| Anthropic | 100 | 80 | harvest about 20 | none |
| IonQ | 14 (4 Lemon, 10 Binance) | 80, all on Lemon | sell the Binance part; invest 38 on Lemon on 5 January | 38 |
| Solana | 32 on Lemon | about 25, in Robinhood | swap ZEC, CARDS and HYPE; sell the Lemon part | none |
| Algorand | 19 | 30 | 5.50 | 5.50 |
| First Solar | 9 | 15 | 6 | none |

Agreed at 20:19: the Anthropic anchor moves to 80.

### Using the reserve (about 50 USD): the existing system

**Decided by Albert, 20:22:** the reserve follows the system already in this repository. Claude's rule of buying only after a 10% fall is dropped.

What applies, unchanged:

- **Unit:** 0.25 USD = π/4 (decision 13). The reserve of about 50 is 198 whole units: 40 on Binance, 102 on Lemon and 56 on Robinhood.
- **Every slot:** harvest first, then invest ([catch-up process](../../protocols/catch-up-process.md)). Missed slots carry forward.
- **Teams A, B, C** weigh 3, 2 and 1 units (0.75, 0.50 and 0.25 USD), by conviction and survival risk ([tiers](three-units-per-slot-fibonacci-tiers.md)).
- **What to buy:** the scoring in [buy and harvest criteria](2026-10-16-buy-and-harvest-decision-criteria.md), limited to the six assets.
- **How much to harvest:** 150% of the gain rounded down to an easy angle, at most half of the position; what is left is the new anchor ([harvest protocol](../../protocols/harvest-ladder.md), decision 21).
- **Recording:** ["Everything is a number"](../architecture/2026-10-04-everything-is-a-number-and-formulas-over-truncated-literals.md), 4 October. Store how a fee is derived, not the rounded 0.00.

**Pace, decided by Albert, 20:25, in the unit of 2026 (0.75):** 1 unit a slot, 2 slots a day, at 11:30 and 23:30 Paramaribo (the second is 11:30 in Seoul, to watch the KOSPI).

| Pace | Units of 0.75 a day | The reserve (96 units of 0.75) lasts |
|---|---|---|
| October rule, 3 units a slot, 3 slots a day | 9 | about 10 days |
| 1 unit a slot, 3 slots a day | 3 | all January: 93 units |
| 1 unit a slot, 2 slots a day (chosen) | 2 | all January: 62 units, 46.50 USD, with about 3.50 USD left over |

Harvests refill the pot. In the new unit this pace is 3 units a slot, 6 a day and 186 in the month, so the original rule of exactly 3 units per slot applies as written: one A, or B + C, or C + C + C. An A pick now fills one slot (0.75), not three.

**Venue limits:**

- The reserve does not move between apps. Binance's 10.20 can only buy ALGO; Lemon's 25.63 can only buy ANT, IONQ, FSLR and JKS.
- Robinhood's 14 can only buy SOL, about 56 units. Buy at least 2 units (0.50) at a time, or the network fee is not covered.
- Lemon's minimum order is not confirmed. Albert is checking Lemon. It may be about 1 USD, which is 4 units. Slots borrow units from each other, or save them up, to pass the minimum (decision 14).

**Fees checked on 29 December** (official pages; the app's preview screen has the final word):

| App | Fee | Smallest useful size |
|---|---|---|
| Robinhood swap | [0.80%](https://robinhood.com/us/en/support/articles/send-receive-and-swap-crypto) plus about 0.05% for the provider | 0.50: below that the network fee is not covered. So Solana harvests and buys start at 0.50 (2 units) |
| Binance Convert | No separate fee; the cost is inside the quoted price | [0.01 USDC for ALGO](https://www.binance.com/en/convert/USDC/ALGO), so single units of 0.25 work |
| Binance Stocks | 0.17 per order | 5 |
| Lemon | 0.5% on old receipts | Albert is checking |

No official page was found that confirms either app's terms for Albert's country.

**Rule clash, settled on 30 December (decision 16):** Albert's Anthropic examples take half of the excess (3.00 on 6, 4.50 on 9), where the old ladder gave 2.25 and 3.75. The new rule gives Albert's numbers.

Calendar: [`porketo-january-2027.ics`](../../calendar/porketo-january-2027.ics), for Albert to import. No events were created directly.

**Fourth proposal, superseded:** Anthropic 100, IonQ 100, Solana 35, Algorand 30, First Solar 15, Ronin 15, cash about 8.

| Asset | Now | Target | First buy | Second buy, about 19 January |
|---|---|---|---|---|
| IonQ | 14 | 100 | 43, on 5 January | 43 |
| Algorand | 19 | 30 | 5.50, once the Robinhood money arrives | 5.50 |
| Ronin | 0 | 15 | 7.50, once the Robinhood money arrives | 7.50 |
| First Solar | 9 | 15 | 6 | none |
| Solana | 32 | 35 | 3 | none |

Binance halves stay above its 5 USDT spot minimum. By venue: Lemon holds SOL 35, FSLR 15, IONQ about 68; Binance holds IONQ about 32, ALGO 30, RONIN 15.

**Third proposal, superseded:** Anthropic 100, IonQ 100, Solana 32, First Solar 30, Algorand 19, Ronin 15, cash about 7. Solana and Algorand are left as they are. IonQ would sit about 58 on Lemon and 42 on Binance, the Binance part funded mostly by the Robinhood money. Claude suggests two buys after 4 January, about two weeks apart. Risk noted: two stocks would hold about two thirds of the money, and IonQ is loss-making and down about 27% in 2026.

**Second proposal, superseded:** Anthropic 100, IonQ 45, First Solar 45, Solana 45, Algorand 40, Ronin 16, cash 12. That is roughly a third Anthropic, a third other stocks and a third crypto. Algorand would be added in two halves, because it is already up 45% in 30 days.

Built on 2026-12-29 screenshot values, after known fees. Total about 304 USD.

| Asset | Target USD | Share | Where | How it gets there |
|---|---|---|---|---|
| Anthropic | 100 | 33% | Lemon | Untouched |
| IonQ | 50 | 16% | Lemon 40, Binance 10 | Add about 36 on Lemon after 4 January |
| Solana | 50 | 16% | Lemon 32, plus 18 from Robinhood | Keep part of the Robinhood SOL |
| First Solar | 45 | 15% | Lemon | Add about 36 |
| Algorand | 25 | 8% | Binance | Add about 6 |
| Gaming coin | 20 | 7% | Binance | Two buys of 10, about two weeks apart |
| Cash | 13 | 4% | Lemon 3, Binance 10 | First reserve |

*Notes on that first proposal. Superseded by the layout of 20:48:*

- Send the Robinhood SOL to **Binance**, not Lemon: Binance needs about 10 more than its own sales give. Check first that SOL deposits on the Solana network are open there.
- Every new buy is above Binance's 5 USDT spot minimum. The Binance IonQ lot (9.74) is not topped up there.
- A half-of-excess harvest on a 20 USD coin is small: a 10% rise gives 1.00. That is below the 5 USDT spot minimum, so use Convert.
- If the thin trading shows up as a poor price on the first gaming buy, stop and put the second 10 elsewhere.

## 5b. How diverse the portfolio is

Different ideas, but they tend to move together.

- Anthropic and IonQ are 160 of the 249 USD invested (64%). In the [simulation](../../BACKTESTS/january-2027/README.md), run with six assets, they caused about 75% of the swings.
- Measured correlation of daily moves, autumn 2026 (1 = always together, 0 = unrelated): ANT and IONQ 0.50, FSLR and IONQ 0.44, FSLR and ANT 0.47, FSLR and SOL 0.52, FSLR and ALGO 0.53, SOL and ALGO 0.28, ANT and SOL 0.10. ANT rests on only 25 daily moves, so its figures are weak.
- First Solar is a different business with smaller swings, but it did not move independently in this period.
- In the [October review](../../PORTFOLIO/reviews/2026-10-24-harvest-drought-diagnosis.md), only the defensive group (energy, utility, IBM) moved against AI. None of the six belongs to it. The cash reserve is the only cushion.

### Oklo (OKLO): sell or keep? Settled, 30 December, 17:30: sell (decision 18)

Claude suggested selling it and following it from the bench, and Albert agreed. Same test as in the section below, daily closes to 29 December:

| | Correlation | Worst-day average | Rose on |
|---|---|---|---|
| OKLO | 0.72 | -7.1% | 1/24 |
| Cameco (CCJ) | 0.58 | -4.1% | 2/24 |
| Constellation (CEG; also owns gas plants) | 0.33 | -1.5% | 7/24 |

- **For:** about 3.1 billion USD in cash and securities, a test reactor running since August, and [preliminary safety approval for the Idaho plant](https://www.fool.com/earnings/call-transcripts/2026/11/06/oklo-oklo-q3-2026-earnings-call-transcript/).
- **Against:** [1.9 million USD of revenue against a 71 million operating loss in the third quarter](https://finance.yahoo.com/markets/stocks/articles/oklo-down-75-2026-first-044510317.html), the first plant now due in 2028 or 2029, and no commercial licence from the regulator. It cost about 12.19 and is worth 6.33, so it needs about +93% before a harvest.

### Which holding is the diversity pick? Settled, 30 December

**Update, 30 December, 17:10 (Paramaribo time). Albert chose a solar pair: First Solar (FSLR) and Jinko (JKS).** Chevron and Duke are out, because Albert does not want fossil fuels. At 17:15 Albert set 12 USD for each (decision 17). OKLO is sold too (decision 18). Both were bought at 17:18 and 17:19 (EVT-0046 and EVT-0047); see [the solar race](2026-12-30-solar-race.md). The comparison below is the record of how we got here.

What Claude checked about JKS (Jinko Holdings, formerly JinkoSolar; daily closes to 29 December, Yahoo; same test as the table below):

| | Year | Correlation | Worst-day average | Rose on | Windows with a harvest, 15 USD | Average harvested, 15 USD | Average harvested, 7.50 USD |
|---|---|---|---|---|---|---|---|
| FSLR | -37% | 0.30 | -2.3% | 8/24 | 70% | 1.09 | 0.50 |
| JKS | -75% | 0.30 | -2.4% | 5/24 | 62% | 0.80 | 0.36 |

- **Not a hedge:** FSLR and JKS have a correlation of 0.52, and moved in opposite directions on 72 of 240 days. The pair is solar from two countries, not protection for the rest.
- **Lemon lists JKS** at 6.79 USD (30 December, 17:10). That is the normal New York share (6.72 at the check), not a fraction.
- **Third quarter of 2026:** net loss about 25.4 million USD, gross margin 12.3%. Debt is 45.15 billion yuan against 15.56 billion in cash ([results](https://www.stocktitan.net/sec-filings/JKS/6-k-jinko-solar-holding-co-ltd-current-report-foreign-issuer-a59f040bac00.html)).

Albert asked whether First Solar is really the best one to keep. Claude first recommended Duke Energy (DUK). Albert then asked to include every asset held in 2026. **After that wider search, Claude recommends Chevron (CVX) at 15, with DUK as the runner-up. Albert has not chosen yet; until then the approved target is still FSLR 15.**

Daily closes to 29 December 2026 (Yahoo Finance; crypto at about 16:00 New York). The "worst days" are the 24 worst of 240 for IONQ, SOL and ALGO, weighted 80, 25 and 30. ANT is left out: it has only about 26 daily moves.

| | Correlation with the three | Average on the worst days | Rose on | Daily swing | 20-day windows with a harvest | Average harvested |
|---|---|---|---|---|---|---|
| CVX | -0.21 | +0.3% | 13 of 24 | 1.6% | 80% | 0.78 |
| DUK | -0.24 | +0.6% | 20 of 24 | 1.1% | 55% | 0.33 |
| BLK | 0.31 | -0.7% | 9 of 24 | 1.8% | 68% | 0.56 |
| IBM | 0.24 | -1.2% | 8 of 24 | 3.3% | 77% | 1.15 |
| Gold (PAXG) | 0.36 | -1.7% | 6 of 24 | 1.8% | 49% | 0.49 |
| FSLR | 0.30 | -2.3% | 8 of 24 | 3.4% | 70% | 1.09 |
| ALB | 0.32 | -2.0% | 5 of 24 | 3.3% | 65% | 0.90 |
| ENPH | 0.35 | -2.6% | 5 of 24 | 5.2% | 66% | 1.81 |
| NXT | 0.36 | -3.2% | 6 of 24 | 4.4% | 80% | 1.43 |
| Korea (FLKR) | 0.51 | -3.6% | 3 of 24 | 4.0% | 84% | 1.54 |
| OKLO | 0.72 | -7.1% | 1 of 24 | 5.7% | 68% | 1.12 |

The harvest columns assume 15 USD, exactly half of the gain, a smallest harvest of 1/6 USD and no fees; the 231 windows overlap. CVX rose about 40% in 2026, which flatters it; with the trend removed, its figures are 73% and 0.54 (DUK 51% and 0.28). At 15 USD, CVX adds about 0.05 and DUK about 0.09 on a bad day: the cash is the real cushion.

**What the book says about the past ones** (sheet history, September to October; November and December are not recorded):

| | Record |
|---|---|
| CVX (Lemon) | Bought 9.95 at 213.83 on 9 September. Harvested 0.20 on 20 October (receipt) and 1.00 on 31 October (marked done, fill never confirmed). No longer held on 29 December; the sale is not in the book. Price on 30 December: 213.34. |
| DUK | Lots on Lemon and Binance, no harvest recorded, but above anchor in October. The Binance lot was to be sold on 24 October and moved to DUKB. The book shows neither the fill nor a DUKB buy, and Binance returned no DUKB spot price. Only the Lemon lot remained on 29 December. |
| BLK | Sold whole on 16 October for a small gain. Not a harvest. |
| IBM (IBMB) | Five harvests, 1.65. Technology, so not a diversity pick. |
| Korea (FLKR) | One harvest, 0.13. The price is now well below every buy. |
| Gold (PAXG) | Approved on 24 October to replace MDB; no buy is recorded. It fell about 24% over the 240 days. |

**Lemon:** CVX was bought and sold there in autumn, so it was offered then; check that it still is. Lemon's page gives [1 USD as the minimum for stocks](https://lemon.me/en/blog/inversiones-acciones) (12 June 2026), but receipts show sales of 0.20 (CVX) and 0.13 (FLKR). So 1 USD seems to apply to buys only.

**CVX in January:** it follows oil. Brent was near 89 USD on 29 December, with [tension in the Gulf holding it up and an expected 2027 surplus weighing on it](https://www.fxleaders.com/news/2026/12/29/oil-price-forecast-brent-holds-trendline-after-a-48-year-as-2027-glut-shrinks/). Results are [expected in late January](https://www.cmelitegroup.com/knowledge-hub/chevron-earnings-date/), not confirmed.

## 6. Research behind the picks

Full version with links: [Four picks for January 2027](../../RESEARCH/fundamental/2026-12-29-four-picks.md). It predates the call, so it still shows Axie Infinity for gaming.

| Asset | Price, 2026-12-29 | For | Against |
|---|---|---|---|
| IonQ | 32.02 | Largest sales of the US quantum names compared; largest quantum holding | Operating losses growing; share count up about 28% in 2026 |
| First Solar | 147.86 | Profitable, about 9 times earnings, 1.5 B net cash | Down about 43% in 2026; about 85% of gross profit from US tax credits |
| Algorand | 0.1125 | Quantum-resistant accounts live | Already up 45% in 30 days; network voting not yet quantum-safe |

Claude is made by Anthropic. Weigh its view on ANT with care.

## How to continue

1. Read this file, then the latest events in MongoDB after EVT-0028.
2. Ask Albert which moves in section 4 are done, and ask for receipts.
3. Book only what a receipt shows. Never book from this plan.
