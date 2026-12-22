import SwiftUI

struct ContentView: View {
    var body: some View {
        TabView {
            DashboardView()
                .tabItem { Label("Dashboard", systemImage: "chart.pie.fill") }
            SprintView()
                .tabItem { Label("Sprint $150", systemImage: "atom") }
            CryptoSprintView()
                .tabItem { Label("Crypto Sprint", systemImage: "bitcoinsign.circle.fill") }
            PositionsView()
                .tabItem { Label("Positions", systemImage: "list.bullet.rectangle") }
            TradeEntryView()
                .tabItem { Label("New Trade", systemImage: "plus.circle.fill") }
        }
    }
}
