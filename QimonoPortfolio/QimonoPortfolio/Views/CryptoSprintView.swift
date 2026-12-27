import SwiftUI
import SwiftData

struct CryptoSprintView: View {
    @Query(sort: \CryptoSprintLot.entryLabel) var lots: [CryptoSprintLot]
    @State private var checkpointTimer: String = "Next 2h checkpoint: --:--"
    
    var body: some View {
        NavigationStack {
            List {
                Section("Crypto Checkpoint Rule") {
                    Text("Each scheduled 2h checkpoint accrues 0.50 USDC mandatory deployment, even if missed. Backlog carries forward. Daily invariant: 12 × 0.50 = 6.00 USDC")
                        .font(.caption).foregroundStyle(.secondary)
                    Text(checkpointTimer).font(.footnote).bold()
                }
                
                ForEach(lots) { lot in
                    VStack(alignment: .leading, spacing: 4) {
                        HStack {
                            Text(lot.entryLabel).font(.headline)
                            Spacer()
                            Text(lot.signal).font(.caption2).bold()
                        }
                        Text("\(lot.asset) · \(lot.role)").font(.caption).foregroundStyle(.secondary)
                        HStack {
                            Text("Anchor \(lot.materialAnchor, specifier: "%.2f") USDC")
                            Spacer()
                            Text("MV \(lot.marketValue, specifier: "%.2f")")
                        }.font(.caption2)
                    }
                }
                
                Section("Cash Ammo") {
                    Text("USDC Cash Available: 29.285472 · USDT Residual: 0.009091")
                    Text("Outside experiment: 4.36637774 USDC — keep excluded until provenance identified")
                        .font(.caption2).foregroundStyle(.orange)
                }
            }
            .navigationTitle("Crypto Sprint · 143.58 USDC")
        }
    }
}
