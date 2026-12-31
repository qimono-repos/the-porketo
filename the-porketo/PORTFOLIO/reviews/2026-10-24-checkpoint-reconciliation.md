> **Historical copy, saved on 30 December 2026.** October used units of 0.75 and a Google Sheet as the book. Balances below are from 24 October.

# Checkpoint reconciliation · 2026-10-24 06:50 Halifax (GMT-3)


## Sources checked

| Source | What it is | Status |
|---|---|---|
| Book `1X5Jbger…X9V0` (TRADE-October-26-Sprint) | Canonical since 2026-10-16 (PROJECT_STATE.md) | Read: Trades-October, Crypto Trades, Trades, Sprint, Crypto Sprint, README |
| Book `1N_osVjW…KrY` | Old ID, still linked in the project and in calendar events | Permission denied (moved to Trash 2026-10-16). Not used. |
| Google Calendar | Numbered "Checkpoint N of 98" + "Harvest N of 98" events | Read Oct 6 to Oct 31 |
| `knowledge/trading_checkpoints_6h.ics` | Original 2026-10-06 export, 0.50 USDC, unnumbered | Stale. Not used for status. |
| Repo `the-porketo` (trunk) | Last commit 2026-10-21 13:13 | Read |
| Binance / Lemon order history | Execution truth | **Not available to me** |

## A. Current state

- **Last book entry:** 2026-10-21 12:49 (harvests). Nothing booked on Oct 22, 23 or 24.
- **Last investment:** TRD-0061, 2026-10-21 11:47, INFQ Lot 2 on Lemon, 10.06 USDC paid (receipt in book).
- **Last harvests:** 2026-10-21 12:46 to 12:49, five ladder harvests = 2.25 USDT (AXS, IBMB, SPCXB, BTC, TSLAB). Wallet USDT 30.15, tied out (journal).
- **Last checkpoint verified to a book note:** CP53 (2026-10-19 16:00), cleared by the 19 Oct catch-up batch, 0.33 USDC still owed (CRT-0074).
- **Last checkpoint the book claims:** CP62 (2026-10-21 22:00) plus 3.71 USDC prepaid into Oct 22 (TRD-0061 note).
- **Discrepancy (unresolved):** the rows don't support the CP62 claim. TRD-0061 says the backlog before it was ~1.85. Recounting the rows gives 16.08 (0.33 + CP54 to CP60 at 2.25). The 14.23 gap is either unbooked investments between 19 Oct 15:00 and 21 Oct 11:47, or a wrong note. I can't tell which without order history.
- **Latest slot passed:** CP71 (today 04:00). **Next:** CP72 today 10:00, about 3h10m from now.

## B. Catch-up

| | Reading A (book note) | Reading B (row recount) |
|---|---|---|
| Owed through CP71 | 16.54 USDC (≈22 units) | 30.77 USDC (≈41 units) |
| Owed through CP72 | 18.79 USDC (≈25 units) | 33.02 USDC (≈44 units) |
| Overdue slots with no evidence | CP64 (part) to CP71 | CP54 to CP71 |

Harvest slots 61 to 71 have no harvest evidence. Under the ladder protocol (2026-10-21) "no step fits, wait" is allowed, so no evidence doesn't automatically mean missed.

## Calendar problems

1. Checkpoint events say "Deploy 0.75 USDC". The rule has been 2.25 since CP20 (2026-10-11). **Fixed for CP72 to CP81 today.**
2. **CP82 to CP98 do not exist** (calendar stops at CP81, 26 Oct 16:00).
3. **Harvest 76 to 98 do not exist** (stops at Harvest 75, 25 Oct 04:15).
4. An old daily 22:00 event "Trading - Time-placed Investment Checkpoint" (0.50 rule) duplicates every 22:00 checkpoint.
5. Event descriptions link the old, trashed book ID. Fixed on CP72 to CP81.

## C. Plan (a "turn" = one working pass with the AI)

1. **Evidence (1 turn).** Albert exports Binance Convert + Spot order history and Lemon movements, 19 Oct 15:00 to now. AI books anything missing and settles reading A or B. Done when book USDC and USDT match the wallet.
2. **Catch-up investment (1 turn).** One batch, like the 19 Oct precedent: pick lots by tier, total = the confirmed backlog plus CP72. Book each receipt. Done when the backlog is 0.
3. **Harvest check (1 turn).** Run the ladder on today's prices. Done when every lot is either harvested or noted "no step fits".
4. **Back to cadence.** 1 turn per checkpoint from CP73 (today 16:00), 26 slots left.

Estimate: 3 turns to catch up (2 if the export resolves the gap straight away), then 1 per slot.

## D. Next action

Before 10:00 today: send the Binance and Lemon history since 19 Oct 15:00, or confirm that nothing was invested after 21 Oct 11:47. Then run the CP72 batch.

## Update 2026-10-24 07:00 · discrepancy resolved

Evidence (Albert's Binance screenshots, 2026-10-24 ~06:59):
- Assets History: last Binance movement is 21 Oct 12:49:45 (TSLAB harvest). Nothing after it.
- Binance USDC 233.89385027 (Spot 198.87385027 + Funding 35.02) = the post-deposit figure verified at CRF-NOV-0001 (20 Oct 12:45), to the decimal. So no USDC was spent on Binance after the 19 Oct batch.
- USDT 30.15355463, AXS, BTC, IBMB, ETH balances match the book.
- Albert confirms there was no other activity since 19 Oct (Lemon: only TRD-0061).

Result: **Reading B is correct.** The TRD-0061 note ("backlog ~1.85, covers CP61–CP62") is wrong. Proper reading: TRD-0061 paid 10.06 against 16.08 owed through CP60.

- Owed through CP71: **30.77 USDC**
- Owed through CP72 (today 10:00): **33.02 USDC ≈ 44 units of 0.75** (0.02 rounding)
- Covered so far: CP1–CP57 fully, about 0.73 of CP58.
