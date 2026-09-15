import SwiftUI
import SwiftData

@main
struct QimonoPortfolioApp: App {
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
        .modelContainer(for: [Trade.self, CryptoTrade.self, Position.self, SprintLot.self, CryptoSprintLot.self])
    }
}
