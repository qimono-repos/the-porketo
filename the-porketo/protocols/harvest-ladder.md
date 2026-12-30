# Harvest protocol

**In force from 1 January 2027** (decided by Albert, 2026-12-30). It replaces the fixed steps of October 2026, kept at the end as history. The file keeps its old name so that links still work.

## The harvest formula

**In words:** when a lot is worth more than you paid for it, take half of the gain, in whole units of 0.25 USD (π/4). Round down, so you never take more than half. When the lot is not worth more, take nothing.

**In maths:**

$$
n = \begin{cases} \lfloor 2\,(c - i) \rfloor & \text{if } c > i \\ 0 & \text{otherwise} \end{cases}
\qquad h = \frac{n}{4} \text{ USD} = n \cdot \frac{\pi}{4}
$$

- c = what the lot is worth now = quantity × current price
- i = the initial investment, its anchor: what was really paid for it
- n = the harvest in units, h = the harvest in USD
- ⌊ ⌋ = keep the whole part, drop the rest

**Where the 2 comes from:** half of the gain is (c − i)/2 dollars, and a dollar is 4 units, so (c − i)/2 × 4 = 2 × (c − i). The brackets matter, and c is the value of the whole lot, not the price of one share or coin.

**In code:**

```python
gain = quantity * current_price - initial_invest
units = int(2 * gain) if gain > 0 else 0
harvest = units / 4   # USD
```

For exact fractions, use `harvest(c, i)` in [`SCRIPTS/pi_notation.py`](../SCRIPTS/pi_notation.py), or run `uv run pi_notation.py harvest 89 80`.

**In Excel**, with c in A1 and i in B1, in units: `=IF(A1>B1,INT(ROUND(2*(A1-B1),6)),0)`. The ROUND protects against floating point, where 100.6 − 100.1 is slightly less than 0.5.

**On a calculator:** worth now − paid, × 2. Drop what comes after the point: those are the units. ÷ 4 gives the dollars.

## Examples

| Worth now (c) | Paid (i) | Gain | Units | Harvest | Stored |
|---|---|---|---|---|---|
| 89 | 80 | 9 | 18 | 4.50 | `(4 + 1/2)π` |
| 86 | 80 | 6 | 12 | 3.00 | `3π` |
| 81.70 | 80 | 1.70 | 3 (from 3.4) | 0.75 | `(3/4)π` |
| 81 | 80 | 1 | 2 | 0.50 | `(1/2)π` |
| 80.50 | 80 | 0.50 | 1 | 0.25 | `(1/4)π` |
| 80.40 | 80 | 0.40 | 0 | wait | |
| 78 | 80 | none | 0 | wait | |

## Rules

1. The first harvest is possible when the gain reaches **0.50 USD** (1 unit). This replaces the 0.60 minimum of October.
2. **The app may need more.** Robinhood covers the network fee only from 0.50 USD, so 2 units there, which is a gain of 1 USD. Lemon may need about 1 USD, so 4 units and a gain of 2 USD (not confirmed). Below that, wait and let the gain grow. Harvests never borrow units: that would take more than half of the gain.
3. Check every lot against its own anchor. When several lots of one asset have a gain, add those gains together and use the formula once.
4. One rule for all five assets, Anthropic included.
5. Harvests settle in USDT. Fees must not turn a harvest into a net loss.

## History: the fixed steps of October to December 2026

Not in force since 1 January 2027. Albert liked the experience and may bring this structure back later. In this part a unit is 0.75.

Adopted: 2026-10-21 (ART). It replaced odd-amount harvests.

### Ladder (USDT)

0.30 · 0.45 · 0.75 · 1.50 · 2.25 · 3.75 · 6.00

How the steps were chosen, in the unit of 2026 (1 unit = 0.75):

- 0.75 = 1 unit (same unit as checkpoints).
- Below the unit, steps follow Fibonacci multiples of 0.15 (2, 3, 5), rounded for real-world amounts.
- Above the unit, steps are 2, 3, 5, 8 units.
- Minimum harvest: 0.30. 0.15 was considered and removed.

### Rule

1. Compute the raw harvest as before: 50% of the lot's excess above its material anchor.
2. Snap to the closest ladder step.
3. Cap: the step may never exceed the full excess (anchor stays protected). If the closest step breaks the cap, take the next step down.
4. If no step fits (excess below 0.30), do not harvest; wait.
5. Harvests still settle in USDT; venue fees must not turn the harvest into a net loss.

### Amendment 2026-10-24: never round up past 50%

Operator rule (Albert, 2026-10-24): **snap to the closest ladder step, unless that step is more than 50% of the excess. Then take the next step down.** If no step is at or below 50% of the excess, do not harvest; wait.

So rule 3's cap becomes **50% of the excess** instead of the full excess. The original rule 3 is kept above for history.

- Consequence: a harvest needs at least **0.60 excess** (so that 50% ≥ 0.30, the lowest step).
- Book: since 2026-10-24 the threshold columns use this floor: page Sprint column P and page Crypto Sprint column J, renamed "Min excess to harvest", = 0.60 on every lot. See `JOURNAL/2026-10-24-harvest-threshold-0-60.md`.
- Why: rounding up to the closest step could sell more than half the gain (for example 50% = 0.21 → step 0.30 = 73% of the excess). The 50% rule (2026-10-06) is the anchor-protecting principle; the ladder must not undo it.

| Case (2026-10-24) | Excess | 50% | Closest step | Result |
|---|---|---|---|---|
| IBMB @ 220.29 (STT-0064) | 1.02 | 0.51 | 0.45 | harvest 0.45 ✅ |
| IBMB @ 239.03 | 0.41 | 0.21 | 0.30 > 0.21 | **no harvest, wait** |

The 2026-10-21 examples below all still comply (each step ≤ its 50%).

### Worked example (2026-10-21, 09:33 Halifax prices)

| Lot | 50% of excess | Ladder step |
|---|---|---|
| AXS | 0.83 | 0.75 |
| IBMB lot 1 | 0.55 | 0.45 |
| SPCXB (2 lots) | 0.47 | 0.45 |
| BTC @ 77,360 | 0.32 | 0.30 |
| TSLAB | 0.31 | 0.30 |
