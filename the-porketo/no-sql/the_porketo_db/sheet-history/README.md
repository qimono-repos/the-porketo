# Sheet history (Sep to Oct 2026)

The three history tabs of the old Google Sheet book, migrated on 2026-12-29 as Albert asked on 7 Nov.

| Tab | Rows | Sum of the cash-flow column |
|---|---|---|
| Trades (Lemon Cash stocks) | 44 | -53.85 |
| Trades-October (Binance and Lemon stocks) | 57 | -15.16009614 |
| Crypto Trades | 111 | 160.962461993 |

## Why a separate collection

The opening balances of 29 Dec (`trades`, EVT-0001 to EVT-0028) already hold the result of all these trades.
So the history lives in `the_porketo_db.sheet_history`, never in `trades`, and every document has
`countsInPositions: false`. Positions and cash are computed from `trades` only. Do not add the two together.

## Documents

- `_id` is `<tab>:<original event id>`, for example `Crypto Trades:CRT-0001`. The Sheet ids are kept as they were
  (MIG, TRD, STT, STF, STR, CRF, CRT, CRR, CFX, CORR...). `CRF-0002` appears twice in Crypto Trades; the second is `#2`.
- `sourceTab` and `sourceRow` point back to the Sheet row.
- Money and units are Decimal128. Times stay as the Sheet text (`executedAtText`), because the Sheet mixes ART, Halifax
  and Paramaribo and some rows only say "exact time: Convert history". No time was guessed.
- `sheet-history.json` is the full set, notes and forecasts included. Atlas got a slimmer copy through the connector
  (no notes, no forecast columns, long text cut to 32 characters). Run `import.mongosh.js` to replace it with the full one.
- `sheet-tabs.raw.json` is the raw Sheet read of 29 Dec; `convert_sheet_tabs.py` turns it into `sheet-history.json`.
