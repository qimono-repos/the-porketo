# Decision: harvest 150% of the gain, and move the anchor

**Status: approved by the asset holder on 31 December 2026, in force from slot 1, 1 January 2027.** Worked out and tested by Claude. How to apply it: [harvest protocol](../../protocols/harvest-ladder.md).

## Why

The budget is very small, so harvests matter more than the size of a position. Half of the gain on a small lot is often too little to sell: in October, IBM was harvested five times for 1.65 USD in all.

**Pay sooner.** On the way up nobody knows how the story ends. A gain that is not harvested can disappear, and then there was no harvest at all. The rule gives up some of the best case to make that less likely.

## Case study: Anthropic

![Never sold: 153. Half of the gain: 100 plus 45 in cash. 150% of the gain: 77 plus 63 in cash](../../BACKTESTS/harvest-150/anthropic-exercise.png)

100 USD on the day of the IPO, one move a day. Anthropic was a special case, because it kept rising. There the rule cost 13 USD against never selling (140 instead of 153). If the last close had been 80 instead, never selling would have left 80, and this rule 103 ([the rollercoaster](../../BACKTESTS/harvest-150/README.md#what-if-it-had-been-a-rollercoaster)).

## The rule

1. **Gain** = worth now − anchor. No gain, no harvest.
2. **Harvest** = gain × 3/2, rounded down to an [easy angle](../../protocols/harvest-ladder.md).
3. **New anchor = what is left** = worth now − harvest.
4. **Safety line:** never more than half of the position in one harvest.

**Example.** Anchor 80, worth 89. Gain 9, harvest 13.50, new anchor 75.50. The next harvest comes when the position is worth more than 75.50.

In maths, with U units, price P and anchor A:

- in USD: h = 3(UP − A) / 2
- in units: 3(UP − A) / (2P)
- new anchor: A′ = UP − h

The price **divides**. The first draft multiplied by 3P/2, which would have asked for about 1,030 USD out of a position of 106.

## The anchor may only move this way

| New anchor | What happens |
|---|---|
| **What is left** (this rule) | The same price never harvests twice |
| Old anchor minus the harvest | Harvests again at the same price. In the Anthropic exercise, everything is sold in six trading days |
| Average cost of what is left | The same mistake, slower: everything is sold in about three weeks |

## Two numbers instead of one

Until now the anchor was also what was paid. With this rule it only says **when to harvest**. Whether a position is in profit is a different question, answered by **what was paid**, which never changes.

- The trade book is not edited. A harvest is a new event, and it stores the new anchor in `anchorAfterUsdc` (the field exists since EVT-0044).
- Scoreboard per asset: money taken out + worth now − money put in.
- Lots of one asset that are harvested together end with the same anchor per unit, so they become one lot.

"Never sell at a loss" still holds: every harvest is at a higher price than the one before, and the first one is above the price paid.

## What the tests say

[Full test](../../BACKTESTS/harvest-150/README.md). In short: about 1.4 to 1.7 times the cash, with nearly the same total. It falls behind in a long rally, and it is ahead when the price comes back. The position shrinks: each climb of 10% leaves it 5% smaller in dollars.

## Smaller gains become possible

| App | Smallest order | Gain needed before | Gain needed now |
|---|---|---|---|
| Robinhood | 0.50 | 1.00 | 0.34 |
| Lemon (not confirmed) | about 1 | 2.00 | 0.67 |

## Where it applies

The opening anchors of 1 January stay as they are. These pages were changed together on 31 December, so that all six experts read the same rule: the harvest protocol, the buy and harvest criteria, the daily protocol and its prompts, the catch-up page, the January page, the handoff, the harvest calculator in `SCRIPTS/`, and the calendar notes.
