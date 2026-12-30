# Pending: Lemon quantum exits of 30 December 2026 (NOT yet in `trades`)

**BOOKED 30 Dec 20:50 UTC.** IonQ buy EVT-0064 (receipt: 2.196483516 at 34.13, invested 74.95, fee 0.38, debited 75.33; anchor OPEN). Six sales EVT-0065 to EVT-0070: cash only as the group total 41.39 = 75.33 - 33.94 (calculated, field cashGroup); realized about -29.25 against anchors 70.64. INFQ, QBTS, QNT, RGTI units marked unconfirmed (from earlier screens).

Status: **draft, waiting for the receipts** (price, gross, fee 0.5%, net USDt).
Nothing is estimated. Ids are given at insert time (next free when written: EVT-0046).

Source: Lemon activity list, phone 16:45 Paramaribo time (UTC-3). It shows quantities only.
Albert sold every quantum name except IonQ, which is the only quantum stock kept for January.

| # | Action | Asset | Units (all held) | Price | Net USDt | Opening event (anchor) |
|---|---|---|---|---|---|---|
| 1 | SELL | QUBT | 0.329949238 | null | null | EVT-0014 (2.21) |
| 2 | SELL | XNDU | 2 | null | null | EVT-0008 (21.04) |
| 3 | SELL | INFQ | 0.702646046 | null | null | EVT-0009 (6.35) |
| 4 | SELL | QBTS | 0.983647942 | null | null | EVT-0006 (16.33) |
| 5 | SELL | QNT | 0.156025167 | null | null | EVT-0005 (8.70) |
| 6 | SELL | RGTI | 0.919924917 | null | null | EVT-0002 (16.01) |

For every row: `assetClass` stock, `venue` "Lemon Cash", `quoteAsset` USDT, `harvest` false,
`relatedEvents` includes "JANUARY-2027-CLEANUP", `fee` with `rate` 0.005 and `base` = the printed gross.
List order on screen is newest first, so RGTI was sold first and QUBT last.

Check when booking: Dólar Digital was 52.78 USDt before these sales (after EVT-0045). The
IonQ debit minus the sum of the six net amounts must equal 52.78 − 18.84 = 33.94 (balance 18.84 USDt at 16:51, after the IonQ buy).

Not part of this batch: the "Venta ANT 0.01299" of 28 December is before the opening
balances of 29 December, so it is already inside EVT-0001.

## Confirmed on the Lemon activity list (17:37 Paramaribo time)

BUY IONQ 2.196483516; SELL QUBT 0.329949238; SELL XNDU 2. The list also confirms FSLR 0.020347761 (EVT-0047) and JKS 1.783590963 (EVT-0046). The other quantum lines were below the screen; their counts above came from earlier screens.

## Decision 30 Dec 17:42 Paramaribo time

Albert: no sale receipts needed, only purchases. These six sales will be booked like the energy group: confirmed units, cash only as a group total = IonQ debit - 33.94, calculated. Waiting only for the IonQ purchase receipt.
