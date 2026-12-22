import Foundation
import SwiftData

enum TradeAction: String, Codable { case buy = "BUY", sell = "SELL" }
enum AssetEngine: String, Codable { case stocks, crypto }

@Model
class Trade {
    var eventID: String = UUID().uuidString
    var executedAt: Date?
    var ticker: String = ""
    var action: String = "BUY" // BUY/SELL
    var convertedAmount: Double = 0 // materialized $
    var debitedAmount: Double = 0 // what broker debited
    var brokerPrice: Double = 0
    var units: Double = 0
    var fees: Double = 0
    var reason: String = ""
    var relatedEvent: String?
    var notes: String = ""
    var cashFlow: Double = 0
    var signedUnits: Double = 0
    var transactionID: String?
    
    init(ticker: String, action: TradeAction, converted: Double, debited: Double, price: Double, units: Double, fees: Double, reason: String) {
        self.ticker = ticker
        self.action = action.rawValue
        self.convertedAmount = converted
        self.debitedAmount = debited
        self.brokerPrice = price
        self.units = units
        self.fees = fees
        self.reason = reason
        self.cashFlow = action == .buy ? -debited : converted - fees
        self.signedUnits = action == .buy ? units : -units
        self.executedAt = Date()
        self.eventID = "TRD-\(Int(Date().timeIntervalSince1970) % 100000)"
    }
}

@Model
class CryptoTrade {
    var eventID: String = ""
    var executedAt: Date = Date()
    var asset: String = ""
    var action: String = "BUY"
    var quoteAsset: String = "USDC"
    var reportAmount: Double = 0
    var executionPrice: Double = 0
    var units: Double = 0
    var feeAsset: String = "USDC"
    var feeQty: Double = 0
    var method: String = "Binance Convert"
    var notes: String = ""
    var cashFlow: Double = 0
    
    init(asset: String, action: String, amount: Double, price: Double, units: Double) {
        self.asset = asset
        self.action = action
        self.reportAmount = amount
        self.executionPrice = price
        self.units = units
        self.eventID = "CRT-\(UUID().uuidString.prefix(6))"
        self.cashFlow = action == "BUY" ? -amount : amount
    }
}

@Model
class Position {
    @Attribute(.unique) var ticker: String = ""
    var netUnits: Double = 0
    var convertedBuys: Double = 0
    var buyFees: Double = 0
    var avgEntryInclFees: Double = 0
    var convertedSells: Double = 0
    var sellFees: Double = 0
    var openCostBasis: Double = 0
    var realizedPL: Double = 0
    var currentPriceManual: Double = 0 // Positions!L:L
    var previousClose: Double = 0 // Positions!M:M Step -1
    var marketValue: Double { netUnits * currentPriceManual }
    var unrealizedPL: Double { marketValue - openCostBasis }
    var status: String = "OPEN"
    var notes: String = ""
}

@Model
class SprintLot {
    @Attribute(.unique) var lotLabel: String = "" // e.g. "IONQ Lot 1 @ 39.40"
    var ticker: String = ""
    var catalyst: String = ""
    var catalystDate: Date?
    var materialAnchor: Double = 0 // strategy reference, immutable
    var status: String = "OPEN"
    var avgEntryInclFees: Double = 0
    var netUnits: Double = 0
    var currentPrice: Double = 0
    var targetProfit: Double = 0.1 // stocks: $0.10 per your sheet
    var signal: String = "WAIT"
    
    var marketValue: Double { netUnits * currentPrice }
    var excess: Double { marketValue - materialAnchor }
    var harvestThreshold: Double { materialAnchor + targetProfit }
    var netHarvestAfterTax: Double {
        let tax = max(0, excess) * 0.01
        return max(0, excess - tax)
    }
    var isHarvestReady: Bool { excess >= targetProfit }
}

@Model
class CryptoSprintLot {
    @Attribute(.unique) var entryLabel: String = "" // ETH @ 2483.05
    var asset: String = ""
    var role: String = ""
    var materialAnchor: Double = 0
    var units: Double = 0
    var avgEntry: Double = 0
    var currentPrice: Double = 0
    var targetProfit: Double = 0.01 // crypto: 0.01 USDC per your sheet
    var marketValue: Double { units * currentPrice }
    var excess: Double { marketValue - materialAnchor }
    var harvestThreshold: Double { materialAnchor + targetProfit }
    var signal: String { excess >= targetProfit ? "⚡ HARVEST" : "WAIT" }
}
