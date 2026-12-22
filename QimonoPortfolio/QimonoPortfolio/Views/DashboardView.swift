import SwiftUI
import SwiftData

struct DashboardView: View {
    @Query var sprintLots: [SprintLot]
    @Query var cryptoLots: [CryptoSprintLot]
    
    var body: some View {
        NavigationStack {
            List {
                Section("🧭 QIMONO DASHBOARD · STOCKS + CRYPTO") {
                    let stockEquity = sprintLots.reduce(0) { $0 + $1.marketValue }
                    let stockBasis = sprintLots.reduce(0) { $0 + $1.materialAnchor }
                    let (ready, reserve) = HarvestService.evaluateSprintLots(sprintLots)
                    let cryptoEquity = cryptoLots.reduce(0) { $0 + $1.marketValue }
                    let cryptoReady = HarvestService.evaluateCryptoLots(cryptoLots)
                    
                    LabeledContent("Stock Equity", value: String(format: "$%.2f", stockEquity))
                    LabeledContent("Stock Basis / Anchors", value: String(format: "$%.2f", stockBasis))
                    LabeledContent("Stock Open P/L", value: String(format: "$%.2f", stockEquity - stockBasis))
                    LabeledContent("Harvest Reserve (1%)", value: String(format: "$%.4f", reserve))
                    LabeledContent("Harvest Ready Stocks", value: "\(ready)")
                    LabeledContent("Harvest Ready Crypto", value: "\(cryptoReady)")
                    LabeledContent("Combined Equity*", value: String(format: "$%.2f", stockEquity + cryptoEquity))
                }
                
                Section("ENGINE COMPARISON") {
                    Text("Stocks: $150 allocated · $0 deployable (per Sep 14) · 1.9008 reserve")
                    Text("Crypto: $143.58 allocated · $29.29 deployable · USDC base, USDT residual 0.009")
                }
                
                Section("TODO from README") {
                    Text("⚠️ QUANTUM CHEMISTRY DIVERSIFICATION · UNFUNDED — needs fresh capital auth")
                    Text("⚠️ CRYPTO RECONCILIATION — 4.36 USDC outside experiment")
                    Text("📚 POLKADOT DEEP DIVE — research only")
                }
            }
            .navigationTitle("Dashboard")
        }
    }
}
