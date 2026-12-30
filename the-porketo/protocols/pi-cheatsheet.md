# π cheat sheet

1 USD = π. The number in front of π is the amount in USD. 1 unit = π/4, and a slot is 3 units.

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="pi-circle-dark.svg">
  <img alt="Unit circle with the 16 easy angles, each with its stored text, the USD to type and the units. The table below has the same values." src="pi-circle-light.svg" width="760">
</picture>

## One turn, in numbers

| Degrees | Angle | Stored text | USD, exact | Type in an app | Units |
|---|---|---|---|---|---|
| 0° | 0 | `0` | 0 | 0.00 | 0 |
| 30° | π/6 | `(1/6)π` | 1/6 | 0.16 | 2/3 |
| 45° | π/4 | `(1/4)π` | 1/4 | 0.25 | 1 |
| 60° | π/3 | `(1/3)π` | 1/3 | 0.33 | 1 + 1/3 |
| 90° | π/2 | `(1/2)π` | 1/2 | 0.50 | 2 |
| 120° | 2π/3 | `(2/3)π` | 2/3 | 0.66 | 2 + 2/3 |
| 135° | 3π/4 | `(3/4)π` | 3/4 | 0.75 | 3 |
| 150° | 5π/6 | `(5/6)π` | 5/6 | 0.83 | 3 + 1/3 |
| 180° | π | `π` | 1 | 1.00 | 4 |
| 210° | 7π/6 | `(1 + 1/6)π` | 1 + 1/6 | 1.16 | 4 + 2/3 |
| 225° | 5π/4 | `(1 + 1/4)π` | 1 + 1/4 | 1.25 | 5 |
| 240° | 4π/3 | `(1 + 1/3)π` | 1 + 1/3 | 1.33 | 5 + 1/3 |
| 270° | 3π/2 | `(1 + 1/2)π` | 1 + 1/2 | 1.50 | 6 |
| 300° | 5π/3 | `(1 + 2/3)π` | 1 + 2/3 | 1.66 | 6 + 2/3 |
| 315° | 7π/4 | `(1 + 3/4)π` | 1 + 3/4 | 1.75 | 7 |
| 330° | 11π/6 | `(1 + 5/6)π` | 1 + 5/6 | 1.83 | 7 + 1/3 |
| 360° | 2π | `2π` | 2 | 2.00 | 8 |

Thirds and sixths have no exact decimal: type the amount rounded down to the cent, and store the fraction.

## More than one turn

Nothing is reduced. Each turn is 2 USD, and the turns are part of the amount.

| USD | Stored text | Turns |
|---|---|---|
| 2 | `2π` | 1 |
| 4 + 1/2 | `(4 + 1/2)π` | 2 + 1/4 |
| 46 + 1/2 (January) | `(46 + 1/2)π` | 23 + 1/4 |
| 80 | `80π` | 40 |

## Quick conversions

| From | To | Do |
|---|---|---|
| USD | units | × 4 |
| units | USD | ÷ 4 |
| USD | degrees | × 180 |
| degrees | USD | ÷ 180 |
| stored text | USD | cover the π |

- How to harvest with these angles: [harvest protocol](harvest-ladder.md).
- The rules of the notation: [π-radian protocol](pi-radian-monetary-unit.md).
- The circle is drawn by [`SCRIPTS/pi_circle.clj`](../SCRIPTS/pi_circle.clj) (`bb circle`).
