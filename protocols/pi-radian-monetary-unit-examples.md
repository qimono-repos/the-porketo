# π-Radian Monetary Unit — Worked Examples

Companion to `protocols/pi-radian-monetary-unit.md`.

## Example 1: Fast $0.75 purchase on Binance

- Exchange decision: buy $0.75 of AXS (price ~$0.50).
- Regular calculator: 0.75 × 4 = **3**.
- System stores coefficient **3** → angle 3π/4.
- Wallet applies 0.1% fee: 3 × 0.999 = 2.997.
- Final dollar value: 2.997 / 4 = $0.74925 (exact; no binary float drift).

## Example 2: Monthly capital $80

- 80 × 4 = **320** units.
- Angle: 320 × π/4 = 80π radians.
- Daily average ~10.7 units if spread over 30 days.

## Example 3: Tiny fractional fill

- Cost: $0.0000005.
- Units: 0.0000005 × 4 = 0.000002.
- Store as Fraction(1, 500000) or Decimal("0.000002").
- Subsequent 1% fee: multiply coefficient by 0.99.
- Retrieval remains exact until final rounding for the exchange.

## Example 4: Harvest / tax calculation

- Position stored as coefficient n = 12.5 ($3.125).
- 50% harvest rule: new coefficient = 12.5 × 0.5 = 6.25.
- Tax 0.25%: 6.25 × 0.9975 = 6.234375.
- Dollar proceeds: 6.234375 / 4 = $1.55859375 (exact rational).

## Example 5: Excel conversion sheet snippet

| A (units) | B (dollars = A/4) | C (angle = A*PI()/4) |
|-----------|-------------------|----------------------|
| 1         | =A2/4             | =A2*PI()/4           |
| 3         | =A3/4             | =A3*PI()/4           |
| 300       | =A4/4             | =A4*PI()/4           |

## Scientific Calculator Quick Reference

- Units → angle: [units] × π ÷ 4
- Angle → dollars: [angle] ÷ π
- Dollars → units: [dollars] × 4

## Regular Calculator Quick Reference

- Dollars → units: [dollars] × 4
- Units → dollars: [units] ÷ 4
- Never needs π.

---

All examples keep the coefficient rational until the final display or settlement step.
