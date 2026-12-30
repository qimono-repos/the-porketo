# π-Radian Monetary Unit: worked examples

Companion to [pi-radian-monetary-unit.md](pi-radian-monetary-unit.md). 1 unit = 0.25 USD = π/4. Revised 2026-12-30.

The fee rates and prices here are for the arithmetic only. Take the real ones from the app.

## 1. One slot, three ways

Each slot is 3 units: 3 × π/4 = 3π/4 = 0.75 USD.

| Split | Units | Dollars | Angles |
|---|---|---|---|
| One A | 3 | 0.75 | 3π/4 |
| B + C | 2 + 1 | 0.50 + 0.25 | π/2 + π/4 |
| C + C + C | 1 + 1 + 1 | 0.25 + 0.25 + 0.25 | π/4 + π/4 + π/4 |

## 2. A 0.75 USD purchase with a 0.1% fee

- Regular calculator: 0.75 × 4 = **3 units**. Angle 3π/4.
- Fee: 3/4 × 1/1000 = 3/4000 USD. Angle 3π/4000.
- Left: 3/4 × 999/1000 = 2997/4000 USD, which reads as 0.74925.

## 3. The fee a screen cannot show

- One unit, with a 0.5% fee: 1/4 × 1/200 = 1/800 USD. Angle **π/800**.
- On a screen with two decimals: 0.00.
- On the receipt you book what is printed. The formula goes beside it, so the hidden 0.00125 is not lost.

## 4. A month

- January: 62 slots × 3 = **186 units** = (46 + 1/2)π. Type 46.50 in an app; never store 46.5π.
- 80 USD: 80 × 4 = **320 units** = 80π, or 40 full turns. Stored as 80π, never as 0.

## 5. A tiny amount

- 10⁻⁸ AXS at 0.50 USD costs 1/200000000 USD.
- Units: 1/50000000. Angle: π/200000000.
- After a 0.25% fee: × 399/400 = 399/80000000000 USD. Still exact.

## 6. A harvest

The harvest is half of the **excess above the anchor**, not half of the position.

- Anchor 15.00, worth 18.00. Excess 3.00, half of it 1.50.
- That is the harvest formula: h = (18 − 15)/2 = 1 + 1/2.
- Ladder step: 1.50 = **6 units** = (1 + 1/2)π.
- Fee of 0.5%: 3/2 × 1/200 = 3/400 USD, which reads as 0.0075.
- Received: 3/2 − 3/400 = 597/400 USD, which reads as 1.4925.

The two smallest ladder steps are not whole units, and that is fine: 0.30 is 6/5 of a unit (3π/10) and 0.45 is 9/5 (9π/20).

## 7. Reading a stored amount

| Stored | Dollars | Units |
|---|---|---|
| `(1/4)π` | 1/4 | 1 |
| `(3/10)π` | 3/10 | 1 + 1/5 |
| `(3/4)π` | 3/4 | 3 |
| `(46 + 1/2)π` | 46 + 1/2 | 186 |
| `80π` | 80 | 320 |

Cover the π and you have the dollars. Multiply by 4 for the units.

## Quick reference

| | Regular calculator | Scientific calculator |
|---|---|---|
| Dollars to units | dollars × 4 | same |
| Units to dollars | units ÷ 4 | same |
| Units to angle | not needed | units × π ÷ 4 |
| Angle to dollars | not needed | angle ÷ π |
