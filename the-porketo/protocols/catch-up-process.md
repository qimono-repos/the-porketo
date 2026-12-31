# Catch-up process (checkpoint slots)

Adopted: 2026-10-24. Use this at **every** checkpoint, whoever runs it: Albert, ChatGPT, Claude or any other agent.

**You need a calculator and the calendar.** An AI is only for a quick check.

Since 1 January 2027: 1 unit = 0.25 USD = π/4 ([protocol](pi-radian-monetary-unit.md)), 2 slots a day at 11:30 and 23:30 Paramaribo, 3 units a slot (0.75 USD). The trade book is MongoDB. The old Google Sheet is historical evidence only, and this page no longer uses it; the 2026 version is in the git history.

## The one number to keep

**balance = 3 × slots due − units invested**

| Balance | Meaning | Do |
|---|---|---|
| 3 or more | This slot, and perhaps earlier ones, are open | Invest up to that many units |
| 1 or 2 | Part of this slot was already used | Invest them, or let them wait for the next slot |
| 0 | Up to date | Wait for the next slot |
| Below 0 | Units borrowed from the next slots | Wait, unless a minimum order needs it (see below) |

- **Slots due** = (day of January − 1) × 2 + 1 from 11:30, or + 2 from 23:30.
- **Units invested** = USD paid into slots so far × 4, fees included. Keep a running total, or use the [query](../no-sql/the_porketo_db/README.md#handy-queries). A receipt can leave a fraction of a unit: use the whole units and carry the rest.

Example: 5 January, 11:30. Slots due = 4 × 2 + 1 = 9, so 27 units. Invested so far: 24. Balance: 3, one normal slot.

## Borrowing between slots

An app may refuse a small order. A slot can then borrow units from the next slots, or leave its own for later (Albert, 2026-12-30). The balance keeps count, so nothing else needs recording.

Example with a minimum of 4 units (1 USD), as Lemon may have:

| Slot | Due | Balance before | Invest | Balance after |
|---|---|---|---|---|
| 1 | +3 | 3 | 4 | −1 |
| 2 | +3 | 2 | 4 | −2 |
| 3 | +3 | 1 | 4 | −3 |
| 4 | +3 | 0 | 0 | 0 |

Four slots, three orders of 1 USD, and the balance is back at 0. Borrow only what the minimum needs, and never more than the reserve in that app.

## The 5 steps

1. **Time.** Look at the calendar: which slot is it? Work out the slots due.
2. **Latest move.** Check that the last real fill is in the book. If one is missing, book it first. The wallet is the truth: if the book and the wallet disagree, stop and reconcile before investing.
3. **Harvest first.** For every lot, use the [harvest formula](harvest-ladder.md) with the live price in the app and the quantity held now: 150% of the gain, rounded down to an easy angle (look up the cents in the table there), and at most half of the position. **Then write down the new anchor: what is left.** Add the gains of an asset's lots together first. Every lot is either harvested or noted "wait".
4. **Invest** by the balance above. Choose with the tiers ([`three-units-per-slot-fibonacci-tiers.md`](../DECISIONS/strategy/three-units-per-slot-fibonacci-tiers.md)) and the buy criteria ([`2026-10-16-buy-and-harvest-decision-criteria.md`](../DECISIONS/strategy/2026-10-16-buy-and-harvest-decision-criteria.md)).
5. **Log it.** Book each fill in MongoDB from its receipt, with the slot number. An order that covers several slots gets the first and the last one.

## Catch-up batch (how to size it)

Ready-made prompt for any AI: [`AI/prompts/catch-up-investment-batch.md`](../AI/prompts/catch-up-investment-batch.md).

1. **N is units, not dollars.** It is the balance above. 1 unit = 0.25 USD, so 44 units = 11.00 USD.
2. **Slots = floor(N / 3).** Every slot is exactly 3 units: one A, or one B + one C, or three C. Remainder 1 = one extra C; remainder 2 = one extra B or two extra C.
3. **Write the slot plan**, e.g. `3 × A, 8 × (B + C), 3 × (C + C + C), remainder 2 = B`. B picks must equal the C picks used in B + C slots.
4. **Merge per asset.** An asset's units = tier units × slots it appears in. One order per asset.
5. **USD to type = units × 0.25** (units ÷ 4). Every amount is a multiple of 0.25.
6. **Check:** total units = N and total USD = N × 0.25, exactly.
7. **Venue:** crypto and bStocks (…B) through Binance Convert (no fee, 24/7). Avoid plain Binance Stocks (DUK, MDB, QBTS, IONQ, OKLO, XNDU, PSQL) for small amounts: 0.17 fee, ~5.17 minimum, market hours only.
8. Only assets already held. No new players.
9. **January 2027:** each app buys only its own assets, from its own reserve (Robinhood SOL, Binance ALGO, Lemon ANT, IONQ and FSLR). Smallest orders: 2 units on Robinhood; Lemon may need about 4 (1 USD, not confirmed). Borrow between slots, or wait, to reach them.

## Rules

- A slot is 3 units of 0.25 = 0.75 USD. Missed slots carry forward. They are never forgiven silently.
- Slot N's window runs from its time until the next slot.
- The full amount paid, including the fee, counts against the slots.
- Only real fills count. A plan, a calendar event or a note is not proof.
- Don't recompute history from notes. The status comes from the balance.

## How many turns does a catch-up take?

A "turn" is one working pass with an AI. A typical catch-up needs:

- 1 turn to check the latest move against the wallet (step 2),
- 1 turn to harvest and invest the batch (steps 3 and 4),
- then 1 turn per slot to stay on the cadence.

## Precedent

2026-10-24: the book claimed slots were covered through CP62, but its rows only covered up to part of CP58. Binance USDC (unchanged since 20 Oct) proved there were no unbooked buys. Root cause: slot coverage lived only in free-text notes. Fix: the `Slots` tab of that time and this process. Report: `/mnt/project-files/reconciliation/2026-10-24-checkpoint-reconciliation.md` (project files).
