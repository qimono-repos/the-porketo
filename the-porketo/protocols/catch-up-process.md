# Catch-up process (checkpoint slots)

Adopted: 2026-10-24. Use this at **every** checkpoint, whoever runs it: Albert, ChatGPT, Claude or any other agent.

> **From 1 Nov 2026:** fills are booked in MongoDB (`the_porketo_db.trades`, stocks and crypto in one collection), not in the Sheet's trade tabs. See [`no-sql/the_porketo_db/README.md`](../no-sql/the_porketo_db/README.md). The Sheet is the October archive. Steps 2 and 5 below still name the Sheet tabs until the November slot tracking moves too.

> **From 1 January 2027: 1 unit = 0.25 USD = π/4** ([protocol](pi-radian-monetary-unit.md)). There are 2 slots a day, at 11:30 and 23:30 Paramaribo, of 3 units each (0.75 USD). This page uses the new unit, except in the precedents of October 2026, where a unit was 0.75.
>
> The Sheet's `Slots` and `Dashboard` tabs still count in the old unit and the old slots, so **do not read January's status there.** Work it out from MongoDB:
>
> **units owed = 3 × slots due − 4 × USD paid into slots in January**
>
> Slots due = (day − 1) × 2 + 1 after 11:30, or + 2 after 23:30. USD paid is the sum of `anchorUsdc` over January's buys that have a slot number ([query](../no-sql/the_porketo_db/README.md#handy-queries)). Above 0 means catch up, 0 means up to date, below 0 means ahead. Fees can leave a fraction of a unit: invest the whole units and carry the rest.

## The 5 steps

1. **Time.** Write down the current Halifax time (GMT-3) and the current slot #. The book shows both: `Slots!B13` and `Slots!B14`.
2. **Latest move.** Look at the last rows of `Trades-October`, `Crypto Trades` and `Trades`, and at `Slots!B19` (the last slot with an investment logged). If a real fill is missing from the book, book it first. The wallet is the truth. If the book and the wallet disagree, stop and reconcile before investing.
3. **Harvest first.** Run [`harvest-ladder.md`](harvest-ladder.md) on the book's **`Prices` tab**. The price worker (`apps-script/`) refreshes it at 03:00, 09:00, 15:00 and 21:00 Halifax, one hour before each slot. `✅ FRESH` (under 13 h) is good enough; `⏳ OUTDATED` means check the live venue price first. Use each lot's **current units** (after earlier harvests), check every lot of the asset, and add their excess together. Never harvest more than 50% of the excess (ladder amendment 2026-10-24). Every lot is either harvested or noted "no step fits".
4. **Invest.** Read the status on `Dashboard!A18` (same as `Slots!B17`):
   - `UP TO DATE`: invest this slot's 3 units (0.75 USD).
   - `CATCH UP · N units`: invest N units, in **one batch** if that's practical (precedent: the 19 Oct batch, 65 units of 0.75). Fill it by tier ([`three-units-per-slot-fibonacci-tiers.md`](../DECISIONS/strategy/three-units-per-slot-fibonacci-tiers.md)) and the buy criteria ([`2026-10-16-buy-and-harvest-decision-criteria.md`](../DECISIONS/strategy/2026-10-16-buy-and-harvest-decision-criteria.md)).
   - `AHEAD · WAIT`: do not invest. Follow [`ahead-wait-process.md`](ahead-wait-process.md).
5. **Log the slot.** Book each fill in its trade tab, with the slot # in the trade row's slot column. Then in `Slots`, on the row of the slot window the money was spent in, type the USDC paid (fee included) in column F, the event IDs in G and the harvest result in H. The status updates by itself.

## Catch-up batch (how to size it)

Ready-made prompt for any AI: [`AI/prompts/catch-up-investment-batch.md`](../AI/prompts/catch-up-investment-batch.md).

1. **N is units, not dollars.** Take it from the formula above. 1 unit = 0.25 USD, so 44 units = 11.00 USD.
2. **Slots = floor(N / 3).** Every slot is exactly 3 units: one A, or one B + one C, or three C. Remainder 1 = one extra C; remainder 2 = one extra B or two extra C.
3. **Write the slot plan**, e.g. `3 × A, 8 × (B + C), 3 × (C + C + C), remainder 2 = B`. B picks must equal the C picks used in B + C slots.
4. **Merge per asset.** An asset's units = tier units × slots it appears in. One Convert per asset.
5. **USD to type = units × 0.25** (units ÷ 4). Every amount is a multiple of 0.25.
6. **Check:** total units = N and total USD = N × 0.25, exactly.
7. **Venue:** crypto and bStocks (…B) through Binance Convert (no fee, 24/7). Avoid plain Binance Stocks (DUK, MDB, QBTS, IONQ, OKLO, XNDU, PSQL) for small amounts: 0.17 fee, ~5.17 minimum, market hours only.
8. Only assets already held. No new players.
9. **January 2027:** each app buys only its own assets, from its own reserve (Robinhood SOL, Binance ALGO, Lemon ANT, IONQ and FSLR). Save units up until the order is big enough: at least 2 units on Robinhood; Lemon may need about 4 (1 USD, not confirmed).

## Rules

- The price worker refreshes at 03:00, 09:00, 15:00 and 21:00 Halifax, one hour before each slot (04, 10, 16, 22). So at every slot, the Prices tab is at most an hour old. Details: [`apps-script/README.md`](../apps-script/README.md).
- A slot is 3 units of 0.25 = 0.75 USD. Missed slots carry forward. They are never forgiven silently.
- Slot N's window runs from its time until the next slot (04:00, 10:00, 16:00, 22:00 Halifax).
- The full amount paid, including the fee, counts against the slots.
- Only real fills count. A plan, a calendar event or a note is not proof.
- Don't recompute history from notes. The `Slots` tab is the single place where slot status is derived.

## How many turns does a catch-up take?

A "turn" is one working pass with an AI. A typical catch-up needs:

- 1 turn to check the latest move against the wallet (step 2),
- 1 turn to harvest and invest the batch (steps 3 and 4),
- then 1 turn per slot to stay on the cadence.

## Precedent

2026-10-24: the book claimed slots were covered through CP62, but its rows only covered up to part of CP58. Binance USDC (unchanged since 20 Oct) proved there were no unbooked buys. Root cause: slot coverage lived only in free-text notes. Fix: the `Slots` tab and this process. Report: `/mnt/project-files/reconciliation/2026-10-24-checkpoint-reconciliation.md` (project files).
