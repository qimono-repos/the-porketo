# Couples: one expert for one holding and one outsider

**Asked for by Albert, 31 December 2026.** Written by Claude. The rules in section 2 are Albert's. Section 4, the takt, is a proposal and waits for Albert's yes.

This page is written for any language model. The couple is the job; the model is only who does it today. If a model leaves, the next one takes over the couple by reading this page and the couple's file.

## 1. Who covers what

| Couple | Held asset | Outsider | App of the held asset | Expert now | File |
|---|---|---|---|---|---|
| 1 | Algorand (ALGO) | Zcash (ZEC) | Binance | Kimi (Moonshot) and Meta AI (Meta), shared seat | not in the repository yet |
| 2 | Anthropic (ANT) | IBM (IBM) | Lemon | Qwen (Alibaba) | not in the repository yet |
| 3 | IonQ (IONQ) | D-Wave (QBTS) | Lemon | ChatGPT (OpenCode) | [file](2026-12-30-chatgpt-ionq-qbts.md) |
| 4 | First Solar (FSLR) | Rigetti (RGTI) | Lemon | Grok (SpaceX) | [file](../../../AI/grok-2026-12-31-picks.md) |
| 5 | Solana (SOL) | Oklo (OKLO) | Robinhood | Claude (Anthropic) | [file](2026-12-31-claude-sol-oklo.md) |
| 6 | Jinko (JKS), the only holding left | open | Lemon | Mistral, to confirm | open |

**Shared seat, 31 December 2026 (Albert):** Kimi and Meta share couple 1. Kimi is not out; it has no tokens until 25 January 2027, so Meta takes the turns until Kimi is back. The seat still gives one order per turn, never two. *Claude's suggestion for when both are active:* they alternate turns, and the one off duty may challenge the order in one sentence.

An outsider must not be one of the six holdings, nor another couple's outsider. Taken: ZEC, IBM, QBTS, RGTI, OKLO.

## 2. The rules (Albert)

1. Each expert knows two assets: one that is held and one outsider.
2. The expert speaks up. Every turn brings news about both, then **one** decision: invest in one of the two, or harvest one of the two.
3. **Hold, wait or do nothing is a fatal error (paralysis).**
4. An outsider can only be invested in at first. It can be harvested once it is held.
5. Albert makes every trade by hand. The expert recommends.

An outsider bought under rule 2 is an exception to "only the six assets" in the January plan. No other asset is.

## 3. How to decide without breaking the older rules

Go down this list and stop at the first line that is possible:

1. **Harvest the held asset**, if a lot is above its anchor and the [harvest formula](../../protocols/harvest-ladder.md) gives at least the app's minimum.
2. **Harvest the outsider**, if it is held and passes the same test.
3. **Invest in one of the two.** Pick the better score in the [buy criteria](../../DECISIONS/strategy/2026-10-16-buy-and-harvest-decision-criteria.md): market dip and news, never the lot anchor.

Never harvest at or below the anchor just to avoid holding. In that case, invest.

If the market is closed, give the order for the next opening, with its price limit. If the app has no cash left and nothing can be harvested, name that blocker and pass the turn to the next couple. That is a handover, not a hold.

### What a turn looks like

```text
COUPLE __ · slot __ of 62 · date and Paramaribo time
NEWS held: one or two facts, each with source and time
NEWS outsider: the same
PRICES: both, with source and time; dip from the 2-month high
DECISION: INVEST or HARVEST · asset · amount to type · app
WHY: one or two sentences
CANCEL IF: the price or fee at which Albert should stop
WRONG IF: what would prove this decision wrong, and by when
LAST TIME: was the previous decision right?
```

### Taking over a couple

Prompt to paste into the new model (fill in the brackets):

```text
You are taking over couple [number] in my small trading project, THE-PORKETO. I am Albert.
You replace [old model]. Your two assets: [held asset] (held) and [outsider] (outsider).
Read first: https://raw.githubusercontent.com/qimono-repos/the-porketo/trunk/HANDOFF-2026-12.md
and https://raw.githubusercontent.com/qimono-repos/the-porketo/trunk/the-porketo/AI/coverage/README.md
If you cannot open them, say so and I will paste them. Never answer from memory or guess a number.
Every turn: news on both, then ONE order, invest or harvest, in the format on that page.
Hold or wait is not allowed. Never harvest at or below the anchor: invest instead.
I make every trade by hand. British English, short plain sentences. Take your first turn now.
```


1. Read the [handoff](../../../HANDOFF-2026-12.md), this page and the couple's file.
2. Check positions against receipts and the trade book. Never trust a model's memory.
3. Change "Expert now" in section 1. The couple, its lots and its record stay.
4. Take the next turn. There is no pause for a handover.

A model that covers its own maker or owner says so every turn. Claude is made by Anthropic, so Claude does not cover couple 2.

## 4. The takt (proposal, waiting for Albert)

**The problem:** six experts who all order at every slot would ask for six orders, and a slot has 0.75 USD. The whole reserve is 49.99 USD.

**The proposal: one couple on duty at each slot.** Every expert may be asked for news at any time, but only the couple on duty orders an investment. Harvests are checked for all holdings at every slot, as now.

- **Stock mornings** (11:30 on days when US markets are open, 19 in January): ANT, IONQ, FSLR, JKS, in that order, then again.
- **All other slots** (nights, weekends, 1 and 18 January, 43 in all): SOL, ALGO, in turn.
- An outsider trades on its couple's turn. If its market is closed then, that couple swaps with the next couple whose turn fits.

| Day | 11:30 | 23:30 | | Day | 11:30 | 23:30 |
|---|---|---|---|---|---|---|
| 1 | SOL | ALGO | | 17 | SOL | ALGO |
| 2 | SOL | ALGO | | 18 | SOL | ALGO |
| 3 | SOL | ALGO | | 19 | FSLR | SOL |
| 4 | ANT | SOL | | 20 | JKS | ALGO |
| 5 | IONQ | ALGO | | 21 | ANT | SOL |
| 6 | FSLR | SOL | | 22 | IONQ | ALGO |
| 7 | JKS | ALGO | | 23 | SOL | ALGO |
| 8 | ANT | SOL | | 24 | SOL | ALGO |
| 9 | ALGO | SOL | | 25 | FSLR | SOL |
| 10 | ALGO | SOL | | 26 | JKS | ALGO |
| 11 | IONQ | ALGO | | 27 | ANT | SOL |
| 12 | FSLR | SOL | | 28 | IONQ | ALGO |
| 13 | JKS | ALGO | | 29 | FSLR | SOL |
| 14 | ANT | SOL | | 30 | ALGO | SOL |
| 15 | IONQ | ALGO | | 31 | ALGO | SOL |
| 16 | SOL | ALGO | | | | |

Turns: SOL 22, ALGO 21, ANT 5, IONQ 5, FSLR 5, JKS 4.

**Size of an order.** At 0.75 each, SOL would need 16.50 and Robinhood has 14.16; ALGO would need 15.75 and Binance has 10.20. So the proposal is:

- Crypto turn: 2 units (0.50 USD). 43 turns = 86 units.
- Stock turn: 5 units (1.25 USD), above the 1 USD that Lemon may need. 19 turns = 95 units.
- Together 181 of the 186 units of the month. The [balance](../../protocols/catch-up-process.md) carries the other 5.
- Binance still falls about 0.30 short by the end of the month (21 x 0.50 = 10.50), so one ALGO harvest or one smaller order is needed.

**Limit per outsider (proposal):** at most 3 USD in January, the figure already suggested for Oklo.

## 5. Known tensions

- The older ChatGPT file ends in "retain" for IONQ and "reject" for QBTS. Under rule 3 its next turn must be an order.
- Four of the outsiders (IBM, QBTS, RGTI, OKLO) and ZEC were sold in the December clean-up. Buying one back opens a new lot with its own anchor; the old loss is not undone.
- A rule that forbids waiting raises the number of orders, so fees matter more. Compare each month's result with a simple even split of the same money.
