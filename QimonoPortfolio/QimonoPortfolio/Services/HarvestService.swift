import Foundation

struct HarvestService {
    static func evaluateSprintLots(_ lots: [SprintLot]) -> (ready: Int, reserve: Double) {
        let ready = lots.filter { $0.isHarvestReady }.count
        let reserve = lots.reduce(0.0) { $0 + max(0, $1.excess) * 0.01 }
        return (ready, reserve)
    }
    static func evaluateCryptoLots(_ lots: [CryptoSprintLot]) -> Int {
        lots.filter { $0.excess >= $0.targetProfit }.count
    }
}
