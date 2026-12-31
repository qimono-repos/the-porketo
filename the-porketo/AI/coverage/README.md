# Couples: one expert for one holding and one outsider

**Asked for by Albert, 31 December 2026.** Written by Claude. The rules in section 2 and the takt in section 4 are Albert's. Suggestions by Claude are marked.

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

If the market of one asset is closed, order the other one. If both are closed, give the order for the next opening. If the app has no cash left and nothing can be harvested, name that blocker and give the order that would come first once cash is back.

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

## 4. The takt: six voices, one decider (Albert, 31 December 2026)

1. **Every slot, all six couples speak.** Each gives one order: invest or harvest.
2. **Albert listens to the six, then picks** one move or several, and has the last word.
3. **The limit is on Albert's picks, not on the voices:** 3 units (0.75 USD) of investment a slot, or 6 units (1.50 USD) a day over the two slots. The [balance](../../protocols/catch-up-process.md) keeps count. Harvests do not use the limit.
4. An order that is not picked is not a debt. It expires, and the couple speaks again at the next slot.
5. Each app spends only its own cash, so Albert's picks must also fit the app.

The "no hold" rule binds the experts. Albert may pick none.

### The voice (Claude's suggestion)

Albert often listens, so a voice is **at most 100 output tokens**, as counted in OpenCode (Albert chose tokens, 31 December 2026; the number 100 is Claude's suggestion). Only the visible answer counts, not the model's reasoning. Each model splits text differently, so the same sentence can cost a few tokens more or less:

```text
[Couple] · INVEST or HARVEST · asset · amount · app
Because: one reason, with price, source and time
Against: the strongest reason not to
Conviction: 1 to 5
```

**One order, no "if" (Albert, 31 December 2026).** Look up the live price first, decide, then say only the result: "Invest 0.50 USDC in Solana" or "Harvest 0.50 dollars of Solana". Never both. Triggers stay in the couple's file. Always give the amount in dollars: "0.50 SOL" would be about 30 dollars.

Conviction 5 on every turn says nothing. Use the full scale. The longer format in section 3 is for the written record.

## 5. Known tensions

- The older ChatGPT file ends in "retain" for IONQ and "reject" for QBTS. Under rule 3 its next turn must be an order.
- Four of the outsiders (IBM, QBTS, RGTI, OKLO) and ZEC were sold in the December clean-up. Buying one back opens a new lot with its own anchor; the old loss is not undone.
- A small order can fall under an app's minimum (0.50 USD on Robinhood, perhaps 1 USD on Lemon). Then borrow units from the next slot.
- A limit per outsider is not decided. Claude suggests 3 USD each in January.
- Compare each month's result with a simple even split of the same money.
