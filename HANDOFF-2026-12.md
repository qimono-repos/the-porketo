# Handoff, end of December 2026: THE-PORKETO trading

**For:** any language model (ChatGPT, Mistral, Gemini, Grok, Claude) or person continuing this work with Albert.
**Written by:** Claude, 2026-12-29, 20:35 Paramaribo time (GMT-3).
**State:** the January 2027 plan is approved. **The clean-up trades are done (section 4, updated 30 December, 17:34).** If this file and a later receipt disagree, the receipt wins.

This file stands on its own. The links are for detail.

## Prompt to paste into the other model

```text
You are continuing a small trading project with me, Albert. Read this handoff first:
https://github.com/qimono-repos/the-porketo/blob/trunk/HANDOFF-2026-12.md
(plain text: https://raw.githubusercontent.com/qimono-repos/the-porketo/trunk/HANDOFF-2026-12.md)

If you cannot open it, say so and I will paste or upload it. Do not answer from memory.

Then:
1. Tell me in three sentences where we are and what my next move is.
2. Ask me which moves are already done, and ask for screenshots or receipts.
3. Guide me one step at a time. Recommend a decision each time; I make every trade by hand.
Never guess a missing number. Use British English and short, plain sentences, because I often listen instead of reading.
```

## The team

| Model | Part in January | Where to start |
|---|---|---|
| Claude | Decisions, records and this repository | This file, then the January decision page |
| ChatGPT | Decisions, in short conversations. Knows the project already. | Sections 2, 4 and 7 only. Open the rest when a question needs it. |
| Grok | Decisions, from 1 January 2027. Knows the project already. | This whole file, then ask Albert what has changed since 29 December |
| Mistral | Second opinion. New to the team. | This whole file, then the buy and harvest criteria and the harvest rule (section 8) |

**If you remember this project from before:** your memory may be older than these decisions. Where the two differ, this file wins. The usual differences are the assets (now six), the pace (now 2 slots a day of 0.75 USD), the unit (now 0.25 USD, it was 0.75) and the trade book (now MongoDB, not the Google Sheet).

**Before you finish a conversation,** give Albert a short note to save here: what was decided, what was traded (with the receipt), and what is still open. The next model may not see your conversation.

## 1. How to work with Albert

- Albert makes every trade by hand. The assistant never trades and never says a trade happened without a receipt.
- Albert wants to rely on the assistant for most of the decision-making, while doing the technical work personally. So give one clear recommendation and the reason, not a list of options.
- Never guess a missing number that could change a decision. Say what is missing.
- Give the time and source of every price. Look prices up again: the ones here are from 29 December.
- **Use the system already in this repository before proposing new rules.** Claude proposed a new buying rule on 29 December and Albert rejected it for this reason.
- Buying is called *investment*. Selling at a profit is called *harvest*.
- Many messages come by voice, so words can be misheard ("Ronin" often arrives as "running"). Check anything that looks odd.
- This repository is public. Do not write credentials, wallet addresses or private matters in it.

## 2. The approved January portfolio

Six assets and a cash reserve, about 288 USD in total. Albert approved it on 29 December and added Jinko on 30 December. **Each app holds its own players and its own reserve, with no transfers between apps** (20:48). Values in USD, from screenshots taken that day at 19:34 to 19:36.

| Asset | Ticker | Role | On 29 December | Target | Difference | Where |
|---|---|---|---|---|---|---|
| Anthropic | ANT | Stands for all of AI | 100.41 | 80 | -20 | Lemon only |
| IonQ | IONQ | Stands for all of quantum | 14.14 | 80 | +66 | Lemon only |
| Solana | SOL | Crypto | 32.19, in Lemon | about 25, in Robinhood | -7 | Robinhood only |
| Algorand | ALGO | Quantum-ready crypto | 18.92 | 30 | +11 | Binance only |
| First Solar | FSLR | Solar, US | 9.28 | 12 | +3 | Lemon only |
| Jinko | JKS | Solar, China | 0 | 12 | +12 | Lemon only |
| Reserve | cash | Pays for the daily slots | 0.74 | about 50 | +49 | Lemon 26, Binance 10, Robinhood 14 |

![Pie chart of the targets in the table above](the-porketo/DECISIONS/strategy/2026-12-29-january-2027-split-pie.png)

Selling everything else pays for this. It turns about 41 USD of paper losses into real ones. Albert accepts that, this once.

## 3. Everything held on 29 December

| Place | Total | Stays | To be sold |
|---|---|---|---|
| Lemon Cash | 220.94 | ANT 100.41 (80 of it), FSLR 9.28, IONQ 4.40, cash 0.74 | RGTI 9.66, DUK 9.61, QNT 9.07, QBTS 8.80, OKLO 6.69, XNDU 6.54, INFQ 6.38, NXT 5.84, ENPH 5.16, ALB 4.42, QUBT 1.75, SOL 32.19 (0.54404182 SOL) |
| Binance | 45.56 | ALGO 18.92 (168.09126876) | IONQ 9.74 (0.30497795), XNDU 6.50 (2.00 shares), PSQL 4.54 (0.868), DOT 3.05 (5.88), OKLO 2.79 (0.13855088) |
| Robinhood wallet | 38.99 | nothing | To swap into SOL: ZEC 9.01, CARDS 8.00, HYPE 7.67. To swap into USDC: USDT 10 (on Ethereum), PUMP 4.32 |

Lemon does not show how many units of each stock are held.

## 4. Next moves, in order

**The real distribution at the start of January** (asked for by Albert, 30 December, 17:41):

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

**Now, 30 December, 17:34 Paramaribo time** (screenshots and Albert's readings; Robinhood confirmed on screen at 17:41):

| App | In place | Cash | Still to do |
|---|---|---|---|
| Robinhood | SOL 0.41604686 (about 25) | 14.16 USDC | nothing |
| Binance | ALGO 257.11580648 (about 30) | 10.20 USDC (17:34, after 5.00 withdrawn from Binance) | nothing |
| Lemon | IONQ 79.29, ANT 79.01 (both 16:48; IONQ receipt: 2.196483516 at 34.13, 75.33 USDt debited); JKS 12.03, FSLR 12.02 (17:20) | 25.63 USDt (read by Albert, 17:32, after 9.00 withdrawn from Lemon) | nothing. DUK, NXT, ENPH, ALB and OKLO are sold; the sales are booked from cash totals, so no more receipts are needed (Albert, 17:42) |

**All steps are done.** They are kept for the record.

**1. Robinhood: FINISHED 29 Dec 22:51 Paramaribo time.** Holds SOL 0.41604686 and USDC 14.164229 (Solana), 38.89 in total (EVT-0031 to EVT-0040). Old text kept below for the record. **Robinhood, as soon as possible.** It covers the network fee on swaps of 0.50 or more. Its page no longer shows an end date (an October copy said 31 December), but the cover can stop without notice. Trust the fee shown on screen.
   1. In the wallet, swap ZEC, CARDS and HYPE into SOL. The swap fee is about 0.85%.
      - **ZEC done 29 Dec 22:20 Paramaribo time (EVT-0031/0032):** 0.0103275 ZEC to 0.14996892 SOL (8.91), other fees 0.08, network fee covered. The quote said 0.15025605 SOL; the 0.00028713 gap is unexplained. 
      - **CARDS done 29 Dec 22:31 Paramaribo time (EVT-0033/0034):** 55.527806 CARDS to 0.13778632 SOL (8.21), swap fees 0.07, network fee covered; matches the quote. SOL then 0.28775524 (17.14).
      - **HYPE done 29 Dec 22:42 Paramaribo time (EVT-0035/0036):** 0.11801089 HYPE to 0.12829162 SOL (7.64) via Jupiter, swap fees 0.07, network fee covered; 0.00008376 SOL below the quote (inside the 1% slippage). **SOL now 0.41604686 (24.79). Step 1 complete.**
   2. Leave the SOL there. Nothing is sent to another app.
   3. **Done 30 Dec 01:51:59 UTC (EVT-0039/0040):** 10 USDT to 9.89565 USDC on Solana via 0x API, swap fees 0.08, network fee covered, no ETH needed. USDC now 14.164229. Original step: Swap the 10 USDT on Ethereum into USDC on Solana. Albert decided on 29 December to stop parking it and accepts losing some fee. The USDT is still held until Albert reports this swap. It crosses networks (0.73% plus about 0.12%); the bridge fee is not covered and not known yet, and a first-time approval may ask for ETH, which the wallet does not hold. If it asks for ETH, stop and look for another route.
   4. Swap PUMP into USDC on Solana. That makes about 14 free to invest in SOL.
      - **PUMP done 29 Dec 22:47 Paramaribo time (EVT-0037/0038):** 1264.192064 PUMP to 4.268579 USDC (Solana) via Jupiter, swap fees 0.04, network fee covered; matches the quote. Only the 10 USDT (step 3) is left.

**2. Binance: DONE 30 December.** Sell everything except ALGO. Stock orders cost 0.17, and the minimum investment is 5.
   1. Sell all of IONQ and all of XNDU.
   2. For OKLO and PSQL, try a plain full sale first. Whether sales under 5 are allowed is not confirmed. If blocked, buy just enough to pass it, then sell everything.
   3. ~~Sell DOT with Convert.~~ **Done 30 Dec ~01:05 UTC (EVT-0029/0030):** 5.88 DOT converted to 26.75795755 ALGO, fee 0. An unfilled limit sell from 24 Oct (DOT/USDC 1.15) had locked the DOT; it was cancelled first. Check Spot and Stock open orders before selling OKLO and PSQL: the same lock may apply.

**3. ALGO: DONE 30 December.** 7.30 USDC bought 62.26658017 ALGO (EVT-0041). It is now about 30.

**4. Lemon: DONE 30 December.** Sell SOL, RGTI, QBTS, QNT, XNDU, INFQ and QUBT, and cut ANT to 80. The quantum sales still need their receipts.
   - **ANT cut done 30 Dec 16:34-16:36 Paramaribo time (EVT-0042 to EVT-0044):** 0.07882 ANT at 151.68 paid out in local currency by mistake, then converted to 11.35 USDt (the detour cost about 0.55); 0.06 ANT at 151.54, net 9.04 USDt. ANT now 79.38, anchor now 80. Lemon USDt 21.12.
   - **SOL sold 30 Dec by 16:40 Paramaribo time (EVT-0045):** all 0.54404182 SOL for 31.66 USDt net (fee not captured). Lemon holds no SOL. Lemon USDt 52.78.

**5. Lemon, last step: the diversity pick.** On 30 December, 17:10, Albert chose a solar pair, FSLR and Jinko (JKS), and ruled out fossil fuels (so no CVX or DUK). At 17:15 Albert set 12 USD for each, an even start. **Both bought at 17:18 and 17:19:** JKS at 6.73, FSLR at 145.96. DUK, NXT, ENPH and ALB were sold by 17:28. OKLO was sold as well, by 17:32. From 1 January, if it trades below 19 USD, a slot may buy it back one unit (0.25) at a time. See decisions 17 and 18 of the decision page.

**6. IonQ: done 30 December.** Albert bought it up to 79.29 in one go. The buys planned for 5 and 19 January are cancelled, for IonQ and for ALGO.

Lemon charged 0.5% per trade on earlier receipts. Its current fee and minimum order are not confirmed.

## 5. The daily routine in January

**The unit (Albert, 30 December): 1 unit = 0.25 USD = π/4 radians, from 1 January 2027.** Before that, "unit" in this repository meant 0.75. By hand: dollars × 4 = units. Our own notation has no decimals: (46 + 1/2)π, never 46.5π. Decimals are only for what an app asks you to type and what a receipt prints. How amounts are written and stored: [π-radian protocol](the-porketo/protocols/pi-radian-monetary-unit.md).

Two slots a day, 1 to 31 January, 62 in all. Each slot is 3 units (0.75 USD); the month is 186 units (46.50 USD). Slot number = (day - 1) × 2 + 1 for the morning, + 2 for the night.

- **11:30 Paramaribo:** 09:30 in New York, when US stocks open. For a stock, wait about 15 minutes for the price to settle. US markets are closed on 1 and 18 January and at weekends.
- **23:30 Paramaribo:** 11:30 the next morning in Seoul. Check the KOSPI index. Seoul is closed on Friday and Saturday nights, Paramaribo time.

At each slot:

1. **Harvest first.** Compare each lot with its anchor, which is the amount really paid for it. **Take half of the gain, rounded down to an easy angle of π:** keep the whole dollars, then use 1/6, 1/4, 1/3, 1/2, 2/3, 3/4 or 5/6 for the rest. Value now is quantity × price. Examples: 89 against 80 gives 4 + 1/2 (type 4.50); 88.90 gives 4 + 1/3 (type 4.33). No gain, no harvest. The app may need a minimum: 0.50 on Robinhood, perhaps 1 USD on Lemon (not confirmed). [Full rule and calculator table](the-porketo/protocols/harvest-ladder.md). The steps of 0.30, 0.45 and so on are no longer used.
2. **Then invest 3 units (0.75 USD)** from the reserve, only in the six assets.
   - Score: dip from the 2-month high 40%, upside 20%, news 25%, volatility 10%, momentum 5%.
   - Team A (strong conviction and low risk of disappearing) takes 3 units, Team B takes 2, Team C takes 1. So a slot is one A, or one B and one C, or three Cs. ALGO is capped lower, because a protocol can be hacked.
3. **Missed slots carry forward, and slots can borrow from each other** to reach an app's minimum order. Keep one number: balance = 3 × slots due − units invested. Below 0 means borrowed. [Table and example](the-porketo/protocols/catch-up-process.md#the-one-number-to-keep).
4. **Each reserve stays in its app.** Binance's 10.20 buys only ALGO, through Convert. Lemon's 25.63 buys ANT, IONQ, FSLR and JKS; Lemon may need about 1 USD an order, 4 units (not confirmed), so borrow or save units there. Robinhood's 14 buys only SOL, at least 2 units (0.50) at a time.
5. **Two pockets in every app.** USDC is the money to invest; USDT is where harvests land. Never swap one into the other. Clean-up sales are not harvests, so their proceeds go to USDC where the app allows it. Lemon may not offer USDC (Albert is checking); if not, track its harvested part as a number in MongoDB. Claude's reading, not confirmed by Albert: once an app's USDC is used up, slots there buy directly from its USDT.

**Anchors on 1 January** (IonQ and First Solar approved by Albert, 30 December, 17:44):

| Asset | Anchor, USD | Note |
|---|---|---|
| Anthropic | 80 | agreed 29 December |
| IonQ | 4.23 and 75.33 | two lots: the old one, and today's 2.196483516 shares. Harvested separately |
| First Solar | 12.94 | one lot, everything paid (9.96 + 2.98) |
| Jinko | 12.06 | the amount paid |
| Algorand | 20.69 and 7.30 | two lots, harvested separately |
| Solana | the amount paid in each of the three swaps | EVT-0032, EVT-0034 and EVT-0036 in the trade book |

**Do not mix the two yardsticks.** To buy, look at the market's 2-month high and the news. To harvest, look at the lot's own anchor.

**Anthropic:** the anchor is 80 once the position has been cut to 80. Until then it is 100. It follows the same harvest rule as the others: 86 gives 3.00 and 89 gives 4.50.

**If Anthropic falls below 80,** nothing special happens. Albert decided on 29 December to treat it like the others: the slots may buy it lower, and harvesting waits until it is back above its anchor. There is no exit rule.

**Self-funding:** no new money comes in from outside. Harvests refill the reserve.

## 6. Recording a trade

- Since November the trade book is **MongoDB Atlas**: database `the_porketo_db`, collection `trades`. Some older pages still call a Google Sheet "the book". That sheet is now the archive.
- EVT-0001 to EVT-0028 are the opening balances of 29 December. **EVT-0029 and EVT-0030 are the DOT to ALGO convert of 30 December. EVT-0031 and EVT-0032 are the ZEC to SOL swap. EVT-0033 and EVT-0034 are the CARDS to SOL swap. EVT-0035 and EVT-0036 are the HYPE to SOL swap. EVT-0037 and EVT-0038 are the PUMP to USDC swap. EVT-0039 and EVT-0040 are the USDT to USDC swap, which finishes Robinhood. EVT-0041 is the Binance ALGO buy (new lot, anchor 7.30). EVT-0042 to EVT-0044 are the Lemon ANT cut. The Binance stock exits and IBM dust trades are drafted in the-porketo/no-sql/the_porketo_db/pending/ and not booked yet. EVT-0045 is the Lemon SOL sale. EVT-0046 and EVT-0047 are the solar race buys (JKS 12.06, FSLR top-up 2.98; see the-porketo/DECISIONS/strategy/2026-12-30-solar-race.md). The Lemon quantum exits and IonQ buy are pending. EVT-0048 is the Lemon Duke sale (9.48 USDt net; share count unconfirmed). EVT-0049 is a withdrawal of 9.00 USDt from Lemon (balance 25.63). EVT-0050 is 5.00 USDC taken out of Binance (balance 10.20). Free cash about 49.99: Lemon 25.63, Binance 10.20, Robinhood 14.16. EVT-0051 corrects the Duke share count to 0.074470086. EVT-0052 to EVT-0059 are the Binance stock exits and the IBM dust round trip (fees 0.17 each, calculated). Binance holds only ALGO and USDC. EVT-0060 to EVT-0062 are the Lemon NXT, ENPH and ALB sales (cash as a group total, 15.01) and EVT-0063 the Lemon OKLO sale (net 6.34, calculated). EVT-0064 is the Lemon IonQ buy (75.33 debited, anchor open) and EVT-0065 to EVT-0070 the six Lemon quantum sales (cash as a group total, 41.39). Everything from 30 December is booked. The next event is EVT-0071.** Check the last number in the database before using it.
- The collection `sheet_history` holds 212 older trades. They do not count towards today's positions.
- Book only from a receipt, with its exact figures and no rounding. Never book from a plan. Correct a mistake with a new `CORRECTION` event; never edit an old one.
- **No access to MongoDB?** Write each trade in this form and ask Albert to save it for later booking:

```text
EVT-____ | local date and time | BUY or SELL | harvest yes/no | asset | quantity | price | amount paid or received | fee and its currency | venue | method | order number | slot | amount decided, in units of 0.25
```

## 7. Still open

| Question | Recommendation |
|---|---|
| How much of each harvest stays as cash? | None yet. Discuss it after the first harvests. |
| Anchors for the new purchases | Use the existing rule: each purchase is its own lot, and its anchor is the amount paid. |
| Lemon's current fee and minimum order | Read them on Lemon's preview screen at the first sale. |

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
| Harvest rule | [harvest-ladder.md](the-porketo/protocols/harvest-ladder.md) |
| Catching up on missed slots | [catch-up-process.md](the-porketo/protocols/catch-up-process.md) |
| "Everything is a number" | [2026-10-04-everything-is-a-number…](the-porketo/DECISIONS/architecture/2026-10-04-everything-is-a-number-and-formulas-over-truncated-literals.md) |
| Gaming assets followed but not held (Ronin, Take-Two, Gala) | [gaming-bench.md](the-porketo/WATCHLISTS/gaming-bench.md) |
| Exact taps in each app (Binance on the iPhone so far) | [tutorials](the-porketo/tutorials/README.md) |
| January calendar file | [porketo-january-2027.ics](the-porketo/calendar/porketo-january-2027.ics) |
| Trade book: fields and rules | [no-sql/the_porketo_db](the-porketo/no-sql/the_porketo_db/README.md) |
| Opening balances | [opening-2026-12-29](the-porketo/no-sql/the_porketo_db/opening-2026-12-29/README.md) |

The working branch is `trunk`. When something is decided or traded, update the January decision page first, then this file.
