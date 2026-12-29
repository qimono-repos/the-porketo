# Handoff, end of December 2026: THE-PORKETO trading

**For:** any language model (ChatGPT, Mistral, Gemini, Grok, Claude) or person continuing this work with Albert.
**Written by:** Claude, 2026-12-29, 20:35 Córdoba time (GMT-3, same clock as Paramaribo).
**State:** the January 2027 plan is approved. **No January trade has been made yet.** If this file and a later receipt disagree, the receipt wins.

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
| Mistral | Second opinion. New to the team. | This whole file, then the buy and harvest criteria and the harvest ladder (section 8) |

**If you remember this project from before:** your memory may be older than these decisions. Where the two differ, this file wins. The usual differences are the assets (now six), the pace (now 2 slots a day of 0.75) and the trade book (now MongoDB, not the Google Sheet).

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

Six assets and a cash reserve, about 303 USD in total. Approved by Albert on 29 December, 20:26. Values in USD, from screenshots taken that day at 19:34 to 19:36.

| Asset | Ticker | Role | Now | Target | Difference | Where |
|---|---|---|---|---|---|---|
| Anthropic | ANT | Stands for all of AI | 100.41 | 80 | -20 | Lemon |
| IonQ | IONQ | Stands for all of quantum | 14.14 | 80 | +66 | Lemon 60, Binance 20 |
| Solana | SOL | Crypto | 32.19 | 35 | +3 | Lemon |
| Algorand | ALGO | Quantum-ready crypto | 18.92 | 30 | +11 | Binance |
| First Solar | FSLR | Energy | 9.28 | 15 | +6 | Lemon |
| Ronin | RON | Gaming infrastructure | 0 | 15 | +15 | Binance |
| Reserve | cash | Pays for the daily slots | 0.74 | about 48 | +47 | Lemon 30, Binance 18 |

![Pie chart of the targets in the table above](the-porketo/DECISIONS/strategy/2026-12-29-january-2027-split-pie.png)

Selling everything else pays for this. It turns about 41 USD of paper losses into real ones. Albert accepts that, this once.

## 3. Everything held on 29 December

| Place | Total | Stays | To be sold |
|---|---|---|---|
| Lemon Cash | 220.94 | ANT 100.41, SOL 32.19 (0.54404182 SOL), FSLR 9.28, IONQ 4.40, cash 0.74 | RGTI 9.66, DUK 9.61, QNT 9.07, QBTS 8.80, OKLO 6.69, XNDU 6.54, INFQ 6.38, NXT 5.84, ENPH 5.16, ALB 4.42, QUBT 1.75 |
| Binance | 45.56 | ALGO 18.92 (168.09126876), IONQ 9.74 (0.30497795) | XNDU 6.50 (2.00 shares), PSQL 4.54 (0.868), DOT 3.05 (5.88), OKLO 2.79 (0.13855088) |
| Robinhood wallet | 38.99 | nothing; it is being closed | On Solana: ZEC 9.01, CARDS 8.00, HYPE 7.67, PUMP 4.32. On Ethereum: 10 USDT |

Lemon does not show how many units of each stock are held.

## 4. Next moves, in order

**1. Robinhood, before the end of 31 December.** It covers the network fee on Solana swaps until 01:59 on 1 January, Córdoba time. This comes from an October copy of the terms, so trust the fee shown on screen.
   1. In the wallet, swap ZEC, CARDS, HYPE and PUMP into SOL. The swap fee is about 0.85%.
   2. Do not send ZEC or HYPE as they are. They are Solana versions, and an exchange may not credit them.
   3. In Binance, check that deposits of SOL on the Solana network are open. Copy that address.
   4. Send a small test. When it arrives, send the rest, keeping a little SOL for the network fee.
   5. Look at the 10 USDT last. It is on Ethereum, so if the fee is above about 1 USD, leave it for now.

**2. Binance: sell what does not stay.** Stock orders cost about 0.17 and usually need at least 5.17.
   1. Sell all of XNDU.
   2. For OKLO and PSQL, try a plain full sale first. If the minimum blocks it, buy just enough to pass it, then sell everything.
   3. Sell DOT with Convert.

**3. Binance: first half of the crypto buys,** once the Robinhood money is there. ALGO 5.50 and RON 7.50. Check first that Convert offers RON. RON trades thinly, so if the price quoted is poor, stop and tell Albert.

**4. Lemon, energy.** Sell DUK, OKLO, NXT, ENPH and ALB. Buy about 6 of FSLR and 3 of SOL.

**5. Lemon, Anthropic.** Harvest about 20, down to 80. The money joins the reserve.

**6. Lemon, quantum.** Sell RGTI, QBTS, QNT, XNDU, INFQ and QUBT.

**7. IonQ, first half, on 5 January:** about 33 (23 on Lemon, 10 on Binance). IonQ joins the S&P MidCap 400 before the open on 4 January, and rose about 8% on 29 December on that news. Waiting avoids buying in that rush.

**8. Second halves, about 19 January:** IonQ 33 on Lemon, ALGO 5.50, RON 7.50.

Lemon charged 0.5% per trade on earlier receipts. Its current fee and minimum order are not confirmed.

## 5. The daily routine in January

Two slots a day, 1 to 31 January, 62 in all. Slot number = (day - 1) × 2 + 1 for the morning, + 2 for the night.

- **11:30 Paramaribo:** 09:30 in New York, when US stocks open. For a stock, wait about 15 minutes for the price to settle. US markets are closed on 1 and 18 January and at weekends.
- **23:30 Paramaribo:** 11:30 the next morning in Seoul. Check the KOSPI index. Seoul is closed on Friday and Saturday nights, Paramaribo time.

At each slot:

1. **Harvest first.** Compare each lot with its anchor, which is the amount really paid for it. Take 50% of the excess and move to the nearest step: 0.30, 0.45, 0.75, 1.50, 2.25, 3.75 or 6.00. The step must never be more than 50% of the excess; if it is, take the next step down. If no step fits, wait.
2. **Then invest one unit of 0.75 USD** from the reserve, only in the six assets.
   - Score: dip from the 2-month high 40%, upside 20%, news 25%, volatility 10%, momentum 5%.
   - Team A (strong conviction and low risk of disappearing) takes 3 slots, Team B takes 2, Team C takes 1. ALGO and RON are capped lower, because a protocol can be hacked.
3. **Missed slots carry forward.** They are not forgiven.
4. **Small orders:** single units suit crypto through Binance Convert. IonQ on Binance needs about 5.17, so save 7 units (5.25) first.

**Do not mix the two yardsticks.** To buy, look at the market's 2-month high and the news. To harvest, look at the lot's own anchor.

**Anthropic:** the anchor is 80 once the position has been cut to 80. Until then it is 100. Albert's rule is to take exactly half of what is above it: 86 gives 3.00 and 89 gives 4.50.

**If Anthropic falls below 80,** nothing special happens. Albert decided on 29 December to treat it like the other five: the slots may buy it lower, and harvesting waits until it is back above its anchor. There is no exit rule.

**Self-funding:** no new money comes in from outside. Harvests refill the reserve.

## 6. Recording a trade

- Since November the trade book is **MongoDB Atlas**: database `the_porketo_db`, collection `trades`. Some older pages still call a Google Sheet "the book". That sheet is now the archive.
- EVT-0001 to EVT-0028 are the opening balances of 29 December. **The next event is EVT-0029.** Check the last number in the database before using it.
- The collection `sheet_history` holds 212 older trades. They do not count towards today's positions.
- Book only from a receipt, with its exact figures and no rounding. Never book from a plan. Correct a mistake with a new `CORRECTION` event; never edit an old one.
- **No access to MongoDB?** Write each trade in this form and ask Albert to save it for later booking:

```text
EVT-____ | local date and time | BUY or SELL | harvest yes/no | asset | units | price | amount paid or received | fee and its currency | venue | method | order number | slot
```

## 7. Still open

| Question | Recommendation |
|---|---|
| Anthropic harvests: exact half, or the ladder steps? The ladder gives 2.25 and 3.75 where Albert's examples give 3.00 and 4.50. | Keep Albert's exact half. It is his most recent explicit rule, and in the [January simulation](the-porketo/BACKTESTS/january-2027/README.md) both give the same chance of profit. |
| How much of each harvest stays as cash? | None yet. Discuss it after the first harvests. |
| Anchors for the new purchases | Use the existing rule: each purchase is its own lot, and its anchor is the amount paid. |
| Lemon's current fee and minimum order | Read them on Lemon's preview screen at the first sale. |

**Known risks:** IonQ loses money and fell about 27% in 2026. Algorand had already risen 45% in 30 days. Ronin's trading volume was only about 0.34 million USD a day. Ronin has not itself promised a quantum-safe date.

**Bias to know about:** Claude, which wrote this file, is made by Anthropic, one of the six assets. A second opinion on that position is welcome.

## 8. Where everything is

| What | Where |
|---|---|
| Full January decision, with its history | [2026-12-29-january-2027-portfolio.md](the-porketo/DECISIONS/strategy/2026-12-29-january-2027-portfolio.md) |
| Buy and harvest criteria (read before any trade) | [2026-10-16-buy-and-harvest-decision-criteria.md](the-porketo/DECISIONS/strategy/2026-10-16-buy-and-harvest-decision-criteria.md) |
| Teams A, B and C | [three-units-per-slot-fibonacci-tiers.md](the-porketo/DECISIONS/strategy/three-units-per-slot-fibonacci-tiers.md) (its 3 units per slot is 1 in January) |
| January simulation: how often the month ends in profit | [BACKTESTS/january-2027](the-porketo/BACKTESTS/january-2027/README.md) |
| Harvest ladder | [harvest-ladder.md](the-porketo/protocols/harvest-ladder.md) |
| Catching up on missed slots | [catch-up-process.md](the-porketo/protocols/catch-up-process.md) |
| "Everything is a number" | [2026-10-04-everything-is-a-number…](the-porketo/DECISIONS/architecture/2026-10-04-everything-is-a-number-and-formulas-over-truncated-literals.md) |
| Gaming assets followed but not held (Take-Two, Gala) | [gaming-bench.md](the-porketo/WATCHLISTS/gaming-bench.md) |
| January calendar file | [porketo-january-2027.ics](the-porketo/calendar/porketo-january-2027.ics) |
| Trade book: fields and rules | [no-sql/the_porketo_db](the-porketo/no-sql/the_porketo_db/README.md) |
| Opening balances | [opening-2026-12-29](the-porketo/no-sql/the_porketo_db/opening-2026-12-29/README.md) |

The working branch is `trunk`. When something is decided or traded, update the January decision page first, then this file.
