# π-Radian Monetary Unit Protocol

**Status:** in force from 1 January 2027 (decided by Albert, 2026-12-30)
**First version:** Grok with Albert, 2026-12-15. **Revised:** 2026-12-30, Claude, to keep every step exact.
**Unit:** 1 unit = 0.25 USD = π/4 radians
**Worked examples:** [pi-radian-monetary-unit-examples.md](pi-radian-monetary-unit-examples.md)

> **Before 2027, "unit" in this repository means 0.75 USD.** Older pages keep their text. From 1 January 2027 it means 0.25 USD. In the trade book, the field `units` is something else again: the quantity of the asset.

## Purpose

Store the money we decide on (investments, harvests, percentage fees) as an exact expression, and work out the dollar figure only when someone reads it. A 0.5% fee on one unit is 0.00125 USD. A screen shows that as 0.00; as an expression it is exactly π/800.

The form also matches the complex exponential used in quantum computing, `e^(iθ)`.

## The mapping

1 USD = π radians. Therefore:

| | Units (n) | Dollars (V) | Angle (θ) |
|---|---|---|---|
| One unit | 1 | 0.25 | π/4 |
| Two units | 2 | 0.50 | π/2 |
| **One slot** | **3** | **0.75** | **3π/4** |
| One dollar | 4 | 1.00 | π |
| **One day (2 slots)** | **6** | **1.50** | **3π/2** |
| Full circle | 8 | 2.00 | 2π |
| **January (62 slots)** | **186** | **46.50** | **93π/2** |
| Eighty dollars | 320 | 80.00 | 80π |

## Four rules

1. **Store whole numbers.** An amount is a fraction: numerator and denominator. Never a float.
2. **π stays a symbol.** Write `3*pi/4`, not 2.356194. The exactness lives in the fraction; replacing π by its decimals is what loses precision.
3. **Never reduce the angle in storage.** 80 USD is 80π, which is 40 full turns. Reducing it to one turn is data loss. Do it only when the phase itself is needed, and never write the result over the stored amount.
4. **Receipts stay as printed.** The app has already rounded them. The exact expression goes beside the receipt, and the gap between the two is the rounding.

## Formulas

| Operation | Formula |
|---|---|
| Units from dollars | n = 4V |
| Dollars from units | V = n/4 |
| Angle from units | θ = nπ/4 |
| Angle from dollars | θ = Vπ |
| Dollars from angle | V = θ/π (cancel the symbol) |
| Fee at rate f | n × f, with f as a fraction: 0.5% = 1/200 |
| Left after the fee | n × (1 − f) |
| Exponential form | z = e^(iVπ) = e^(inπ/4) |

## In front of the app, with a regular calculator

1. Decide the dollars: 0.75.
2. Multiply by 4: **3 units**.
3. Type the dollars in the app, and record the 3 units with the trade.

No π key is needed. To go back, divide the units by 4.

Minimum orders come from the apps, not from this protocol. Robinhood covers the network fee only from 0.50 USD, so use at least 2 units there. Lemon may need about 1 USD, which is 4 units, or exactly π (not confirmed).

## Scientific calculator

1. Enter the units, multiply by π, divide by 4. For 3 units: `3 × π ÷ 4 = 2.356…`
2. To go back: divide the angle by π, then multiply by 4 for units.

The screen shows a rounded view. Write down `3π/4`, not the decimals.

## Excel

Excel calculates in floating point, about 15 digits. `=0.75*0.995` is therefore not exact. To stay exact, keep the numerator and the denominator in two cells, both whole numbers below 10^15, and calculate on those.

| | A: numerator | B: denominator | C: what it is |
|---|---|---|---|
| 2 | `3` | `4` | the amount, 3/4 USD |
| 3 | `1` | `200` | the fee rate, 0.5% |
| 4 | `=A2*A3` | `=B2*B3` | the fee, 3/800 USD |
| 5 | `=A2*(B3-A3)` | `=B2*B3` | what is left, 597/800 USD |

To read a value, which is the only place rounding happens:

```excel
Dollars:            =A5/B5
Units:              =4*A5/B5
Angle as text:      =A5&"*PI()/"&B5
Angle as a number:  =A5/B5*PI()
Phase:              =IMEXP(COMPLEX(0, A5/B5*PI()))
```

The last line gives the phase only (see below). In other regional settings, Excel may want `;` instead of `,`.

## Python

Standard library only. Floats are refused, because `0.1` as a float is already not one tenth.

```python
from decimal import Decimal
from fractions import Fraction

UNIT = Fraction(1, 4)  # USD, from 1 January 2027

def exact(x) -> Fraction:
    """A whole number, Fraction, Decimal, or text such as "0.75" or "3/4"."""
    if isinstance(x, bool) or not isinstance(x, (int, str, Decimal, Fraction)):
        raise TypeError(f"not exact: {x!r}. Pass text, such as '0.75'")
    return Fraction(x)

def units(usd) -> Fraction:
    return exact(usd) / UNIT

def theta(usd) -> str:
    """The angle as text. pi stays a symbol and the turns are kept."""
    v = exact(usd)
    top = {1: "pi", -1: "-pi"}.get(v.numerator, f"{v.numerator}*pi")
    if v == 0:
        return "0"
    return top if v.denominator == 1 else f"{top}/{v.denominator}"

def fee(usd, rate) -> Fraction:
    return exact(usd) * exact(rate)

slot = exact("0.75")
print(units(slot))                      # 3
print(theta(slot))                      # 3*pi/4
print(fee(slot, "0.005"))               # 3/800
print(theta(fee("0.25", "0.005")))      # pi/800
print(theta(80))                        # 80*pi
print(slot - fee(slot, "0.005"))        # 597/800
```

## The exponential form

z = e^(iθ) = e^(iVπ)

- **Unevaluated, the exponent carries the amount.** `e^(i·80π)` still says 80 USD, because the 80 is written in it.
- **Evaluated or reduced, only the phase is left.** e^(i·80π) works out to 1, and so do 0 and 2 USD: the phase repeats every 2π, which is every 2 USD. The amount cannot be recovered from it.
- **Adding money is multiplying exponentials.** e^(iπ/4) · e^(iπ/2) = e^(i3π/4): one unit plus two units is a slot.

So store the exponent, and evaluate only when the phase is what you want, for example in a quantum circuit.

## In the trade book

From 1 January 2027 a trade can carry an optional `exact` sub-document with the decided amount, its angle and the fee formula. Fields and rules: [no-sql/the_porketo_db](../no-sql/the_porketo_db/README.md#exact-amounts-from-1-january-2027). Older entries are not rewritten.

---

*Knowledge belongs to the project. This protocol is agent-neutral.*
