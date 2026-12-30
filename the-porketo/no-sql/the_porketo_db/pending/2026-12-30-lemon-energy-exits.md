# Pending: Lemon NXT, ENPH and ALB exits of 30 December 2026 (NOT yet in `trades`)

Status: **draft, waiting for the three receipts** (units, price, gross, fee 0.5%, net USDt).
Reported by Albert on the live call, about 17:27 Paramaribo time: all of Nextpower, Enphase
and Albemarle sold into USDt. Lemon has no unit counts for these in the opening balances.

| # | Action | Asset | Units | Price | Net USDt | Opening event (anchor) | Value at 17:20 |
|---|---|---|---|---|---|---|---|
| 1 | SELL | NXT | all, null | null | null | EVT-0010 (5.98) | 5.71 |
| 2 | SELL | ENPH | all, null | null | null | EVT-0011 (5.98) | 4.99 |
| 3 | SELL | ALB | all, null | null | null | EVT-0012 (4.92) | 4.35 |

**Check:** Albert read the Dólar Digital balance as **28.29 USDt** after these sales.
Before them the book gives 13.28 (18.84 on screen at 16:51 − 12.06 JKS − 2.98 FSLR + 9.48 DUK).
So the three net amounts must add up to **15.01** (values at 17:20 minus 0.5% give about 14.97).

For every row: `assetClass` stock, `venue` "Lemon Cash", `quoteAsset` USDT, `harvest` false,
`relatedEvents` includes "JANUARY-2027-CLEANUP", `fee.rate` 0.005, `fee.base` = printed gross.

## Oklo, sold by 17:32

| # | Action | Asset | Units | Price | Net USDt | Opening event (anchor) | Value at 17:20 |
|---|---|---|---|---|---|---|---|
| 4 | SELL | OKLO | all, null | null (app showed about 19.07) | null | EVT-0007 (12.19) | 6.33 |

**Check:** Lemon USDt read as **34.63** after the sale (28.29 before), so net about **6.34**.
Lemon now holds only the January plan: ANT, IONQ, FSLR, JKS.

Possible next event (not final, do not book yet): Albert may withdraw roughly 9 to 10.60 USDt
from Lemon to local currency. Book it as action WITHDRAW, with no reason stated.
