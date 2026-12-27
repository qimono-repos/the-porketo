import SwiftUI
import SwiftData

struct TradeEntryView: View {
    @Environment(\.modelContext) var modelContext
    @State private var ticker = "AAPL"
    @State private var action = "BUY"
    @State private var debited = "5.00"
    @State private var materialized = "4.97"
    @State private var price = ""
    @State private var units = ""
    @State private var fee = "0.03"
    @State private var reason = ""
    
    var body: some View {
        NavigationStack {
            Form {
                Section("Step 1 — Execute outside the sheet (real broker)") {
                    Text("Do NOT pre-book. Place real order in broker/exchange first, then capture confirmation here.").font(.caption).foregroundStyle(.secondary)
                }
                Section("Step 2 — Append Event") {
                    TextField("Ticker / Asset", text: $ticker)
                    Picker("Action", selection: $action) {
                        Text("BUY").tag("BUY")
                        Text("SELL").tag("SELL")
                    }.pickerStyle(.segmented)
                    TextField("Debited Amount (USDT/USDC)", text: $debited).keyboardType(.decimalPad)
                    TextField("Materialized / Converted Amount", text: $materialized).keyboardType(.decimalPad)
                    TextField("Broker Price USD", text: $price).keyboardType(.decimalPad)
                    TextField("Units Received", text: $units).keyboardType(.decimalPad)
                    TextField("Fee / Friction", text: $fee).keyboardType(.decimalPad)
                    TextField("Reason / Thesis", text: $reason)
                }
                
                Button("Append Trade + Update Cockpit") {
                    guard let p = Double(price), let u = Double(units), let d = Double(debited), let m = Double(materialized), let f = Double(fee) else { return }
                    
                    if ticker.uppercased() == ticker && ["AAPL","IONQ","ORCL","AVGO","QBTS","FLKR","NVDA","CVX","OKLO","HOOD","BLK","DUK","PFE","BAS","ROG","BNTX"].contains(ticker.uppercased()) {
                        // Stock path
                        let trade = Trade(ticker: ticker.uppercased(), action: action == "BUY" ? .buy : .sell, converted: m, debited: d, price: p, units: u, fees: f, reason: reason)
                        modelContext.insert(trade)
                        
                        // Step 3 + 4: update or create SprintLot (simplified)
                        let lot = SprintLot()
                        lot.lotLabel = "\(ticker.uppercased()) @ \(p) – \(Date().formatted(date: .abbreviated, time: .shortened))"
                        lot.ticker = ticker.uppercased()
                        lot.materialAnchor = m
                        lot.netUnits = u
                        lot.currentPrice = p
                        lot.avgEntryInclFees = p + f
                        lot.catalyst = reason
                        modelContext.insert(lot)
                    } else {
                        // Crypto path
                        let ctrade = CryptoTrade(asset: ticker.uppercased(), action: action, amount: m, price: p, units: u)
                        ctrade.feeQty = f
                        modelContext.insert(ctrade)
                        
                        let clot = CryptoSprintLot()
                        clot.entryLabel = "\(ticker.uppercased()) @ \(p)"
                        clot.asset = ticker.uppercased()
                        clot.materialAnchor = m
                        clot.units = u
                        clot.avgEntry = p
                        clot.currentPrice = p
                        modelContext.insert(clot)
                    }
                    
                    // Reset
                    reason = ""
                }
            }
            .navigationTitle("New Execution")
        }
    }
}
