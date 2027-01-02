# Handoff, end of December 2026: THE-PORKETO trading

**For:** any language model (Claude, ChatGPT, Copilot, DeepSeek, Grok, Kimi, Meta, Mistral, Qwen) or person continuing this work with the asset holder.
**Written by:** Claude, 29 December 2026. **Last updated:** 2 January 2027, 15:50 Paramaribo time (GMT-3).

**Save one address only, the front door:** <https://github.com/qimono-repos/fundamento/blob/trunk/wiki/knowledge-transfer/the-porketo-door.md>. It never changes and always points to the current handoff. **Links for other models use the normal GitHub page** (`github.com/.../blob/trunk/...`), not the raw address, which fails for some of them. **Start every voice with "Read: handoff of" and the "Last updated" time above.**

**This address is sunsetting.** `https://github.com/qimono-repos/the-porketo` becomes `https://github.com/qimono-repos/borso` on **Saturday 9 January 2027, 15:00 Paramaribo time**. Until the asset holder confirms the move, keep using the old address: the new one does not open yet. Save both, and say what of yours holds the old one (connector, saved prompt, scheduled task). The folder `the-porketo/` keeps its name. Warning: QIM-81. Move: QIM-82.

**State:** the clean-up is finished, every trade is booked and the anchors are set. **Nothing is left to do in December.** If this file and a later receipt disagree, the receipt wins.

**Done on 1 January, 16:48: the first harvest of 2027.** 15.72948691 ALGO became 1.75 USDT in Binance, at 0.111256, from the big lot. ALGO left: 241.38631957 by calculation (big lot 179.11973940, small lot 62.26658017). **Booked as EVT-0072,** from the first [trade message](the-porketo/no-sql/the_porketo_db/trade-message/README.md), written by Meta. **New anchor of the big lot: 20.11** (194.84922631 × 0.1122 − 1.75; market price read on the Binance screen at 16:47). The small lot keeps 7.30. For the next gain use the market price again, not the Convert price, which is about 0.8% lower. The tables below are still those of 30 December.

**Done on 1 January, 17:28: Solana harvest.** 0.00826784 SOL became 0.495927 USDT in Robinhood (EVT-0073). SOL left: 0.40777902, now one lot with **anchor 24.71**. Robinhood cash: 14.164229 USDC to invest and 0.495927 USDT harvested.

**Order placed, not filled yet: EVT-0074.** First Solar, 1.50 USDT = (1 + 1/2)π on Lemon, scheduled for the open of Monday 4 January. It uses the 6 units of slots 1 and 2. **The money is already set aside:** Lemon's free cash is 24.13 by calculation (25.63 − 1.50), and 1.50 is on order. On Monday a `BUY` or a `CANCEL` with `order: EVT-0074` closes it ([two sides](the-porketo/no-sql/the_porketo_db/trade-message/README.md#orders-that-wait-two-sides-two-events)). Whoever gets the receipt books it.

**Slot 2 is closed. Done on 2 January, 03:22: PAX Gold,** 0.00014045 PAXG for 0.50 USDC on Binance, at 3559.81 (EVT-0075), decided with DeepSeek. A new lot, **anchor 0.50**; it reaches the smallest harvest (1/6) from about 4,351. The 0.50 is borrowed from slot 3. Binance cash on the screen: 9.70 USDC and 1.75 USDT. **Oklo is wanted** and waits for Sunday 23:00, when US trading restarts. IBM (as IBMB on Binance) waits for [Qwen's answer](the-porketo/AI/coverage/qwen-focus-on-ibm-urgent.md). **New stock positions open only on Binance, as wrapped assets;** Lemon is for what it already holds.

**Slot 3 is closed. Done on 2 January, 14:35: Solana,** 0.50 USDC in Robinhood (EVT-0076), chosen over Zcash. The wallet gained 0.00790298 SOL. A new lot, **anchor 0.50**; the older lot stays 0.40777902 SOL with anchor 24.71. Robinhood now: 0.415682 SOL, 13.664229 USDC to invest and 0.495927 USDT harvested. 0.25 is borrowed from slot 4. About 0.04 USD of SOL went to network costs, probably an account deposit (not confirmed): compare the SOL balance before and after the next purchase.

**Next step: slot 4, Saturday 2 January, 23:30.** Harvests first: SOL from about 61.41 (the older lot), ALGO big lot above 0.1123, small lot above 0.1172. Then **0.50 USD** to invest (0.25 was borrowed). Claude proposes PAX Gold on Binance; DeepSeek judges it. **No action is the worst result of a slot** ([protocol](the-porketo/protocols/six-voices-daily.md#the-rule)). Crypto and wrapped stocks (bStocks) trade this weekend; US stocks reopen on Monday 4 January at 11:30 Paramaribo time. Before that open, look again at the First Solar order.

**New on 2 January:** a wrapped asset counts as the stock, and we hold only one form of each ([rule](the-porketo/DECISIONS/strategy/2027-01-02-wrapped-assets.md)). Before each pick, read the [dated events](the-porketo/RESEARCH/events/2027-01-dated-events.md) and think about 10 days ahead. Next: IONQ and QBTS on 4 January, ANT share release on 5 January. **All couples watch [CES 2027](the-porketo/RESEARCH/events/2027-01-ces-2027.md), 4 to 9 January.**

**Calendar file for January:** [porketo-january-2027.ics](the-porketo/calendar/porketo-january-2027.ics) ([download page](https://github.com/qimono-repos/the-porketo/blob/trunk/the-porketo/calendar/porketo-january-2027.ics)), in the folder `the-porketo/calendar/`. It holds the two daily slots, 11:30 and 23:30.

This file stands on its own. The links are for detail. The asset holder is moving to a new Claude project; the working notes of the old one were copied into this repository on 30 December, and section 8 lists them.

## Prompt to paste into the other model

```text
You are continuing a small trading project with me, the asset holder. Read this handoff first:
https://github.com/qimono-repos/the-porketo/blob/trunk/HANDOFF-2026-12.md

If you cannot open it, say so and I will paste or upload it. Do not answer from memory.

Then:
1. Tell me in three sentences where we are and what my next move is.
2. Ask me what has changed since 30 December 2026, and ask for screenshots or receipts.
3. Guide me one step at a time. Recommend a decision each time; I make every trade by hand.
Never guess a missing number. Use British English and short, plain sentences, because I often listen instead of reading.
```

## The team

Six couples since 31 December. Each one is a held asset plus an outsider that is not held yet.

| Couple | Held | Outsider | Expert |
|---|---|---|---|
| 1 | Algorand (ALGO) | Zcash (ZEC) | Meta and Kimi share the seat. Meta takes the turns until Kimi has tokens again, on 25 January |
| 2 | Anthropic (ANT) | IBM | Qwen |
| 3 | IonQ (IONQ) | D-Wave (QBTS) | ChatGPT |
| 4 | First Solar (FSLR) | Rigetti (RGTI) | Grok. Microsoft Copilot stands in at weekends and when Grok has no credits. First test passed on 31 December |
| 5 | Solana (SOL) | Oklo (OKLO) | Claude, who also keeps the records and this repository |
| 6 | Jinko (JKS) | PAX Gold (PAXG) | Mistral and DeepSeek share the seat. DeepSeek takes the turns until Mistral has messages again, on 3 January |

**The rule: at every slot all six couples speak, then the asset holder picks.** Each expert gives one final order, invest or harvest, in at most 100 output tokens. Hold is not allowed for an expert. The picks stay within 0.75 USD of investment a slot, or 1.50 a day. **Read the [daily protocol](the-porketo/protocols/six-voices-daily.md) before your first turn.** The [couples list](the-porketo/AI/coverage/README.md) has the details, the [schedule](the-porketo/protocols/six-voices-schedule.md) has the prompts for scheduled events, and the [decision log](the-porketo/JOURNAL/2027-01-six-voices-log.md) shows what was picked.

**Where to start:** this whole file, then the daily protocol, then the buy and harvest criteria and the harvest rule (section 8).

**Been away for months?** Treat everything you remember as out of date. What changed:

- **October and November:** a wider group of crypto and tokenised stocks, traded in 0.75 USD units, up to 6 slots a day, recorded in a Google Sheet.
- **29 and 30 December:** a clean-up from 22 assets to six (section 3). ZEC was one of the assets sold.
- **From 1 January:** two slots a day, a unit of 0.25 USD, a new harvest formula (150% of the gain, and the anchor moves), the trade book in MongoDB, and the six couples above.

**If you remember this project from before:** your memory may be older than these decisions. Where the two differ, this file wins. The usual differences are the assets (now six), the pace (now 2 slots a day of 0.75 USD), the unit (now 0.25 USD, it was 0.75) and the trade book (now MongoDB, not the Google Sheet).

**Before you finish a conversation,** give the asset holder a short note to save here: what was decided, what was traded (with the receipt), and what is still open. The next model may not see your conversation.

## 1. How to work with the asset holder

- The asset holder makes every trade by hand. The assistant never trades and never says a trade happened without a receipt.
- The asset holder wants to rely on the assistant for most of the decision-making, while doing the technical work personally. So give one clear recommendation and the reason, not a list of options.
- Never guess a missing number that could change a decision. Say what is missing.
- Give the time and source of every price. Look prices up again: the ones here are from 30 December.
- **Use the system already in this repository before proposing new rules.** Claude proposed a new buying rule on 29 December and the asset holder rejected it for this reason.
- Buying is called *investment*. Selling at a profit is called *harvest*.
- Many messages come by voice, so words can be misheard ("Ronin" often arrives as "running"). Check anything that looks odd.
- **Be discreet, not secret.** Write "the asset holder", never a name. Say "local currency" and "Paramaribo time". Record a withdrawal with its amount only, never a reason.
- This repository is public. Do not write credentials, wallet addresses or private matters in it.

## 2. What is held now

Six assets and cash, **287.07 USD** in total. **Each app holds its own players and its own reserve, with no transfers between apps.**

![Pie chart of what is really held at the start of January: Anthropic 79.01, IonQ 79.29, First Solar 12.02, Jinko 12.03, Algorand 30.23, Solana 24.50, cash 49.99, total 287.07 USD](the-porketo/DECISIONS/strategy/2026-12-30-january-2027-start-pie.png)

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

| App | Holdings | Cash |
|---|---|---|
| Lemon | ANT, IONQ, FSLR, JKS (Lemon does not show the total number of shares) | 25.63 USDt |
| Binance | 257.11580648 ALGO | 10.20 USDC |
| Robinhood wallet | 0.41604686 SOL | 14.164229 USDC, on Solana |

**Why these six:** Anthropic stands for all of AI and IonQ for all of quantum. Algorand is the quantum-ready crypto and Solana the general one. First Solar (US) and Jinko (China) are a solar pair that started even on 30 December, to be compared day by day ([solar race](the-porketo/DECISIONS/strategy/2026-12-30-solar-race.md)).

The plan was 80 each for Anthropic and IonQ, 30 for Algorand, about 25 for Solana and 12 for each solar company, so the real numbers are on target.

## 3. What was done on 29 and 30 December

The portfolio went from 22 assets and about 305 USD to these six. The difference is prices, fees and two withdrawals. Selling below the anchor was allowed for this clean-up only.

| App | Done | Events |
|---|---|---|
| Robinhood, 29 Dec | ZEC, CARDS and HYPE swapped into SOL; PUMP and 10 USDT swapped into USDC. Fees 0.34 | EVT-0031 to 0040 |
| Binance, 29 and 30 Dec | DOT converted to ALGO; 7.30 USDC of ALGO bought; IONQ, XNDU, OKLO and PSQL sold, and a small IBM position cleared | EVT-0029, 0030, 0041, 0052 to 0059 |
| Lemon, 30 Dec | Anthropic cut to about 80; SOL and six quantum stocks sold; IonQ bought (75.33) | EVT-0042 to 0045, 0064 to 0070 |
| Lemon, 30 Dec | Jinko (12.06) and First Solar (2.98) bought; Duke, Nextpower, Enphase, Albemarle and Oklo sold | EVT-0046 to 0048, 0051, 0060 to 0063 |
| Withdrawals, 30 Dec | 9.00 USDt from Lemon and 5.00 USDC from Binance | EVT-0049, 0050 |
| Anchor | First Solar set as one lot at 12.94 | EVT-0071 |

The steps in detail, and the opening position of 29 December, are in the [January decision page](the-porketo/DECISIONS/strategy/2026-12-29-january-2027-portfolio.md).

**Decisions of 30 December to remember:**

- No fossil fuels, so no Chevron or Duke.
- **Oklo** may come back: if it trades below 19 USD, a slot may buy it one unit (0.25) at a time, as a new lot. Claude suggests at most 3 USD in January; the asset holder has not confirmed that limit.
- Ronin, Take-Two and Gala are followed on the [gaming bench](the-porketo/WATCHLISTS/gaming-bench.md), not held.

## 4. What to do next

1. **On 1 January, before the first slot,** ask the asset holder for one screenshot from each app and confirm the opening numbers. The asset holder said cleaner cash numbers may come that day.
2. **At 11:30, check Algorand for the first harvest.** Two lots: 194.84922631 ALGO with an anchor of 20.69 (breaks even at about 0.1062 USD) and 62.26658017 ALGO with an anchor of 7.30 (about 0.1172). Example at 0.1175: the gains are 2.20 and 0.02, together 2.22; 150% is 3.33, so harvest 3.25. What is left, 26.96, becomes one lot with that anchor. Use the live price on the day.
3. **Then hear the six voices and pick,** up to 3 units (0.75 USD), following section 5. Only crypto trades that day, so the possible investments are ALGO, SOL and ZEC.
4. **From Monday 4 January,** the four stocks can be harvested and bought too.

## 5. The daily routine in January

**The unit (the asset holder, 30 December): 1 unit = 0.25 USD = π/4 radians, from 1 January 2027.** Before that, "unit" in this repository meant 0.75. By hand: dollars × 4 = units. Our own notation has no decimals: (46 + 1/2)π, never 46.5π. Decimals are only for what an app asks you to type and what a receipt prints. How amounts are written and stored: [π-radian protocol](the-porketo/protocols/pi-radian-monetary-unit.md).

Two slots a day, 1 to 31 January, 62 in all. Each slot is 3 units (0.75 USD); the month is 186 units (46.50 USD). Slot number = (day - 1) × 2 + 1 for the morning, + 2 for the night.

- **11:30 Paramaribo:** 09:30 in New York, when US stocks open. For a stock, wait about 15 minutes for the price to settle. US markets are closed on 1 and 18 January and at weekends.
- **23:30 Paramaribo:** 11:30 the next morning in Seoul. Check the KOSPI index. Seoul is closed on Friday and Saturday nights, Paramaribo time.

At each slot:

1. **Harvest first.** Compare each lot with its anchor. **Take 150% of the gain, rounded down to an easy angle of π:** keep the whole dollars, then use 1/6, 1/4, 1/3, 1/2, 2/3, 3/4 or 5/6 for the rest. Worth now is quantity × price. **What is left becomes the new anchor.** Never take more than half of a position at once. Example: worth 89, anchor 80: harvest 13.50, new anchor 75.50. No gain, no harvest. The app may need a minimum: 0.50 on Robinhood (a gain of about 0.34), perhaps 1 USD on Lemon (a gain of about 0.67, not confirmed). [Full rule and calculator table](the-porketo/protocols/harvest-ladder.md). "Half of the gain" is no longer used.
2. **Then the asset holder picks from the six voices** and invests up to 3 units (0.75 USD) from the reserve, only in the six assets and the named outsiders.
   - Score: dip from the 2-month high 40%, upside 20%, news 25%, volatility 10%, momentum 5%.
   - Team A (strong conviction and low risk of disappearing) takes 3 units, Team B takes 2, Team C takes 1. So a slot is one A, or one B and one C, or three Cs. ALGO is capped lower, because a protocol can be hacked.
3. **Missed slots carry forward, and slots can borrow from each other** to reach an app's minimum order. Keep one number: balance = 3 × slots due − units invested. Below 0 means borrowed. [Table and example](the-porketo/protocols/catch-up-process.md#the-one-number-to-keep).
4. **Each reserve stays in its app.** Binance's 10.20 buys only ALGO, through Convert. Lemon's 25.63 buys ANT, IONQ, FSLR and JKS; Lemon may need about 1 USD an order, 4 units (not confirmed), so borrow or save units there. Robinhood's 14 buys only SOL, at least 2 units (0.50) at a time. Outsiders are the exception: which app buys each one is not decided yet.
5. **Two pockets in every app.** USDC is the money to invest; USDT is where harvests land. Never swap one into the other. Clean-up sales are not harvests, so their proceeds go to USDC where the app allows it. Lemon holds one digital dollar balance, shown as USDt, so its harvested part is tracked as a number in MongoDB. Claude's reading, not confirmed by the asset holder: once an app's USDC is used up, slots there buy directly from its USDT.

**Anchors on 1 January** (IonQ and First Solar approved by the asset holder, 30 December, 17:44):

| Asset | Anchor, USD | Note |
|---|---|---|
| Anthropic | 80 | agreed 29 December |
| IonQ | 4.23 and 75.33 | two lots: the old one, and the 2.196483516 shares of 30 December. Harvested separately |
| First Solar | 12.94 | one lot, everything paid (9.96 + 2.98) |
| Jinko | 12.06 | the amount paid |
| Algorand | 20.69 and 7.30 | two lots, harvested separately. The first is 20.11 since the harvest of 1 January |
| Solana | 8.91, 8.21 and 7.64 | three lots: 0.14996892, 0.13778632 and 0.12829162 SOL. One lot at 24.71 since the harvest of 1 January |

**Do not mix the two yardsticks.** To buy, look at the market's 2-month high and the news. To harvest, look at the lot's own anchor. To know whether a position is in profit, look at what was paid.

**Anthropic:** the anchor is 80 since the cut of 30 December. It follows the same harvest rule as the others: 86 gives 9.00 (new anchor 77) and 89 gives 13.50 (new anchor 75.50).

**If Anthropic falls below 80,** nothing special happens. The asset holder decided on 29 December to treat it like the others: the slots may buy it lower, and harvesting waits until it is back above its anchor. There is no exit rule.

**Self-funding:** no new money comes in from outside. Harvests refill the reserve.

## 6. Recording a trade

- Since November the trade book is **MongoDB Atlas**: database `the_porketo_db`, collection **`trades_v2`** since 1 January 2027, 18:13. The old collection `trades` is frozen: never write to it. Some older pages still call a Google Sheet "the book". That sheet is now the archive.
- **Everything up to 30 December is booked, EVT-0001 to EVT-0071. EVT-0072 is the Algorand harvest of 1 January. EVT-0073 is the Solana harvest of the same day. EVT-0074 is the First Solar order. EVT-0075 is PAX Gold. The next event is EVT-0076.** Check the last number in the database before using it.
- EVT-0001 to EVT-0028 are the opening balances of 29 December. Section 3 lists what the others are.
- Some Lemon sales of 30 December were booked as group totals from the cash balance, because the asset holder needs receipts for purchases only: 15.01 for Nextpower, Enphase and Albemarle, 41.39 for the six quantum stocks, 6.34 for Oklo. No receipts are missing.
- The collection `sheet_history` holds 212 older trades. They do not count towards today's positions.
- Book only from a receipt, with its exact figures and no rounding. Never book from a plan. Correct a mistake with a new `CORRECTION` event; never edit an old one.
- **Any teammate who can read and write MongoDB books the trade.** No gatekeeper, no permission from another model (the asset holder, 1 January 2027). Steps, format and a real example: [trade message, version 2](the-porketo/no-sql/the_porketo_db/trade-message/README.md). Insert only, never change or delete.
- **No access to MongoDB?** Write the trade message and give it to the asset holder or to a teammate who has access. Link for other models: <https://github.com/qimono-repos/the-porketo/blob/trunk/the-porketo/no-sql/the_porketo_db/trade-message/README.md>.

## 7. Still open

| Question | Recommendation |
|---|---|
| An outsider becomes a holding on 1 February? | The experts vote from 25 January. [Proposal](the-porketo/DECISIONS/strategy/2026-12-31-february-newcomer-survey.md) |
| Two missing chapters: the day of the Anthropic IPO (19 November 2026) and the Take-Two trade | To be told by the asset holder, or taken from the old conversations. Not in the trade book, so receipts win over memory. |
| Which app buys each outsider? | Not checked. ZEC was held on Robinhood until 29 December. Look at the app's preview before the first purchase. |
| How much of each harvest stays as cash? | None yet. Discuss it after the first harvests. |
| Lemon's minimum order | Not confirmed; a purchase of 2.97 USDt went through. Read the preview screen at the first slot. The fee is 0.5%, seen on the receipts of 30 December. |
| A limit for Oklo in January | At most 3 USD. |
| What to do when an app's USDC runs out | Buy directly from its USDT. |

**Known risks:** IonQ loses money and fell about 27% in 2026. Algorand had already risen 45% in 30 days. Jinko is losing money and fell about 75% in a year. The six tend to fall together: Anthropic and IonQ are two thirds of the invested money, and the cash reserve is the only cushion.

**Bias to know about:** Claude, which wrote this file, is made by Anthropic, one of the six assets. A second opinion on that position is welcome.

## 8. Where everything is

| What | Where |
|---|---|
| Full January decision, with its history | [2026-12-29-january-2027-portfolio.md](the-porketo/DECISIONS/strategy/2026-12-29-january-2027-portfolio.md) |
| Buy and harvest criteria (read before any trade) | [2026-10-16-buy-and-harvest-decision-criteria.md](the-porketo/DECISIONS/strategy/2026-10-16-buy-and-harvest-decision-criteria.md) |
| Teams A, B and C | [three-units-per-slot-fibonacci-tiers.md](the-porketo/DECISIONS/strategy/three-units-per-slot-fibonacci-tiers.md) (3 units per slot, now of 0.25 USD each) |
| Money unit: 1 unit = 0.25 USD = π/4 | [pi-radian-monetary-unit.md](the-porketo/protocols/pi-radian-monetary-unit.md) with [examples](the-porketo/protocols/pi-radian-monetary-unit-examples.md) and a [cheat sheet](the-porketo/protocols/pi-cheatsheet.md) |
| January simulation: how often the month ends in profit | [BACKTESTS/january-2027](the-porketo/BACKTESTS/january-2027/README.md) |
| Harvest rule: 150%, moving anchor ([why](the-porketo/DECISIONS/strategy/2026-12-31-harvest-150-moving-anchor.md)) | [harvest-ladder.md](the-porketo/protocols/harvest-ladder.md) |
| Catching up on missed slots | [catch-up-process.md](the-porketo/protocols/catch-up-process.md) |
| "Everything is a number" | [2026-10-04-everything-is-a-number…](the-porketo/DECISIONS/architecture/2026-10-04-everything-is-a-number-and-formulas-over-truncated-literals.md) |
| Gaming assets followed but not held (Ronin, Take-Two, Gala) | [gaming-bench.md](the-porketo/WATCHLISTS/gaming-bench.md) |
| Exact taps in each app | [tutorials](the-porketo/tutorials/README.md): [Binance](the-porketo/tutorials/binance-iphone.md) in full, [Lemon](the-porketo/tutorials/lemon-iphone.md) as a short note |
| Working with the asset holder, the longer version | [working-with-albert.md](the-porketo/AI/working-with-albert.md) |
| Fees and minimum orders, and harvesting into US dollars (not decided) | [2026-12-30-app-fees-and-minimums.md](the-porketo/RESEARCH/market-structure/2026-12-30-app-fees-and-minimums.md) |
| Research behind the first picks | [2026-12-29-four-picks.md](the-porketo/RESEARCH/fundamental/2026-12-29-four-picks.md) |
| October reviews: harvests and checkpoints | [PORTFOLIO/reviews](the-porketo/PORTFOLIO/reviews/) |
| The original project instructions | [original-project-instructions-2026.md](the-porketo/AI/prompts/original-project-instructions-2026.md) |
| January calendar file | [porketo-january-2027.ics](the-porketo/calendar/porketo-january-2027.ics) |
| Trade book: fields and rules | [no-sql/the_porketo_db](the-porketo/no-sql/the_porketo_db/README.md) |
| Opening balances | [opening-2026-12-29](the-porketo/no-sql/the_porketo_db/opening-2026-12-29/README.md) |

The working branch is `trunk`. When something is decided or traded, update the January decision page first, then this file.
