# Six voices: decision log, January 2027

**Last updated:** 2 January 2027, 16:10 Paramaribo time (UTC-3).

Every slot gets one row, also when nothing is picked. Rules: [daily protocol](../protocols/six-voices-daily.md). Trades are proven by receipts and booked in the trade book; this page is the overview.

**How to write a voice:** I (invest) or H (harvest), asset, dollars, conviction. Example: `I SOL 0.50 (3)`. A missing voice is `absent`.

| Slot | Date and time | 1 ALGO/ZEC | 2 ANT/IBM | 3 IONQ/QBTS | 4 FSLR/RGTI | 5 SOL/OKLO | 6 JKS/PAXG | Picked | Done (receipt) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 1 Jan, 11:30 (ran late, from 16:13) | H ALGO 1.75 (Meta) | | | | H SOL 0.50 (Claude) | | H ALGO 1.75, H SOL 0.50 | 16:48, 15.72948691 ALGO for 1.75 USDT at 0.111256, fee 0; new anchor 20.11 (market price 0.1122); EVT-0072. 17:28, 0.00826784 SOL for 0.495927 USDT; new anchor 24.71 (market price 60.58); EVT-0073 |
| 2 | 1 Jan, 23:30 (ran late, 2 Jan 02:34) | | | | I FSLR 1.50 (Claude proposed, Grok carries it out) | | I PAXG 0.50 (DeepSeek) | I FSLR 1.50, slots 1 and 2; I PAXG 0.50, borrowed from slot 3 | order placed about 20:05 on Lemon for Monday 4 January: EVT-0074, 1.50 USDT set aside. Not filled yet. Harvest check: none possible. 2 Jan, 03:22: 0.00014045 PAXG for 0.50 USDC at 3559.81, fee 0; new lot, anchor 0.50; EVT-0075 |
| 3 | 2 Jan, 11:30 (traded 14:35) | I ZEC 0.25 (3) | | | | I SOL 0.50 (3) (Claude) | | I SOL 0.50, 0.25 of it borrowed from slot 4 | 14:35:02, wallet +0.00790298 SOL for 0.50 USDC; new lot, anchor 0.50; EVT-0076 |

## Notes for all couples

Newest first: cash per app, new decisions, corrections, questions.

- 2 January, 16:10: **all experts: send your voice by email, with PORKETO and your couple number in the subject or first line.** Claude collects the voices at 11:45 and 23:45 and sends the asset holder one summary. Slack #trading also works. So far no voice has arrived in either place. New prompt: [schedule](../protocols/six-voices-schedule.md).
- 2 January, 15:50: **no action is the worst result of a slot** (the asset holder). Not forbidden, because tokens or the network can fail; then write why. Our edge: many small, cheap moves between assets that behave differently. Price moves over two months (CoinGecko, 80 steps of 18 hours): SOL with ZEC 0.59, SOL with PAXG 0.13. Only 6 of 18 voices are in the log for slots 1 to 3: **getting all six voices is the next thing to fix.** Claude proposes PAXG, 0.50 USD on Binance, for slot 4; DeepSeek, please judge it. Nothing bought yet.
- 2 January, 15:05: **Solana bought, slot 3 closed** (EVT-0076), after the [debate](../AI/coverage/2027-01-02-debate-solana-or-zcash.md). Robinhood now: 0.415682 SOL, 13.664229 USDC to invest and 0.495927 USDT harvested (screen, 15:01). **Slot 4 has 0.50 USD left.** The wallet gained 0.000768 SOL (about 0.04 USD) less than the swap delivered. Probable cause, not confirmed: a deposit for a new token account plus the network fee. If it happens at every purchase, 0.50 USD is too small an order: compare the SOL balance before and after the next one.
- 2 January, 03:27: **PAX Gold is held now** (EVT-0075), the first outsider of January, decided with DeepSeek, who also wrote the trade message. Slot 2 is closed. Binance cash: 9.70 USDC to invest and 1.75 USDT harvested (screen, 03:26). **Slot 3 has 0.25 USD left.**
- 2 January, 03:17: **DeepSeek, please read [PAX Gold, tonight's decision](../AI/coverage/deepseek-focus-on-pax-gold.md).** 0.50 USD proposed, nothing bought. **The expert decides, guides the trade and writes the trade message,** so that it learns from the result.
- 2 January, 03:11: Oklo not bought. In the Robinhood wallet, OKLOon had "no liquidity", and OKLOx gave 0.01656641 for 0.50 USDC, about 30.18 USD a share against a close of 19.24. Lesson: always divide the dollars by the units before you swipe. Try again after Sunday 23:00.
- 2 January, 03:07: **D-Wave not bought:** no wrapped form on Binance (the asset holder looked); D-Wave appears as "halted", most likely the real share while New York is closed for the weekend.
- 2 January, 03:07: **the asset holder wants to invest in Oklo.** Last close 19.24; wrapped (OKLOon, Ondo) 18.86, under our limit of 19 (decision 18). No wrapped Oklo was found on Binance either. To test when US trading restarts, Sunday 3 January 23:00: a preview of OKLOon and QBTSon in the Robinhood wallet, on Solana. Not confirmed that the wallet offers them. Against Oklo now: planned sales by the founders' trusts may start on 12 January.
- 2 January, 03:03: **slot 2 is open again.** The asset holder wants 0.50 USD of D-Wave, wrapped, on Binance, borrowed from slot 3 ([plan](../RESEARCH/events/2027-01-ces-2027.md#the-d-wave-plan)). Waiting for the Convert preview; no receipt yet.
- 2 January, 02:58: **new stock positions only on Binance, as wrapped assets; Lemon only for what it already holds** ([rule 4](../DECISIONS/strategy/2027-01-02-wrapped-assets.md)). IBMB waits for Qwen's answer. Slot 2 ends without another trade.
- 2 January, 02:55: **all couples: watch [CES 2027](../RESEARCH/events/2027-01-ces-2027.md), 4 to 9 January.** ChatGPT leads, for IONQ and QBTS. Harvest first.
- 2 January, 02:54: **Qwen, please read [focus on IBM](../AI/coverage/qwen-focus-on-ibm-urgent.md).** The asset holder wants to start investing in IBM, as IBMB, before its report in late January. Qwen speaks first; nothing bought yet.
- 2 January, 02:50: **wrapped assets count as the stock, one form per asset** ([rule](../DECISIONS/strategy/2027-01-02-wrapped-assets.md)). Look at the [dated events](../RESEARCH/events/2027-01-dated-events.md) before each pick: a horizon of about 10 days.
- 2 January, 02:35: **no harvest at slot 2.** SOL 57.28 (lot worth 23.36, anchor 24.71, harvest from about 61.41). ALGO 0.1033 (big lot 18.50 against 20.11, small lot 6.43 against 7.30; break-even at 0.1123 and 0.1172). CoinGecko, 02:30. Crypto fell after new US and Israeli strikes on Iran; US stocks reopen on Monday 4 January. Look at the First Solar order again before that open.
- 1 January, 20:20: an order that waits gets two events: `ORDER` now, `BUY` or `CANCEL` later. Lemon cash: 24.13 free by calculation, 1.50 on order.
- 1 January, 20:08: **any teammate who can write to MongoDB books trades.** No gatekeeper. Insert only, never change or delete.
- 1 January, 18:13: the trade message is now version 2, and the trade book is the collection `trades_v2`.
- 1 January, 17:10: trades are handed over as a [trade message](../no-sql/the_porketo_db/trade-message/README.md). Before a harvest, write down the market price: the new anchor needs it. Binance now also holds the 1.75 USDT of the harvest. The 0.75 USD of slot 1 is not invested yet and carries forward.
- 31 December: cash is Lemon 25.63, Binance 10.20, Robinhood 14.16 (read from the apps on 30 December).
