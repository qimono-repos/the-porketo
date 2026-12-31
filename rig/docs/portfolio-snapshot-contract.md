# Rig portfolio snapshot contract (draft)

Status: contract proposal grounded in the current `the_porketo_db` ledger and the 30 December 2026 opening snapshot. This is a GraphQL-first application contract, not a deployed server.

## Responsibilities

- MongoDB remains the canonical event store.
- A Borso domain layer replays/reconciles `trades` and derives positions, cash and app allocations.
- GraphQL is the preferred query API for application clients.
- The Borso MCP server is the watch-facing integration boundary. It must reuse the same domain/query service, not create a second portfolio calculation.
- Rig never connects directly to MongoDB and never receives database credentials.

## Verified opening snapshot

The 30 December 2026 app readings recorded in the handoff total **$287.07**:

| App | Holdings | Cash | Total |
|---|---:|---:|---:|
| Lemon Cash | 182.35 | 25.63 | 207.98 |
| Binance | 30.23 | 10.20 | 40.43 |
| Robinhood | 24.50 | 14.16 | 38.66 |
| **Total** | **237.08** | **49.99** | **287.07** |

The six holdings are ANT $79.01, IONQ $79.29, ALGO $30.23, SOL $24.50, JKS $12.03 and FSLR $12.02. Cash is USDT/USDt or USDC by app. Robinhood's app total was reported as $38.65, while the rounded components total $38.66; the handoff attributes the one-cent difference to rounding. Preserve the component sum ($287.07) and expose the note rather than silently changing a component.

This is a dated opening snapshot read from the apps on 30 December, not a live valuation.

## Ledger interpretation constraints

The live `trades` collection has 71 events and uses Decimal128 for financial and quantity fields. It is append-only. `RECON` establishes an opening position; `BUY` and `SELL` alter it; `WITHDRAW` changes cash; `CORRECTION` amends interpretation without rewriting the original event. Some opening stock units are unknown. Some grouped Lemon sales have only a group-level cash amount, not a defensible per-asset allocation. A replay must retain venue boundaries and lot identity, apply corrections, and preserve unknown values as unknown.

Do not calculate position value from quantity × price where quantity or mark price is absent/unverified. Do not add `sheet_history` or `zz_validator_test` to current positions.

## Proposed GraphQL SDL

Money and quantities are serialized as decimal strings to avoid JavaScript floating-point loss. Nullable value and quantity fields are intentional: a venue may not expose share counts, and an unmarked position must not be represented as zero.

```graphql
scalar DateTime
scalar Decimal

enum SnapshotStatus {
  VERIFIED
  PARTIAL
  STALE
}

enum AssetClass {
  STOCK
  CRYPTO
  CASH
}

type PortfolioSnapshot {
  id: ID!
  status: SnapshotStatus!
  currency: String!
  totalValue: Decimal
  valuationAsOf: DateTime
  sourceReadAt: DateTime
  generatedAt: DateTime!
  sourceEventCursor: String
  roundingNote: String
  venues: [VenueAllocation!]!
  positions: [PortfolioPosition!]!
}

type VenueAllocation {
  venueId: ID!
  venueName: String!
  totalValue: Decimal
  cashValue: Decimal
  holdingsValue: Decimal
  positions: [PortfolioPosition!]!
}

type PortfolioPosition {
  asset: String!
  name: String!
  assetClass: AssetClass!
  venueId: ID!
  quantity: Decimal
  quantityStatus: String!
  marketPrice: Decimal
  marketPriceAsOf: DateTime
  value: Decimal
  valueBasis: String!
  cashCurrency: String
}

type Query {
  portfolioSnapshot: PortfolioSnapshot!
  portfolioSnapshotAt(asOf: DateTime!): PortfolioSnapshot
}
```

## Chart mapping

- Inner ring: `PortfolioSnapshot.positions`, one slice per holding/cash pocket, using `value`.
- Outer ring: `PortfolioSnapshot.venues`, one slice per app, using `totalValue`.
- Center label: `totalValue`.
- Freshness label: `valuationAsOf` and `sourceReadAt`.
- If a value is null, or status is `PARTIAL` or `STALE`, show the incomplete/stale state; never disguise a missing mark as zero.

## Next backend work

1. Implement deterministic event replay for the six current assets and cash, including corrections and venue separation.
2. Verify the replay against the 30 December app snapshot, including the Robinhood one-cent rounding note.
3. Add a market-mark provider for current valuations, recording source and timestamp per mark.
4. Expose this contract through GraphQL. Have the MCP server consume the same domain service.
5. Add authentication and read-only authorization before exposing the VPS endpoint.

No VPS deployment, endpoint, market-price feed, or live GraphQL service is claimed to exist yet.
