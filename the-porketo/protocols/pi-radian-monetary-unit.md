# π-Radian Monetary Unit Protocol

**Status:** in force from 1 January 2027 (decided by Albert, 2026-12-30)
**First version:** Grok with Albert, 2026-12-15. **Revised:** 2026-12-30, Claude, to keep every step exact and to take decimals out of the notation.
**Unit:** 1 unit = 0.25 USD = π/4 radians
**Worked examples:** [pi-radian-monetary-unit-examples.md](pi-radian-monetary-unit-examples.md) · **Circle and tables:** [pi-cheatsheet.md](pi-cheatsheet.md)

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
| **January (62 slots)** | **186** | **46.50** | **(46 + 1/2)π** |
| Eighty dollars | 320 | 80.00 | 80π |

## The notation: plain Unicode, no decimals

**The formula is the number, and the decimal is the silent enemy.** We write (46 + 1/2)π, never 46.5π.

| Amount | Stored text |
|---|---|
| Nothing | `0` |
| Less than a dollar | `(1/4)π`, `(3/4)π` |
| One dollar | `π` |
| Whole dollars | `80π` |
| Dollars and a part | `(46 + 1/2)π` |

- **The number in front of π is always the amount in USD.** That makes the text readable without a calculator.
- Fractions are in lowest terms. In running text, 3π/4 and (3/4)π are the same number; the stored form is `(3/4)π`.
- In formulas we use `×` and `−`. A minus in front, `−(46 + 1/2)π`, is for reports, such as a loss. Decided amounts are never negative.
- **Decimals appear in two places only:** what an app asks you to type (0.75), and what a receipt prints. They stay at that edge. The "Dollars" columns on this page are what you type.

## Four rules

1. **Store whole numbers.** An amount is a fraction: numerator and denominator. Never a float.
2. **π stays a symbol.** Write `(3/4)π`, not 2.356194. The exactness lives in the fraction; replacing π by its decimals is what loses precision.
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
| Harvest | half of the gain, rounded down to an easy angle such as π/6, π/4 or π/3 ([words, maths and code](harvest-ladder.md#the-harvest-formula)) |
| Exponential form | z = e^(iVπ) = e^(inπ/4) |

## In front of the app, with a regular calculator

1. Decide the dollars: 0.75.
2. Multiply by 4: **3 units**.
3. Type the dollars in the app, and record the 3 units with the trade.

No π key is needed. To go back, divide the units by 4.

Minimum orders come from the apps, not from this protocol. Robinhood covers the network fee only from 0.50 USD, so use at least 2 units there. Lemon may need about 1 USD, which is 4 units, or exactly π (not confirmed). Slots can [borrow units from each other](catch-up-process.md#borrowing-between-slots) to reach a minimum.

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
Angle as text:      ="("&A5&"/"&B5&")π"
Angle as a number:  =A5/B5*PI()
Phase:              =IMEXP(COMPLEX(0, A5/B5*PI()))
```

The last line gives the phase only (see below). In other regional settings, Excel may want `;` instead of `,`.

## The tool: Clojure, at a REPL or in the terminal

[`SCRIPTS/pi_notation.clj`](../SCRIPTS/pi_notation.clj) reads and writes the notation. It is the **main** tool: [FUNDAMENTO P1](https://github.com/qimono-repos/fundamento/blob/trunk/wiki/policies/P1-language.md) asks for Lisp where Lisp can do the job, and Clojure has exact fractions built in. It needs Babashka or Clojure, and no other library.

```bash
cd the-porketo/SCRIPTS
bb pi_notation.clj                    # demo: a Markdown report with formulas
bb pi_notation.clj "(46 + 1/2)π"      # one expression
bb pi_notation.clj harvest 89 80      # worth 89, paid 80
bb test                               # tests
```

With Clojure in place of Babashka: `clojure -M -m pi-notation harvest 89 80` and `clojure -M:test`.

At a REPL (`bb repl` in the same folder):

```clojure
(require '[pi-notation :as p])
(+ 1/4 1/2)                ; 3/4
(p/harvest 89 80)          ; 9/2
(p/angle 9/2)              ; "(4 + 1/2)π"
(p/usd "(46 + 1/2)π")      ; 93/2
(p/latex 9/2)              ; the LaTeX text
(p/parse "(π + 1)²")       ; {2 1, 1 2, 0 1}
```

- **One source.** The Unicode text and two whole numbers are stored. The LaTeX is made from them when a report is drawn, and never stored.
- **Safe to read.** Regular expressions cut the text into pieces, and a small parser puts them together. It knows whole numbers, π, `+ − × /`, brackets and whole powers. Anything else is refused. It never uses `eval`.
- **Strict.** `46.5π` is refused. So is `1/2π`, which could mean (1/2)π or 1/(2π).

**In Jupyter:** [`pi_notation.py`](../SCRIPTS/pi_notation.py) is a Python twin with the same results, for notebooks: `from IPython.display import Markdown; import pi_notation; Markdown(pi_notation.report())`. Change the Clojure version first. A [GitHub Action](../../.github/workflows/pi-notation.yml) tests both on every push that touches them and compares their answers.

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
