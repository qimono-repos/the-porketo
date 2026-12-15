# π-Radian Monetary Unit Protocol

**Status**: Active proposal / implementation guide  
**Date**: 2026-12-15  
**Repository**: qimono-repos/the-porketo  
**Working unit**: $0.25 ≡ π/4 radians

## Purpose

Store and manipulate monetary quantities (especially tiny fractional positions and percentage wallet fees/taxes) as exact mathematical expressions involving π (radians) instead of decimal floating-point numbers.

This avoids precision loss for very small amounts (e.g., fractional AXS or similar tokens near $0.50) and for repeated percentage calculations. The numerical dollar value is computed only at retrieval or display time.

The representation also aligns with complex exponential form used in quantum computing courses (`e^{iθ}`).

## Core Mapping

**Working unit**: 1 quarter-dollar ($0.25) ≡ π/4 radians.

Therefore:

- $0.25 = 1 unit = π/4 radians
- $0.50 = 2 units = π/2 radians
- $0.75 = 3 units = 3π/4 radians
- $1.00 = 4 units = π radians

Any amount \(V\) (in USDC/USD) is stored via its **unit coefficient** \(n\):

\[
n = \frac{V}{0.25} = 4V
\]

The stored angle is:

\[
\theta = n \times \frac{\pi}{4} = V \cdot \pi
\]

(Equivalently, 1 USDC ≡ π radians when thinking in the coefficient of the full dollar.)

On retrieval:

\[
V = \frac{\theta}{\pi} = n \times 0.25
\]

Store the rational coefficient \(n\) (integer or fraction) exactly. Apply π only when a human-readable value is needed.

## Why This Unit

- Fast input on a **regular calculator** (or mentally): divide dollar amount by 0.25 (or multiply by 4) to get a simple integer.
- Clean fractions of π: halves and quarters map to π/2 and π/4.
- Suitable for ~$75–80 monthly working capital (~300–320 units) and for micro-purchases.
- Percentage fees multiply the coefficient exactly; π stays symbolic until the end.
- Compatible with scientific calculator and Excel.

## Input Workflow (Binance / Robinhood + Regular Calculator)

1. Decide the dollar amount on the exchange app (e.g., $0.75 of AXS).
2. On a regular calculator (or in head):
   - \(0.75 \div 0.25 = 3\)
   - or \(0.75 \times 4 = 3\)
3. Enter the integer **3** (or fraction 3/4) into the system.
4. System stores \(\theta = 3 \times \pi/4 = 3\pi/4\).
5. Later fee/tax multiplications act only on the rational 3.

No π key is required on the regular calculator.

## Formulas

| Operation              | Formula                                      |
|------------------------|----------------------------------------------|
| Units from dollars     | \( n = 4V \)                                 |
| Dollars from units     | \( V = n / 4 \)                              |
| Angle from units       | \( \theta = n \cdot \pi / 4 \)                 |
| Angle from dollars     | \( \theta = V \cdot \pi \)                     |
| Dollars from angle     | \( V = \theta / \pi \)                       |
| Apply fee factor \(f\) | \( n' = n \times (1 - f) \) (keep rational) |
| Exponential form       | \( z = e^{i \theta} = e^{i V \pi} \)         |

## Conversion Table (selected values)

| Dollars (V) | Units (n) | Angle θ          | Excel (angle)     |
|-------------|-----------|------------------|-------------------|
| 0.25        | 1         | π/4             | `=1*PI()/4`       |
| 0.50        | 2         | π/2             | `=2*PI()/4`       |
| 0.75        | 3         | 3π/4            | `=3*PI()/4`       |
| 1.00        | 4         | π               | `=4*PI()/4`       |
| 2.00        | 8         | 2π              | `=8*PI()/4`       |
| 0.0000005   | 0.000002  | 0.0000005π      | `=0.0000005*PI()` |
| 75.00       | 300       | 75π             | `=300*PI()/4`     |
| 80.00       | 320       | 80π             | `=320*PI()/4`     |

## Excel Snippets

```excel
' Store coefficient n in cell A1 (e.g. 3 for $0.75)
' Angle:
=A1*PI()/4

' Dollars back:
=A1/4

' Apply 0.1% fee (factor 0.999):
=A1*0.999          ' new coefficient
=A1*0.999*PI()/4   ' new angle

' Exponential (complex):
=IMEXP(COMPLEX(0, A1*PI()/4))
```

## Python Snippets

```python
import math
from decimal import Decimal, getcontext
getcontext().prec = 50  # high precision when needed

def dollars_to_units(v: float | Decimal) -> Decimal:
    return Decimal(v) * 4

def units_to_angle(n: Decimal) -> Decimal:
    return n * Decimal(math.pi) / 4

def apply_fee(n: Decimal, fee_rate: Decimal) -> Decimal:
    return n * (1 - fee_rate)

# Example: $0.75
n = dollars_to_units(Decimal("0.75"))  # 3
theta = units_to_angle(n)               # 3π/4
after_fee = apply_fee(n, Decimal("0.001"))  # 0.1% fee
print(float(after_fee / 4))  # dollar value after fee
```

For exact fractions prefer `fractions.Fraction` or keep numerator/denominator pairs.

## Scientific Calculator Procedures

1. Enter the unit count (e.g. 3).
2. Multiply by π.
3. Divide by 4.
4. Result is the angle in radians.
5. To recover dollars: divide the angle by π (or multiply units by 0.25).

Example for $0.75:
- 3 × π ÷ 4 → 3π/4

## Regular Calculator Procedures

You never need π.

1. Decide dollar amount on the exchange.
2. Multiply by 4 (or divide by 0.25) to obtain units.
3. Enter the resulting simple number (integer or short decimal/fraction) into the system.
4. System handles the π conversion and all subsequent exact arithmetic on the coefficient.

Example for $0.75:
- 0.75 × 4 = 3
- Input 3.

Example for $75 monthly capital:
- 75 × 4 = 300 units.

## Tiny Amount / Fee Example (AXS ~$0.50)

Purchase of 10^{-8} AXS ≈ $5×10^{-9}.

- Units: \(n = 5\times10^{-9} \times 4 = 2\times10^{-8}\)
- Store coefficient \(2\times10^{-8}\) (or as fraction).
- 0.25% tax: multiply coefficient by 0.9975 — still exact.
- Retrieve dollar value only when settling or displaying: \(n / 4\).

## Exponential / Complex Form

\[
z = e^{i\theta} = e^{i \cdot n \cdot \pi / 4}
\]

This matches the phase representation from quantum computing. Magnitude can be kept separate if needed; for pure monetary tracking the phase (or the real coefficient) carries the value.

## Implementation Notes for the Repository

- Store the unit coefficient as a rational (numerator/denominator) or high-precision decimal string in the book / Mongo / logs.
- Apply all multiplications (fees, splits, harvests) to the rational coefficient.
- Convert to dollar or angle only for display, Binance input, or final settlement.
- Existing harvest and checkpoint logic can continue to work in dollars; this protocol is an optional precision layer for micro-positions and tax accounting.

## References

- Pythagorean "all is number" tradition.
- Euler's formula and complex exponentials.
- Project buy/harvest criteria (2026-10-16).
- Checkpoint cadence and USDC settlement rules.

---

*Knowledge belongs to the project. This protocol is agent-neutral.*
