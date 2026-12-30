# Binance on the iPhone: exact taps

**Screens from 30 December 2026.** Binance changes its app often. If your screen looks different, trust the screen and correct this page.

Everything here comes from one real session by Albert, 15:42 to 16:24 Córdoba time (GMT-3). Three screens were not captured: the preview of a Market Buy, the last confirmation of a Convert, and the confirmation of a Cancel. The prices are from that day, so do not reuse them.

| I want to | Go to |
|---|---|
| Buy ALGO, the usual January move | [1. Convert USDC into ALGO](#1-convert-usdc-into-algo) |
| Buy or sell a stock | [2. The stock screen](#2-the-stock-screen) |
| Find or cancel a waiting order | [3. Waiting orders](#3-waiting-orders) |
| Sell a stock position that is too small | [4. Clear a small position](#4-clear-a-small-position) |
| Understand something odd | [5. If something looks wrong](#5-if-something-looks-wrong) |

**Typing numbers:** this phone uses a decimal comma. Type `0,75`, not `0.75`.

## 1. Convert USDC into ALGO

![Three screens: Assets with the Trade button of ALGO, the Convert screen, and the receipt](images/binance-2026-12-convert.png)

1. In the bottom bar, tap **Assets**. Find **ALGO** and tap **Trade** on its row (1).
   - If the app offers a choice, pick **Convert**. This step was not captured.
2. On **Convert**, check that **Instant** is selected (2).
3. **From** must say **USDC** (3). Type the amount there.
4. **To** must say **ALGO** (4). The number beside it is about what you will receive.
5. Tap the yellow **Preview Order** (5). Nothing has been bought yet.
6. Read the final amount of ALGO, then confirm. This screen was not captured. If the quote runs out, refresh it and read the number again.
7. The receipt says **Completed**. Take a screenshot: the trade book needs the exact ALGO amount (6), the price (7) and the date.

**What happened:** 7.30 USDC became 62.26658017 ALGO. The Convert screen had shown 62.10651183. The receipt shows a fee of 0.00, because Convert's cost is inside its price: 0.117238 USDC per ALGO, when Assets showed 0.1164 in the same minute.

The USDC came out of **Funding** and the ALGO went into **Spot**. That is normal, and **Overview** shows both.

## 2. The stock screen

![The stock screen with nine numbered places](images/binance-2026-12-stock-screen.png)

| Number | What it is |
|---|---|
| 1 | **Trade**, in the middle of the bottom bar |
| 2 | **Stocks**, in the top row |
| 3 | The stock's name. Tap it to change to another stock |
| 4 | **Buy** or **Sell** |
| 5 | **Limit** or **Market**. Check it every time |
| 6 | The amount |
| 7 | **Preview**. It shows the order before anything happens |
| 8 | **Open Orders**: the orders still waiting |
| 9 | **Cancel**, for one waiting order |

The market must be open: look for **Mkt Open** under the name. On this date, regular hours were 11:30 to 18:00 in Córdoba and Paramaribo.

### Limit or Market

- **Market** means "now, at the current price".
- **Limit** means "only at this price or better". It waits, and until it fills you own nothing new.

**The trap: the box goes back to Limit.** It was back on Limit nearly every time the stock screen was opened again that day. Check it after choosing the stock and Buy or Sell, just before you type the amount.

![Three versions of the box: Limit Buy asks for shares, Market Buy asks for USDC, Market Sell asks for shares](images/binance-2026-12-limit-and-market.png)

| Order | The box asks for |
|---|---|
| Limit Buy (A) | **Shares** (B) |
| **Market Buy (C)** | **Total in USDC** (D) |
| Market Sell (E) | **Shares** (F) |

### Buy at Market

1. Bottom bar **Trade**, top row **Stocks**.
2. Tap the name and choose the stock.
3. Tap **Buy**. It turns green.
4. Tap **Limit** and choose **Market**. The Limit Price line disappears.
5. In **Total**, type the USDC to spend. The minimum shown was 5,17.
6. Tap **Preview**. The top must say **Market Buy**. Check the shares and the total cost.
7. Tap the button at the bottom with the stock's name. To stop instead, tap the **X** at the top left.

### Sell everything at Market

1. On the same screen, tap **Sell**. It turns red.
2. Tap **Limit** and choose **Market**.
3. Read **Max Sell**. That is all you own.
4. Tap **Shares**, then **100 %** above the keyboard. Check that it equals Max Sell to the last digit, or a crumb stays behind. Tap **Done**.
5. Tap **Preview**. The top must say **Market Sell**. Check **Total Receive**, which is after the fee.
6. Tap the red button at the bottom with the stock's name.

**Fee:** 0.17 USD for each of these small orders. **Preview** shows it as Est. Fees.

**When can you use the money?** The preview gave the next day, 31 December at 16:00, as the settlement date. Even so, the USDC could be spent on another stock within minutes, and on ALGO the same afternoon. Albert reported no warning. Withdrawing it before settlement was not tested.

## 3. Waiting orders

**Shortest way:** bottom bar **Trade**, top row **Stocks**, then look **below the Preview button**.

- **Open Orders (0):** nothing is waiting.
- **Open Orders (1) or more:** each order shows how much is filled. **0%** and **0 / 1,05** mean nothing has been bought yet.
- **To cancel:** tap **Cancel** on the right of that order and confirm. The number should drop.

After a Limit order leaves the list, look at **Max Sell**. If it grew, the order was filled. If it did not, the order was cancelled or expired.

### The longer way, and its wrong turn

![Three screens: the Select History menu, the right page called My Trades, and the wrong page called Assets](images/binance-2026-12-histories.png)

1. In **Assets**, tap the page with a small clock, at the top right (1).
2. Tap **My Trades** (2).
3. It opens on **Spot**, which is crypto. Tap the title **My Trades** (3) and choose **Stocks**.

**Wrong turn: Assets (X).** That history lists deposits, conversions and transfers, never waiting orders. If the title says **Assets, Overall**, tap the arrow at the top left until the bottom bar comes back, then use the shortest way.

## 4. Clear a small position

Binance refused to sell a whole position worth 2.66 USD: "Order amount is below the minimum." Market and Limit have the same limit.

![The preview of a 2.66 USD sale with the message Order amount is below the minimum](images/binance-2026-12-below-minimum.png)

**The minimum to sell was about 5.25 USD.** The app shows it in shares, as **Min** in the Shares box. Multiply it by the price to get dollars.

**The way out is to buy a little more, then sell everything:**

1. Check **Bid** and **Ask** first. The wider the gap, the more this costs.
2. Buy at Market for about **5,70 USDC**. The minimum to buy is 5,17, which leaves about 5.00 of stock after the fee. If you hold almost nothing, as with IBM, that is still below the 5.25 a sale needs.
3. Wait until **Max Sell** grows, and check that it is above the minimum.
4. Sell everything at Market.

**What it cost:**

| Stock | Held before | USDC before and after | Real cost |
|---|---|---|---|
| OKLO | 2.66 | 16.32 to 18.64 | about 0.34 |
| PSQL | 4.43 | 18.64 to 22.84 | about 0.23 |
| IBM | almost nothing | 22.84 to 22.50 | 0.34 |

The real cost is what was held, minus the USDC gained. It is two fees of 0.17, plus or minus any price movement. PSQL cost less because its Limit buy waited for 5.10 while sellers asked 5.31.

**Is it worth it?** For OKLO and PSQL, yes: they gave back 2.32 and 4.20 USDC. For IBM, no money came back: it cost 34 cents to remove a crumb from the list.

**To avoid this:** do not leave less than about 5.25 USD of a stock in Binance. Sell all of it, or keep more than that.

## 5. If something looks wrong

| What you see | What it means | What to do |
|---|---|---|
| "I bought, but my number did not change" | It was probably a Limit order, still waiting | Look at Open Orders below Preview |
| "Order amount is below the minimum" | Less than about 5.25 USD of stock | [Section 4](#4-clear-a-small-position) |
| The box asks for USDC, not shares | You are on Market Buy | Type dollars |
| **Limit Price** is on the screen | You are on Limit | Tap **Limit**, choose **Market** |
| The title says **Assets, Overall** | Wrong history | Arrow back, then **Trade**, **Stocks** |
| **US Stocks** is missing from Assets | You no longer hold any stock | Use **Trade**, **Stocks** |
| A sale asks for more than you have | Max Sell has not updated, or an order is holding the shares | Wait a few seconds, then check Open Orders |

## Not tested yet

- **Harvesting ALGO** (ALGO into USDC, USDT or US dollars). It should be the same Convert screen with **From** and **To** swapped. Write the steps here at the first harvest.
- **A slot of 0.75 USD through Convert.** Binance's page gives a [minimum of 0.01 USDC](https://www.binance.com/en/convert/USDC/ALGO) (checked 29 December 2026), but the smallest amount used here was 7.30.
- **Android and the website.** Their menus are different.

## Related

- [HANDOFF-2026-12.md](../../HANDOFF-2026-12.md): the January plan, and what each app is for.
- [Harvest rule](../protocols/harvest-ladder.md): how much to take, before you open the app.
- [Catch-up process](../protocols/catch-up-process.md): how many units a slot owes.
- [Trade book](../no-sql/the_porketo_db/README.md): where the receipt goes.
