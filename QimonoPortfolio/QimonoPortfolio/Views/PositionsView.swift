import SwiftUI
import SwiftData

struct PositionsView: View {
    @Query var positions: [Position]
    
    var body: some View {
        NavigationStack {
            List {
                ForEach(positions) { pos in
                    VStack(alignment: .leading) {
                        Text(pos.ticker).bold()
                        HStack {
                            Text("Units \(pos.netUnits, specifier: "%.6f")")
                            Spacer()
                            Text("Cur $\(pos.currentPriceManual, specifier: "%.2f")")
                        }.font(.caption)
                        Text("MV $\(pos.marketValue, specifier: "%.2f") · uPL $\(pos.unrealizedPL, specifier: "%.2f")").font(.caption2)
                    }
                }
            }
            .navigationTitle("Positions (Aggregate)")
            .overlay {
                if positions.isEmpty {
                    ContentUnavailableView("No positions yet", systemImage: "chart.line.downtrend.xyaxis", description: Text("Import your Excel or add trades. Positions derive from Trades."))
                }
            }
        }
    }
}
