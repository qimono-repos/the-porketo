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

After these, Oklo (OKLO, about 6.33, opening EVT-0007, anchor 12.19) is the only stock in
Lemon outside the January plan; Albert has not decided yet.
