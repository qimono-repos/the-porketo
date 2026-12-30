# BORSO

> **Continuing the trading work? Start here:** [HANDOFF-2026-12.md](HANDOFF-2026-12.md), the end-of-December handoff for any language model or person. January calendar file: [porketo-january-2027.ics](the-porketo/calendar/porketo-january-2027.ics).

**Finance at Qimono (TM): the trading lab, the book, and the apps around it.**

> The artwork is on its way: [QIM-49](https://linear.app/qimono-workspace/issue/QIM-49) adds `assets/borso-mascots.png`.

The pig closes a deal, the beaver writes the trade into the iPad ledger, and the meerkat, standing on a stack of coins, spots a rising candle and points it out to the pig.

A BORSO group of Qimono (TM): one Linear initiative, one monorepo, one wiki.

- **Linear initiative:** [BORSO](https://linear.app/qimono-workspace/initiative/borso-0b934aa49e34)
- **Rules:** [FUNDAMENTO](https://github.com/qimono-repos/fundamento)

## What lives here

| Folder | Member | What it is | Mascot | Linear project |
|---|---|---|---|---|
| [`the-porketo/`](the-porketo/) | THE-PORKETO | trading, investment and financial automation laboratory | Pork | [THE-PORKETO](https://linear.app/qimono-workspace/project/the-porketo-83a449525af6) |
| [`QimonoPortfolio/`](QimonoPortfolio/) | QimonoPortfolio | native SwiftUI iPad app for the trading book | Beaver (proposed) | [THE-PORKETO](https://linear.app/qimono-workspace/project/the-porketo-83a449525af6) |
| [`porketo76qimono76/`](porketo76qimono76/) | porketo76qimono76 | watchlist dashboard built with Grok App Builder | Meerkat (proposed) | [THE-PORKETO](https://linear.app/qimono-workspace/project/the-porketo-83a449525af6) |

Each member keeps its own README, `AGENTS.md` and `wiki/` in its folder. Their
full Git history came along: `git log -- <folder>` shows it.

## The name

**BORSO** is Esperanto for *stock exchange*. Short, clean ASCII, and it
sounds like what it is in most European languages (Börse, bourse, borsa).

## The mascots

- **Pork** (THE-PORKETO): the matchmaker, in a suit and sunglasses.
- **Beaver** (QimonoPortfolio): keeps the ledger. Proposed on 2026-12-21; confirm it in STILo.
- **Meerkat** (porketo76qimono76): always on the lookout. Proposed on 2026-12-21; confirm it in STILo.

`porketo76qimono76` is a web app, which P8 (anti-web) does not allow as a product. It is kept here for its history and ideas; its next screen should be the iPad app next door.

## How this repository works

- **One monorepo per group.** No submodules, no subtrees: every member is a
  plain folder with its history merged in.
- **Agents start at** [AGENTS.md](AGENTS.md), then the [wiki](wiki/index.md).
- **Work is tracked in Linear**, never in a file (FUNDAMENTO P13). Put the
  issue key in the branch name (`qim-12-short-title`) and `Fixes QIM-12` in the
  pull request.
- **Anti-web** (FUNDAMENTO P8): every product here ships on a
  non-conventional screen, mobile first.

## Licence

Each member keeps the licence in its folder. New Qimono (TM) code and documents:
AGPL-3.0-or-later.
