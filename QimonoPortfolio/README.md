# QimonoPortfolio — iPad Native

Native SwiftUI app that ports your `Sep_15_Sprint_-_100_Trading_Ticket.xlsx` trading book to iPad.

## Mirrors your Excel operating runbook
Step -1 Capture Previous Reference → Step 0 Refresh Current Prices → Step 1 Execute outside sheet → Step 2 Append event → Step 3 Extend positions → Step 4 Strategy lot → Step 5 Verify cockpit

### Models (same as sheets)
- `Trade` → Trades!A:M (event-sourced, append-only)
- `CryptoTrade` → Crypto Trades
- `Position` → aggregate ticker accounting (net units, cost basis, market value)
- `SprintLot` → Sprint — immutable strategy lot with material anchor, harvest threshold
- `CryptoSprintLot` → Crypto Sprint — each BUY intent = own row, never blend

### Harvest logic (from your sheets)
```
excess = marketValue - materialAnchor
harvestThreshold = materialAnchor + targetProfit // stocks: +0.10, crypto: +0.01
signal = excess >= 0.10 ? .harvest : .wait
reserve = 1% app tax (internal friction)
```
Preserved: separate lots for same ticker (IONQ Lot1 / Lot2), material anchor stays immutable.

### CEDEAR handling
Your broker debits USDT, materializes fractional US shares. App stores:
- `debitedAmount`, `materializedAmount`, `fee`, `brokerPriceUSD`, `units`
This matches your Trades columns. CEDEAR ratio can be added as `cedearRatio` later if your broker exposes it.

### Crypto (Binance)
Reporting base USDC, but native cash may be USDT when pair requires it. Fee asset kept as BNB / native. Wallet reconciliation outside experiment (your 4.36 USDC) tracked as `outsideExperimentUSDC`.

## How to open in Xcode
1. Open Xcode → File → New → Project → App → SwiftUI, name QimonoPortfolio, iPad, SwiftData enabled
2. Replace generated files with this folder content
3. Add your Excel to app bundle (File → Add Files) or use the Import sheet in-app
4. Build for iPad (My Mac + iPad destination or real device)

No distribution needed — runs locally.

## Next steps TODO in app
- Implement Yahoo Finance fetch for Positions!M:M and StockAnalysis fallback (Step -1)
- Implement Binance public API for Crypto Positions!I:I & H:H (Step 0)
- Hook 2h checkpoint timer for crypto backlog rule (0.50 USDC per checkpoint)
