# Fees and minimums: Robinhood wallet, Binance, Lemon

**Checked on 29 and 30 December 2026.** Fees change. The preview screen in the app always wins. "Measured" means worked out from Albert's own receipts.

## Summary

| App | Cost of a trade | Smallest order |
|---|---|---|
| Robinhood wallet | about 0.85% per swap, measured | no minimum found; 0.50 USD for the network fee to be covered |
| Binance Convert | no separate fee; about 0.8% inside the price, measured once | 0.01 USDC for USDC to ALGO |
| Binance stocks | 0.05%, at least 0.17 USD per order | about 5.25 USD, tested |
| Lemon stocks | 0.5% | about 1 USD on their site; 2.01 and 2.97 went through |
| Lemon crypto | 0.3% | 1.52 is the smallest seen |

## Robinhood wallet

- [Swap fee](https://robinhood.com/us/en/support/articles/send-receive-and-swap-crypto) 0.80% on one network, 0.73% across networks, plus the provider's 0.05% (0.12% across networks through Lifi).
- [Network fee covered](https://robinhood.com/us/en/support/articles/covered-network-fees-robinhood-wallet/) for swaps of 0.50 USD or more, when that fee is 5 USD or less. An October copy gave 31 December 2026 as the end. The page no longer shows a date, but Robinhood may stop without notice.
- Not covered: transfers out, bridge fees, and opening a new Solana token account (about 0.00075 SOL, calculated).
- Measured on 29 December: 10 USDT on Ethereum became 9.89565 USDC on Solana, without needing ETH.
- Measured on 1 January 2027: a swap of 0.50 USD showed a network fee of "<0.01 USD" instead of 0.00, and the wallet fell 0.0000142 SOL (under 0.1 cent) more than the order. So the free network fee may have ended, at almost no cost. Receiving USDT on Solana for the first time added no visible account charge.

## Binance

- [Stocks](https://www.binance.com/en/fee/stocks): 0.17 USD minimum per order since 25 November 2026. The page says 5 USD to invest. In the app, a sale of 2.66 USD was refused and the limit was about 5.25.
- [Holdings under 5 USD](https://www.binance.com/en/support/faq/detail/7ae9ef8636e74e8b9c3b625677b83310) with no activity for 120 days may be sold by Binance after 30 days' notice.
- [Convert](https://www.binance.com/en/convert/USDC/ALGO): the cost is inside the quote and its size is not published.
- Spot: 0.1% is the usual example rate. The minimum order, about 5, was not confirmed.
- A withdrawal in local currency on 30 December showed about 1% less arriving than the sale gave. That is calculated; the app did not label it as a fee.

## Lemon

- When buying, the fee is taken out of the amount typed.
- USDC, USDT and USDS are [all credited as one balance](https://lemon.me/invertir-dolares-digitales), shown as USDt. There is no separate USDC pocket.
- Stock minimum: [1 USD](https://lemon.me/en/blog/inversiones-acciones), not tested.
- Lemon's help pages could not be opened.

## Harvesting into real US dollars

**Albert has not decided this.** The rule stays: harvests land in USDT.

- Binance offers [ALGO to USD](https://www.binance.com/en/convert/ALGO/USD) from 0.084 ALGO, and [USD to USDC](https://www.binance.com/en/convert/USD/USDC) from 0.01 USD at about one to one. A bank withdrawal by SWIFT costs 25 USD (Binance notice, 19 January 2026).
- Not confirmed: that Albert's app offers ALGO to USD, and its hidden cost.
- Lemon has no separate dollar balance.
- Claude's recommendation: harvest ALGO into USD on Binance, and leave Lemon in USDt with the harvested part tracked in MongoDB.
