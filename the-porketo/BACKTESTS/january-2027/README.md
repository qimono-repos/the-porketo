# January 2027 simulation

A Monte Carlo simulation of the whole January system: six assets, 62 slots of 0.75 USD, the second halves on 5 and 19 January, and the harvest ladder. It answers one question: how often does January end in profit?

**Status:** first version, 2026-12-29. Asked for by Albert, built by Claude. It is a simulation with stated assumptions and predicts nothing.

**Units:** here a unit is 0.75 USD, one whole slot. From 1 January 2027 a unit is [0.25 USD](../../protocols/pi-radian-monetary-unit.md), so one unit here is three of the new ones. Each slot still spends 0.75. The simulation gives each slot to one asset; it has not been run again with slots split 2 + 1 or 1 + 1 + 1.

**Harvests:** this simulation uses the ladder of October. Since 30 December the rule is [half of the gain, rounded down to an easy angle](../../protocols/harvest-ladder.md), and it has not been run again with that.

## Demo (a few seconds)

```bash
uv run simulate.py --demo            # one invented January, slot by slot
uv run simulate.py --demo --seed 7   # another one
```

Everything: `uv run simulate.py` (about a minute, writes `results.json`). Tests: `uv run test_simulate.py`.

Python because NumPy numerics ([FUNDAMENTO P1](https://github.com/qimono-repos/fundamento/blob/trunk/wiki/policies/P1-language.md), rule 3). Run with uv ([P19](https://github.com/qimono-repos/fundamento/blob/trunk/wiki/policies/P19-python-with-uv.md)).

## Results

20,000 simulated Januaries per row, starting from 303.34 USD. "Holding" means the same assets and second halves, with no slots and no harvests.

![Range of January results for prices up, flat and down, with the system and with holding](january-2027-outcomes.png)

| If prices, on average | Ends in profit | Middle result | 9 in 10 months fall between | Holding: ends in profit |
|---|---|---|---|---|
| rise 10% | 66% | +18.94 | -50 and +100 | 65% |
| stay flat | 47% | -3.52 | -68 and +75 | 45% |
| fall 10% | 26% | -26.90 | -86 and +48 | 25% |

What this says:

1. **The market decides the month.** Slots and harvests move the chance of profit by about one point. With flat prices, the system beat holding in half of the months.
2. **Harvests trade some of the best months for a slightly better middle.** They turn about 30 USD of gains into cash in a typical flat month. They do not raise the average result.
3. **Anthropic and IonQ carry about 75% of the swings** (39% and 36%), with 53% of the money. When both end up, 95% of months end in profit. When both end down, 7% do.
4. **Anthropic, exact half or ladder: no real difference.** 46.6% either way. Exact half collects about 1 USD more in the month (8.2 against 7.3).
5. **Saving 7 units for IonQ on Binance is worth it.** Buying one unit at a time with a 0.17 fee costs about 0.90 USD more over the month.
6. **The IonQ position on Binance is almost never harvested** (6% of months). A sale there needs about 5.17, so the ladder only reaches it at the 6.00 step, with 12 USD of gain on that position.
7. **Fees stay small:** about 1.06 USD in a typical month.

A flat average still gives slightly fewer than half of the months in profit, because a few big gains balance many small losses.

### Option: five assets, without Ronin

Not the plan at the time of writing. Ronin's 15 USD joins the slot reserve (63 in place of 48); everything else is the same, on the same simulated months.

| If prices, on average | Six assets: profit | Five: profit | Six: 9 in 10 months | Five: 9 in 10 months |
|---|---|---|---|---|
| rise 10% | 66.1% | 65.7% | -50 and +100 | -49 and +98 |
| stay flat | 46.6% | 46.5% | -68 and +75 | -66 and +74 |
| fall 10% | 25.8% | 26.2% | -86 and +48 | -84 and +48 |

The difference is about as small as the sampling error. Swings shrink by about 2%, and there are about 5 fewer harvests in the month (33 against 38). The 62 slots can spend at most 46.50, so most of the added 15 stays in cash unless the pace changes.

All 19 variants are in [results.json](results.json). The sampling error on each percentage is about 0.35 points.

## What comes from the rules

- Opening: ANT 80 (anchor 80), IONQ 14.14, FSLR 15.28, SOL 35, ALGO 24.42, RON 7.50, slot cash 48 (30 Lemon, 18 Binance), and 79 kept for the second halves. This assumes that the December clean-up is finished as planned. No trade had been reported when this was written.
- Every slot: harvest first, then one unit. Missed or blocked units carry forward.
- Ladder: closest step to 50% of the excess, never above 50%, minimum 0.30. Each purchase is its own lot, anchored at the amount paid. Anthropic: exact half above 80, no exit rule.
- Stocks trade only at 11:30 on the 19 days the US market is open. Crypto trades at every slot.
- IonQ slot units are saved on Binance until there are 7 (5.25).

## What is assumed

| Assumption | Why | Effect if wrong |
|---|---|---|
| Swings per day: ANT 6.3%, IONQ 7.4%, FSLR 3.4% (trading days); SOL 3.7%, ALGO 6.1%, RON 4.3% (calendar days) | Measured on autumn 2026 prices | Swings 30% smaller give -50 to +52 in place of -68 to +75 |
| ANT's swings come from 25 daily moves | It has traded only since 19 November 2026 | Weakest input here |
| Assets move together as measured, pulled halfway to their average correlation of 0.39 | Short samples exaggerate differences | Wider or narrower ranges |
| Large daily moves happen (Student t, 5 degrees of freedom) | Prices jump more than a bell curve allows | Ranges |
| Average price change is an input: +10%, 0 or -10% | Nobody knows it | This is the largest effect |
| Teams: ANT and FSLR A, IONQ and SOL B, ALGO and RON C | Albert has not assigned teams to these six; only the cap on ALGO and RON is a rule | Other choices moved the result by 0.2 points or less |
| News and upside scores (45% of the buy score) are random | They cannot be simulated | Same |
| Lemon fee 0.5%, no Lemon minimum order | Old receipts; the current values are unverified | Small harvests on Lemon could be blocked |
| Convert costs 0.25% on ALGO and 1% on RON inside the price | Claude's guess; Convert shows no fee | Small |
| A gain left after a harvest can be harvested again at the next slot | The rules say "harvest at every slot" | Harvesting it once gives 46.2% |

## Data

Read on 2026-12-29: daily closes for ANT (to 28 Dec), IONQ (to 18 Dec) and FSLR (to 27 Nov) from stockanalysis.com; SOL, ALGO and RON over 90 days from CoinGecko. The raw prices are kept out of this public repository. `calibration.json` holds what the simulation uses, and `calibrate.py` makes it from a price file.

## Next

- After January: put the real receipts beside these ranges.
- This is the classical baseline. A quantum version of the portfolio choice has to be measured against it ([quantum-benchmarked](https://github.com/qimono-repos/fundamento/blob/trunk/wiki/concepts/quantum-benchmarked.md)).

Claude is made by Anthropic, one of the six assets.
