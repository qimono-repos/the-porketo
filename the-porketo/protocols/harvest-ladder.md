# Harvest protocol

**In force from 1 January 2027.** Decided by the asset holder on 31 December 2026. It replaces "half of the gain with a fixed anchor" (30 December) and the fixed steps of October, both kept at the end as history. The file keeps its old name so that links still work.

## The harvest formula

**In words:** when a position is worth more than its anchor, take **150% of the gain**, rounded down to an easy angle. **What is left is the new anchor.** Never take more than half of the position at once. When it is not worth more, take nothing.

**In maths**, with F = {0, 1/6, 1/4, 1/3, 1/2, 2/3, 3/4, 5/6}:

$$
g = \min\left(\frac{3(c - a)}{2}, \frac{c}{2}\right), \qquad
h = \begin{cases} \lfloor g \rfloor + \max\,\{ f \in F : f \le g - \lfloor g \rfloor \} & \text{if } c > a \\ 0 & \text{otherwise} \end{cases}
\qquad a' = c - h, \qquad \theta = h\,\pi
$$

- c = worth now = quantity × current price
- a = the anchor, a′ = the new anchor
- h = the harvest in USD, θ = the angle we store
- in units of the asset, before rounding: 3(c − a) / (2 × price). The price **divides**.

**In code** (Clojure):

```clojure
(defn harvest [worth anchor]
  (if (> worth anchor)
    (let [goal  (min (* 3/2 (- worth anchor)) (/ worth 2))
          whole (quot goal 1)
          rest  (- goal whole)]
      (+ whole (first (filter #(<= % rest) [5/6 3/4 2/3 1/2 1/3 1/4 1/6 0]))))
    0))

(harvest 89 80)          ; 27/2
(- 89 (harvest 89 80))   ; 151/2, the new anchor
```

The full tool is [`SCRIPTS/pi_notation.clj`](../SCRIPTS/pi_notation.clj): `bb pi_notation.clj harvest 89 80`.

## With a calculator

1. (worth now − anchor) × 1.5. If that is more than half of what the position is worth, use half.
2. Keep the whole dollars, then look up the cents:

| Cents | Angle | Fraction of a dollar | Type in the app |
|---|---|---|---|
| 84 or more | 5π/6 | 5/6 | .83 |
| 75 to 83 | 3π/4 | 3/4 | .75 |
| 67 to 74 | 2π/3 | 2/3 | .66 |
| 50 to 66 | π/2 | 1/2 | .50 |
| 34 to 49 | π/3 | 1/3 | .33 |
| 25 to 33 | π/4 | 1/4 | .25 |
| 17 to 24 | π/6 | 1/6 | .16 |
| 16 or less | 0 | 0 | .00 |

3. New anchor = worth now − the amount really sold.

Drop parts of a cent. **Type the amount rounded down to the cent** and store the exact fraction beside the receipt. The [circle](pi-cheatsheet.md) shows the same angles.

**In Excel**, with worth now in A1 and the anchor in B1. C1 is the goal, D1 the harvest, E1 the new anchor:

```excel
C1:  =MAX(ROUND(MIN((A1-B1)*3/2,A1/2),9),0)
D1:  =INT(C1)+LOOKUP(ROUND(12*MOD(C1,1),6),{0,2,3,4,6,8,9,10})/12
E1:  =IF(D1>0,A1-D1,B1)
```

## Examples

| Worth now | Anchor | 150% of the gain | Harvest | Stored | Type | New anchor |
|---|---|---|---|---|---|---|
| 89 | 80 | 13.50 | 13 + 1/2 | `(13 + 1/2)π` | 13.50 | 75.50 |
| 88.90 | 80 | 13.35 | 13 + 1/3 | `(13 + 1/3)π` | 13.33 | 75.57 |
| 86 | 80 | 9.00 | 9 | `9π` | 9.00 | 77.00 |
| 81.70 | 80 | 2.55 | 2 + 1/2 | `(2 + 1/2)π` | 2.50 | 79.20 |
| 80.40 | 80 | 0.60 | 1/2 | `(1/2)π` | 0.50 | 79.90 |
| 80.10 | 80 | 0.15 | none | | | 80 |
| 78 | 80 | none | none | | | 80 |

With no harvest, an expert gives an order to invest instead ([daily protocol](six-voices-daily.md)).

## Rules

1. **The anchor moves only after a real harvest, and only to what is left.** Never subtract the harvest from the old anchor and never use average cost: both sell the whole position within weeks ([test](../BACKTESTS/harvest-150/README.md)).
2. **The anchor is no longer what was paid.** It says when to harvest. What was paid never changes, and says whether the position is in profit. Scoreboard: money taken out + worth now − money put in.
3. **The app may need more.** Robinhood needs 0.50 USD, a gain of about 0.34. Lemon may need about 1 USD, a gain of about 0.67 (not confirmed). Below that the anchor stays, so the gain can grow.
4. Lots of one asset with a gain are harvested together: add the gains and use the formula once. Afterwards they share one anchor per unit, so they become **one lot**. A lot below its anchor stays separate.
5. One rule for all assets, outsiders included once they are held.
6. Harvests settle in USDT. Fees must not turn a harvest into a net loss.
7. **Never sell at a loss** still holds: every harvest is at a higher price than the one before.
8. Investing does not change: 1 unit is π/4, and a slot is 3 units.

Why, and what it costs: [decision and case study](../DECISIONS/strategy/2026-12-31-harvest-150-moving-anchor.md).

## History: half of the gain, fixed anchor (30 December 2026)

Decided on 30 December to start on 1 January, and replaced on 31 December before its first slot. Harvest = (worth now − paid) / 2, rounded down to an easy angle, with an anchor that never moved. Example: 89 against 80 gave 4.50.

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
