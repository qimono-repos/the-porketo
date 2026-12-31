# Test: harvest 150% of the gain, and move the anchor

**31 December 2026.** The asset holder asked: what if we take 150% of the gain instead of half, and update the anchor after every harvest? Built by Claude.

**Outcome:** the asset holder approved the proposal on 31 December ([decision](../../DECISIONS/strategy/2026-12-31-harvest-150-moving-anchor.md), [rule](../../protocols/harvest-ladder.md)). This page keeps the words of the test: "rule now" is the old rule, half of the gain with a fixed anchor.

## Short answer

1. **The position shrinks slowly and does not reach zero.** The asset holder expected this, and it holds.
2. **It does not earn more. It turns more of the position into cash, sooner.** About 1.4 to 1.7 times the cash, with nearly the same total.
3. **It loses in a long rally and wins when the price comes back.**
4. **How the anchor moves matters more than the percentage.** Two plausible ways of moving it sell the whole position within weeks.

## 1. The Anthropic exercise

100 USD invested on the day of the IPO, 19 November 2026, at a price of 100. One move a day at the close, until 30 December (close 153.37). With a 0.5% fee, a 1 USD minimum and amounts rounded down to easy angles.

![Never sold: 153. Rule now: 100 still in Anthropic and 45 in cash, 145 in total. New idea: 77 in Anthropic and 63 in cash, 140 in total](anthropic-exercise.png)

| | Shares left | Worth | Cash | Total | Harvests |
|---|---|---|---|---|---|
| Never sold | 1.000 | 153.37 | 0 | 153.37 | 0 |
| Rule now: half, fixed anchor | 0.655 | 100.40 | 44.94 | 145.34 | 13 |
| 150%, fixed anchor | 0.612 | 93.85 | 49.75 | 143.60 | 7 |
| **Proposal: 150%, anchor = what is left** | **0.505** | **77.46** | **62.85** | **140.31** | **10** |
| Mistake: anchor minus the harvest | 0.000 | 0.02 | 116.41 | 116.43 | 6 |
| Mistake: anchor at average cost | 0.009 | 1.38 | 116.33 | 117.71 | 15 |

- **Check against real life:** the "rule now" row leaves a cost of 65.46. Lemon showed 65.58 on 29 December, after about ten real harvests.
- **Today's real position** is about 0.52 share, after the cut of 30 December. That is already close to where the proposal would have ended.
- The proposal would end ahead of the rule now only if the price fell below about 120.
- At the opening price instead of the close, the proposal gives 140.02. The time of day hardly matters.

### What if it had been a rollercoaster?

Anthropic kept rising, and we know that only now. On the day of the IPO nobody could know. Take the same path, with the same harvests, but let the last close be 80 instead of 153.37:

| Last close | Never sold | Half of the gain | 150% of the gain |
|---|---|---|---|
| 153.37 (what happened) | 153.37 | 145.34 | 140.31 |
| 80 (invented) | 80.00 | 97.31 | 103.25 |

- With 150%, Anthropic could fall to about 74 before the 100 invested was at risk. With half, to about 84. Without harvests, to 100.
- So the 13 USD given up against never selling is the price of that protection.
- It protects only gains that were there to harvest. A price that falls from the first day gives no harvest under any rule.

## 2. A year of prices

100 USD invested on every possible day of 2026, in IonQ, First Solar, Jinko, Solana and Algorand. Same fee and minimum.

| Held for about | Starts | Total: rule now | Total: proposal | Cash: rule now | Cash: proposal | Proposal ahead, when the two differ |
|---|---|---|---|---|---|---|
| one month | 908 | 96.23 | 96.31 | 9.54 | 16.45 | 494 of 690 (72%) |
| three months | 742 | 92.16 | 92.62 | 18.26 | 27.04 | 496 of 629 (79%) |

It is ahead often, by a little, and behind seldom, by more. Over one month the best case was 7 USD ahead and the worst 14 behind (IonQ, in a strong rally).

## 3. January 2027, simulated

20,000 invented Januaries from the real opening positions of 30 December: 62 slots of 0.75 USD, each app with its own cash, fee and minimum. Harvested money is kept in a pot and not invested again.

| If prices, on average | Rule | Ends in profit | Middle result | Harvest pot, middle | Pot reaches a sixth of the portfolio (48) |
|---|---|---|---|---|---|
| stay flat | now | 47% | -3.18 | 31.5 | 28% |
| stay flat | proposal | 48% | -1.96 | 54.3 | 57% |
| rise 10% | now | 68% | +20.45 | 43.9 | 45% |
| rise 10% | proposal | 69% | +20.03 | 72.1 | 74% |
| fall 10% | now | 26% | -27.70 | 21.4 | 15% |
| fall 10% | proposal | 27% | -25.40 | 39.1 | 39% |

- The market decides the month. The rule moves the chance of profit by about one point.
- The pot sits mostly in Lemon: 35 of the 54 in the flat case.
- The proposal needs slightly fewer harvest orders, 23 against 27 in the month.

All numbers: [results.json](results.json).

## The arithmetic behind it

- Of every 3 USD harvested, 2 are gain and 1 is money that was already in the position.
- When the price climbs 10% between two harvests, the position ends 5% smaller in dollars.
- In many small steps, the dollars left follow 1 / √(price): four times the price leaves half of the dollars.
- All harvests of one position together can never exceed 3 times the money invested in it.
- Only a price that triples between two harvests would sell everything. The proposal has a safety line for that.

## What this cannot say

- The future. Every number here is a replay or an invented month.
- 2026 was a falling year for four of the five assets in section 2. That helps any rule that sells early.
- The starting days overlap, so 908 starts are far fewer than 908 independent tests.
- Anthropic has only 28 closing prices.
- Solana and Algorand use one price about every three days in section 2.
- In January the investments are picked at random among the six. The outsiders are left out.

## Run it

```bash
uv run harvest_rules.py rule 89 80        # harvest 13.50, new anchor 75.50
uv run harvest_rules.py january           # about a minute, writes results.json
uv run harvest_rules.py replay prices.csv --bought-at 100
uv run harvest_rules.py windows prices.csv --moves 21
uv run test_harvest_rules.py
```

Python, because it extends the NumPy simulation of [january-2027](../january-2027/README.md). The raw prices are kept out of this public repository. Read on 31 December: [Quiver Quantitative](https://www.quiverquant.com/stock/ANT/historical-prices/) for the daily closes, [Yahoo Finance](https://finance.yahoo.com/markets/stocks/articles/anthropic-stocks-rise-close-below-190552499.html) for Anthropic on 25 November, [Investing.com](https://www.investing.com/equities/anthropic-historical-data) for Anthropic on 30 December, and CoinGecko for Solana and Algorand.

Claude is made by Anthropic, one of the six assets.
