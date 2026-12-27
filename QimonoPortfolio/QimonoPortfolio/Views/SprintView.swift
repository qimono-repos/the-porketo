import SwiftUI
import SwiftData

struct SprintView: View {
    @Query(sort: \SprintLot.lotLabel) var lots: [SprintLot]
    
    var body: some View {
        NavigationStack {
            List {
                ForEach(lots) { lot in
                    VStack(alignment: .leading, spacing: 6) {
                        HStack {
                            Text(lot.lotLabel).font(.headline)
                            Spacer()
                            Text(lot.isHarvestReady ? "⚡ HARVEST" : "WAIT")
                                .font(.caption).bold()
                                .padding(4).background(lot.isHarvestReady ? Color.green.opacity(0.2) : Color.gray.opacity(0.2)).cornerRadius(6)
                        }
                        Text("\(lot.ticker) · \(lot.catalyst)").font(.subheadline).foregroundStyle(.secondary)
                        HStack {
                            Text("Anchor $\(lot.materialAnchor, specifier: "%.2f")")
                            Spacer()
                            Text("MV $\(lot.marketValue, specifier: "%.2f")")
                            Spacer()
                            Text("Excess $\(lot.excess, specifier: "%.2f")").foregroundStyle(lot.excess >= 0 ? .green : .red)
                        }.font(.caption)
                        ProgressView(value: max(0, lot.marketValue), total: lot.harvestThreshold)
                    }
                    .padding(.vertical, 4)
                }
            }
            .navigationTitle("Sep 15 Sprint · $150 Ticket")
            .toolbar { Button("Refresh Prices") { /* Call PriceService Step 0 */ } }
        }
    }
}
