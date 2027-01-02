# Couples: who covers what

**How the experts work:** [Six voices: the daily protocol](../../protocols/six-voices-daily.md). **Read it before your first turn.** In one line: at every slot all six couples speak, then the asset holder picks.

This page only keeps the list of couples. The couple is the job; the model is only who does it today.

## Who to ask

| Ask about | Couple | First ask | If absent, ask | Notes |
|---|---|---|---|---|
| **Algorand** (ALGO), Zcash (ZEC) | 1 | Meta | Kimi, back on 25 January | not in the repository yet |
| **Anthropic** (ANT), IBM | 2 | Qwen | nobody yet | [urgent task: focus on IBM](qwen-focus-on-ibm-urgent.md) |
| **IonQ** (IONQ), D-Wave (QBTS) | 3 | ChatGPT | nobody yet | [ChatGPT](2026-12-30-chatgpt-ionq-qbts.md) |
| **First Solar** (FSLR), Rigetti (RGTI) | 4 | Grok | Microsoft Copilot, also at weekends | [Grok](../../../AI/grok-2026-12-31-picks.md) |
| **Solana** (SOL), Oklo (OKLO) | 5 | Claude | ChatGPT | [Claude](2026-12-31-claude-sol-oklo.md) |
| **Jinko** (JKS), PAX Gold (PAXG) | 6 | Mistral | DeepSeek, who takes the turns until 3 January, 20:00 | [Mistral](2026-12-31-mistral-jks-paxg.md), [DeepSeek's task on gold](deepseek-focus-on-pax-gold.md) |

The held asset is in **bold**; the other one is the outsider. Apps of the held assets: Binance for ALGO, Robinhood for SOL, Lemon for the other four.

| Ask about something else | First ask | If absent, ask |
|---|---|---|
| This repository and the rules | Claude | ChatGPT |
| Booking a trade, the [decision log](../../JOURNAL/2027-01-six-voices-log.md) | **any teammate with write access** | pass the [trade message](../../no-sql/the_porketo_db/trade-message/README.md) to one who has it |
| Backtests and the harvest calculators | Claude | nobody yet |
| Screens and design (UX, UI, Figma) | Grok | nobody yet |
| History: the day of the Anthropic IPO and the Take-Two trade | the asset holder | nobody yet |

**One seat, one voice.** Teammates share a couple, but a couple gives one order per slot, never two. *Suggestion for when both are active:* they alternate, and the one off duty may challenge the order in one sentence. A closed market is no reason to skip a stock: [schedule it, or buy the wrapped form](../../DECISIONS/strategy/2027-01-02-wrapped-assets.md). Check the [dated events](../../RESEARCH/events/2027-01-dated-events.md) too.

An outsider must not be one of the six holdings, nor another couple's outsider. Taken: ZEC, IBM, QBTS, RGTI, OKLO, PAXG. A named outsider may be bought, as an exception to "only the six assets" in the January plan. No other asset may.

## Written record of a turn

The spoken voice is short. The couple's file can keep the longer version:

```text
COUPLE __ · slot __ of 62 · date and Paramaribo time
NEWS held: one or two facts, each with source and time
NEWS outsider: the same
PRICES: both, with source and time; fall from the 2-month high
DECISION: INVEST or HARVEST · asset · amount in dollars · app
CANCEL IF: the price or fee at which to stop
WRONG IF: what would prove this decision wrong, and by when
LAST TIME: was the previous decision right?
```

## Notes

- Claude is made by Anthropic, so Claude does not cover couple 2.
- The file for couple 3 ends in "retain" for IONQ and "reject" for QBTS. Its next turn must be an order.
- ZEC, IBM, QBTS, RGTI and OKLO were sold in the December clean-up; PAXG was not part of it. Buying one back opens a new lot; the old loss is not undone.
- A small order can fall under an app's minimum (0.50 USD on Robinhood, perhaps 1 USD on Lemon). Then borrow units from the next slot.
