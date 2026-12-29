# AGENTS.md: BORSO

**Trading work:** start with [HANDOFF-2026-12.md](HANDOFF-2026-12.md), the current state and next moves.

BORSO is a group monorepo of Qimono (TM). Finance at Qimono (TM): the trading lab, the book, and the apps around it.

| Folder | Member | What it is |
|---|---|---|
| `the-porketo/` | THE-PORKETO | trading, investment and financial automation laboratory |
| `QimonoPortfolio/` | QimonoPortfolio | native SwiftUI iPad app for the trading book |
| `porketo76qimono76/` | porketo76qimono76 | watchlist dashboard built with Grok App Builder |

Each member folder has its own `AGENTS.md` for local rules (how to build, test
and run it). Read the root file first, then the member's.

## Qimono (TM) rules

This repository follows [FUNDAMENTO](https://github.com/qimono-repos/fundamento),
the policies of Qimono (TM). Read its `AGENTS.md` first.
If the human says "TS" or "troubleshooting", follow policy P10 at once.
Project knowledge: [wiki/index.md](wiki/index.md).
Work is tracked in Linear, team QIM, initiative BORSO (policy P13).

## Rules for this monorepo

1. **Work inside one member folder** unless the task is about the group.
2. **CI:** GitHub only runs workflows in the root `.github/workflows/`. A
   member's own `.github/` folder is inert; move a workflow to the root, with a
   `paths:` filter, before relying on it.
3. **No submodules, no subtrees.** A new member arrives with its history merged
   into a folder (`git filter-repo --to-subdirectory-filter`).
4. **Wiki:** group knowledge goes in the root `wiki/`; member knowledge goes in
   the member's `wiki/`.
