# ALGO on Binance: two lots, two anchors (30 December 2026)

**Status:** DECIDED by Albert, 30 Dec 19:29 UTC: old lot 20.69, new lot 7.30, two separate harvests (gains are not added together). Albert saw 20.59 when answering; he was told the book supports 20.69 and it is used unless he objects.
**Asked by Albert (30 Dec, after the Binance clean-up):** keep the two ALGO harvest situations apart.
The anchor of the ALGO already held when the 2027 exercise started is unknown. The anchor of the ALGO bought today (7.30) is known.

## The two lots

| Lot | ALGO | Anchor (USD) | Source |
|---|---|---|---|
| Old | 194.84922631 | **20.69, decided** | opening EVT-0017 (168.09126876 ALGO, anchor 17.64) plus the DOT swap EVT-0030 (26.75795755 ALGO, anchor 3.05) |
| New, `ALGO@0.117238` | 62.26658017 | **7.30, known** | EVT-0041: receipt 30 Dec 16:24, 7.3 USDC at 0.117238, fee 0 |
| Total | 257.11580648 | 27.99 | Binance screen 16:24 |

## Why 20.69 for the old lot, and how sure it is

- 17.64 is what the book already uses for the opening ALGO. It is Binance's own cost on 29 December (value 18.92 minus unrealised gain 1.28). Albert's real purchase prices from before November are not in the book, so this is the "unknown" anchor, and Binance's average cost stands in for it.
- 3.05 is the DOT swap: 5.88 DOT were worth 3.05 when converted, and the book anchors a new lot at what was really given for it.
- Binance's own figure is a little lower. On 30 Dec its average cost (0.10546121 × 194.84922631) is about 20.55, and the 16:19 screen gives about 20.59 (22.68 − 2.09). The difference of about 0.10 to 0.14 is because Binance values the ALGO from DOT at about 2.91, not 3.05.
- Binance's unrealised gain cannot be used to check this. At 16:24 it showed 29.92 with a gain of 2.81, which means a cost of 27.11 for both lots. But at 0.1164 the new lot alone was below its 7.30. Treat Binance's PNL line as a display, not as a source.

**Recommendation:** 20.69, because every part of it is a booked event. 20.59 (Binance's view) is the other option, and the two are within 15 cents. If Albert picks 20.59, book a CORRECTION event; the old events are never edited.

## How each lot harvests (harvest ladder, protocols/harvest-ladder.md)

- **New lot:** gain = 62.26658017 × price − 7.30. First harvest at a gain of 1/3 dollar (π/6 taken), so at about 0.1226 per ALGO (7.63 ÷ 62.2666).
- **Old lot:** gain = 194.84922631 × price − 20.69. First harvest at about 0.1079 per ALGO (21.02 ÷ 194.849). It is already above that: at 0.1164 the gain is about 1.99.
- **Decided:** each ALGO lot is harvested on its own; this is an exception to rule 3 of the ladder (which adds the gains of lots that are up). Each lot's harvest must still clear the app's minimum on its own.
- Binance's minimum for a Convert or sale back to USDT is not confirmed for amounts under 1 USD.
