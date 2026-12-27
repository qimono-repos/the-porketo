import Foundation

// Simple importer that maps your Sep_15_Sprint sheet to SwiftData
// Your book: Trades A:M is source of truth, Positions derived, Sprint derived cockpit
// This mirrors that logic in code

struct ExcelImporter {
    // You already have the file at /mnt/data/... We parse via TabularData or manual mapping
    // For v1: user drops Excel into Files app, app reads via CoreXLSX or manual CSV export
    
    static func seedFromCurrentWorkbook() -> (stocks: [SprintLot], crypto: [CryptoSprintLot], positions: [Position]) {
        // Seed from your current state as of Sep 14
        let stockLots: [SprintLot] = [
            // from Sprint sheet
            makeLot("AAPL @ 321.98", ticker: "AAPL", anchor: 15, units: 0.045057, price: 334.68, entry: 321.98, catalyst: "Apple event ticket"),
            makeLot("IONQ Lot 1 @ 39.40", ticker: "IONQ", anchor: 20, units: 0.507614, price: 36.7, entry: 39.4, catalyst: "Investor Day exposure"),
            makeLot("IONQ Lot 2 @ 38.14", ticker: "IONQ", anchor: 9.95, units: 0.260895, price: 36.7, entry: 38.32, catalyst: "Superion 256 / add at lower price"),
            makeLot("ORCL Lot 1 @ 157.18", ticker: "ORCL", anchor: 15, units: 0.092152, price: 141.32, entry: 157.18, catalyst: "Earnings exposure"),
            makeLot("ORCL Lot 2 @ 150.53", ticker: "ORCL", anchor: 4.97, units: 0.033017, price: 141.32, entry: 151.43, catalyst: "AI/cloud infrastructure"),
            makeLot("AVGO @ 355.84", ticker: "AVGO", anchor: 10, units: 0.027533, price: 349.46, entry: 355.84, catalyst: "Post-Q3 rebound"),
            makeLot("QBTS @ 16.75", ticker: "QBTS", anchor: 10, units: 0.566015, price: 16.62, entry: 16.75, catalyst: "Extra quantum spice"),
            makeLot("FLKR Lot 1 @ 62.49", ticker: "FLKR", anchor: 9.97, units: 0.160015, price: 59.02, entry: 62.49, catalyst: "Korea weekend probe"),
            makeLot("FLKR Lot 2 @ 60.33", ticker: "FLKR", anchor: 4.97, units: 0.080285, price: 59.02, entry: 60.69, catalyst: "South Korea diversification"),
            makeLot("NVDA Lot 1 @ 225.27", ticker: "NVDA", anchor: 9.95, units: 0.04417, price: 211.11, entry: 226.4, catalyst: "Final-minute diversification"),
            makeLot("NVDA Lot 2 @ 218.57", ticker: "NVDA", anchor: 4.97, units: 0.022739, price: 211.11, entry: 219.88, catalyst: "AI infrastructure / add on weakness"),
            makeLot("CVX @ 214.91", ticker: "CVX", anchor: 9.95, units: 0.046532, price: 216.55, entry: 214.90, catalyst: "Chevron energy/oil"),
            makeLot("OKLO @ 40.46", ticker: "OKLO", anchor: 9.95, units: 0.247168, price: 35.91, entry: 40.45, catalyst: "Advanced nuclear / AI data-center power"),
            makeLot("HOOD @ 115.10", ticker: "HOOD", anchor: 4.97, units: 0.043439, price: 115.76, entry: 115.10, catalyst: "Robinhood platform"),
            makeLot("BLK @ 1080.09", ticker: "BLK", anchor: 2.49, units: 0.002315, price: 1075.77, entry: 1080.09, catalyst: "Asset management diversification"),
            makeLot("DUK @ 118.97", ticker: "DUK", anchor: 2.49, units: 0.020929, price: 118.97, entry: 119.44, catalyst: "Regulated utility"),
        ]
        
        let cryptoLots: [CryptoSprintLot] = [
            // abbreviated seed — your full sheet has 23 lots
        ]
        
        let positions: [Position] = []
        
        return (stockLots, cryptoLots, positions)
    }
    
    private static func makeLot(_ label: String, ticker: String, anchor: Double, units: Double, price: Double, entry: Double, catalyst: String) -> SprintLot {
        let lot = SprintLot()
        lot.lotLabel = label
        lot.ticker = ticker
        lot.materialAnchor = anchor
        lot.netUnits = units
        lot.currentPrice = price
        lot.avgEntryInclFees = entry
        lot.catalyst = catalyst
        return lot
    }
}
