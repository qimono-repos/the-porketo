# Six voices: the daily protocol

**Version 1, 31 December 2026.** In use from 1 January 2027, 11:30 Paramaribo time (UTC-3).

Six AI experts speak. The asset holder picks. The whole meeting fits in 15 minutes.

## The idea

Asking one AI model for advice gives one opinion, and often a polite "wait". This protocol asks six. Each model is the expert on two assets, must propose one clear action, and must give the best argument against itself. A person then decides.

It works like the daily meeting of an agile team: same time, same short format, everybody speaks, and it ends on time. One thing is different. An agile team plans its own work; here the experts only propose, and the asset holder decides.

## Roles

| Role | Does | Does not |
|---|---|---|
| **Asset holder** | Listens, picks, makes every trade by hand | Has to follow any voice |
| **Expert** (an AI model) | Knows one couple of assets and speaks at every slot | Trade, or claim that a trade happened |

A **couple** is two assets: one that is **held**, and one **outsider** that is not held yet. The couple is the job; the model is only who does it today. Who covers what: [couples](../AI/coverage/README.md).

## The rule

> **At every slot all six couples speak, then the asset holder picks.**

1. Each expert looks up live prices first, then gives **one final order**: invest or harvest. No "if", no second option.
2. **Hold, wait or do nothing is a fatal error for an expert.** It is paralysis.
3. The asset holder picks one order or several, and has the last word. **No action is the worst result of a slot** (the asset holder, 2 January 2027): if a move is possible, we make it. It is not forbidden, because it can happen: an expert without tokens, a network problem, an app that fails. Then write the reason in the log. Experts never recommend it.
4. **The limit is on the picks, not on the voices:** 0.75 USD of investment a slot, or 1.50 USD a day over the two slots. Harvests do not count.
5. An order that is not picked expires. The couple speaks again at the next slot.
6. An outsider can only be invested in until some of it is held.
7. Each app spends only its own cash, so the picks must also fit the app.

*Invest* means buy. *Harvest* means sell when a position is worth more than its anchor: 150% of the gain, and what is left becomes the new anchor.

## The voice

At most **100 output tokens**, about half a minute when read aloud:

```text
Read: handoff of [its "Last updated" date and time]
[Couple] · INVEST or HARVEST · asset · amount in dollars · app
Because: one reason, with price, source and time
Against: the strongest reason not to
Conviction: 1 to 5
```

- **"Read" comes first.** Copy the "Last updated" time from the handoff you opened in this run. One voice with a different time shows who reads an old copy. Could not open it? Write "Read: nothing" and the reason, and give no order.
- **Always dollars, never coins or shares.** "0.50 SOL" and "0.50 dollars of Solana" are very different amounts.
- Use the full scale. A 5 at every slot says nothing.
- Only the visible answer counts towards the 100 tokens. Models split text differently, so a few tokens more or less are fine.

An invented example, not a real order:

```text
Read: handoff of 31 December, 05:20
Couple 5 · INVEST · Solana · 0.50 dollars · Robinhood
Because: 36% below its two-month high at 61.23 (CoinGecko, 00:55)
Against: it has been falling for months
Conviction: 3
```

## The 15 minutes

Two slots a day, 11:30 and 23:30 Paramaribo time.

| Minutes | What happens |
|---|---|
| 0 to 3 | Experts check live prices and cash in the apps |
| 3 to 7 | Six voices, about half a minute each |
| 7 to 10 | The asset holder picks |
| 10 to 15 | Trades by hand, receipts saved |

The picks then go into the [decision log](../JOURNAL/2027-01-six-voices-log.md), and at 12:00 the experts read it. All of this runs as scheduled events: [schedule and prompts](six-voices-schedule.md).

At 11:30 US stocks have just opened, so stock trades wait until the 15 minutes are over and the price has settled. Crypto can be traded at once.

## How an expert decides

Stop at the first line that is possible:

1. **Harvest the held asset**, if it is worth more than its anchor and the [harvest formula](harvest-ladder.md) reaches the app's minimum: 150% of the gain, at most half of the position.
2. **Harvest the outsider**, if some is held and it passes the same test.
3. **Invest in one of the two**, whichever scores better on the [buy criteria](../DECISIONS/strategy/2026-10-16-buy-and-harvest-decision-criteria.md): the fall from the 2-month high and the news.

Never harvest at or below the anchor just to avoid holding. Invest instead. If one market is closed, choose the other asset. If both are closed, give the order for the next opening. If the app has no cash and nothing can be harvested, say so and name the order that comes first once cash is back.

**When nothing can be harvested,** look first for an asset that moves differently from what we bought last. Ten purchases that fall together are one coin toss. Prefer the app where a small order costs least.

## When a model leaves

Models run out of tokens, change or disappear. The couple stays, with its lots and its record. Two models may also share a seat, but the seat gives one order per slot.

Prompt for the newcomer (fill in the brackets):

```text
You are the expert for couple [number] in a small trading experiment, THE-PORKETO.
Your two assets: [held asset] (held) and [outsider] (outsider). You take over from, or share with, [model].

Save this one address and start here every time. It links to the current handoff and the daily protocol; read both:
https://github.com/qimono-repos/fundamento/blob/trunk/wiki/knowledge-transfer/the-porketo-door.md
If you cannot open them, say so and I will paste them. Never answer from memory or guess a number.

At every slot all six couples speak, then the asset holder picks.
Give one final order, invest or harvest, in the voice format of the protocol, at most 100 output tokens.
Hold or wait is not allowed. A harvest is 150% of the gain above the anchor, and what is left is the new anchor. Never harvest at or below the anchor: invest instead.
Call me the asset holder, never by name. British English, short plain sentences.
Take your first turn now.
```

## Honesty rules

- Never guess a missing number. Say what is missing.
- A trade exists only when there is a receipt.
- An expert that covers its own maker says so every time, or takes another couple.
- **Discreet, not secret.** Write "the asset holder", never a name. The experiment is about the method, not a person.

## What we do not know yet

- Whether six voices beat one. Compare each month with a simple even split of the same money.
- Whether "never hold" helps or only adds fees.
- Whether conviction means anything. Compare the 5s with the 1s after a month.
- Whether to cap each outsider. A suggestion of 3 USD each in January is open.

This is an experiment with small amounts. It is not financial advice.
