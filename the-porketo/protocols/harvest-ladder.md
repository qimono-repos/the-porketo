# Harvest protocol

**In force from 1 January 2027** (decided by Albert, 2026-12-30). It replaces the fixed steps of October 2026, kept at the end as history. The file keeps its old name so that links still work.

## The harvest formula

**In words:** when a lot is worth more than you paid for it, take half of the gain. Keep the whole dollars, and round what is left down to an easy angle: π/6, π/4, π/3, π/2, 2π/3, 3π/4 or 5π/6. You never take more than half. When the lot is not worth more, take nothing.

**In maths**, with F = {0, 1/6, 1/4, 1/3, 1/2, 2/3, 3/4, 5/6}:

$$
g = \frac{c - i}{2}, \qquad
h = \begin{cases} \lfloor g \rfloor + \max\,\{ f \in F : f \le g - \lfloor g \rfloor \} & \text{if } c > i \\ 0 & \text{otherwise} \end{cases}
\qquad \theta = h\,\pi
$$

- c = what the lot is worth now = quantity × current price
- i = the initial investment, its anchor: what was really paid for it
- g = half of the gain, h = the harvest in USD, θ = the angle we store
- ⌊ ⌋ = keep the whole part, drop the rest

The brackets matter: (c − i)/2, not c − i/2. And c is the value of the whole lot, not the price of one share or coin.

**In code** (Clojure):

```clojure
(defn harvest [worth paid]
  (let [half (/ (- worth paid) 2)]
    (if (pos? half)
      (let [whole (quot half 1)
            rest  (- half whole)]
        (+ whole (first (filter #(<= % rest) [5/6 3/4 2/3 1/2 1/3 1/4 1/6 0]))))
      0)))

(harvest 89 80)  ; 9/2
```

The full tool is [`SCRIPTS/pi_notation.clj`](../SCRIPTS/pi_notation.clj): `bb pi_notation.clj harvest 89 80`.

## With a calculator

(worth now − paid) ÷ 2. Keep the whole dollars, then look up the cents:

| Cents of the half | Angle | Fraction of a dollar | Type in the app |
|---|---|---|---|
| 84 or more | 5π/6 | 5/6 | .83 |
| 75 to 83 | 3π/4 | 3/4 | .75 |
| 67 to 74 | 2π/3 | 2/3 | .66 |
| 50 to 66 | π/2 | 1/2 | .50 |
| 34 to 49 | π/3 | 1/3 | .33 |
| 25 to 33 | π/4 | 1/4 | .25 |
| 17 to 24 | π/6 | 1/6 | .16 |
| 16 or less | 0 | 0 | .00 |

Drop half cents. By hand, 83.5 then counts as 83 and gives 3/4, where the exact tool gives 5/6. Both are safe.

Thirds and sixths have no exact decimal, so **type the amount rounded down to the cent** and store the exact fraction beside the receipt. The [circle](pi-cheatsheet.md) shows the same angles.

**In Excel**, with c in A1 and i in B1. Put the half in C1 and the harvest in D1 (it counts in twelfths, because every fraction in the table is a whole number of twelfths):

```excel
C1:  =MAX(ROUND((A1-B1)/2,9),0)
D1:  =INT(C1)+LOOKUP(ROUND(12*MOD(C1,1),6),{0,2,3,4,6,8,9,10})/12
```

## Examples

| Worth now (c) | Paid (i) | Half of the gain | Harvest | Stored | Type |
|---|---|---|---|---|---|
| 89 | 80 | 4.50 | 4 + 1/2 | `(4 + 1/2)π` | 4.50 |
| 88.90 | 80 | 4.45 | 4 + 1/3 | `(4 + 1/3)π` | 4.33 |
| 86 | 80 | 3.00 | 3 | `3π` | 3.00 |
| 81.70 | 80 | 0.85 | 5/6 | `(5/6)π` | 0.83 |
| 81 | 80 | 0.50 | 1/2 | `(1/2)π` | 0.50 |
| 80.40 | 80 | 0.20 | 1/6 | `(1/6)π` | 0.16 |
| 80.30 | 80 | 0.15 | wait | | |
| 78 | 80 | none | wait | | |

## Rules

1. The first harvest is possible when the gain reaches **1/3 of a dollar**: half of it is 1/6, which is π/6.
2. **The app may need more.** Robinhood covers the network fee only from 0.50 USD, so wait there for a gain of 1 USD. Lemon may need about 1 USD, which is a gain of 2 USD (not confirmed). Harvests never borrow: that would take more than half of the gain.
3. Check every lot against its own anchor. When several lots of one asset have a gain, add those gains together and use the formula once.
4. One rule for all five assets, Anthropic included.
5. Harvests settle in USDT. Fees must not turn a harvest into a net loss.
6. **Investing does not change:** 1 unit is π/4, and a slot is 3 units.

## History: the fixed steps of October to December 2026

Not in force since 1 January 2027. Albert liked the experience and may bring this structure back later. In this part a unit is 0.75.

Adopted: 2026-10-21 (UTC-3). It replaced odd-amount harvests.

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
