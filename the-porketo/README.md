# Trading

> ## ⚠️ MANDATORY FIRST READ — every agent and the operator
>
> **Before recommending, scoring or executing any BUY or HARVEST, read [`DECISIONS/strategy/2026-10-16-buy-and-harvest-decision-criteria.md`](DECISIONS/strategy/2026-10-16-buy-and-harvest-decision-criteria.md).** It is the single source of truth for decision criteria. It binds ChatGPT, Claude, Grok, Gemini, any other model, and the human operator alike.
>
> - **BUY** → look at the **market**: the dip from the recent swing high (last ~2 months) **and** the news, always both together.
> - **HARVEST** → look at **your own lot**: current lot value vs its anchor (what was paid, then what is left after each harvest).
>
> Never mix the two yardsticks. Measuring a buy-side dip against a lot's anchor is the error that created this rule (2026-10-16, NVDAB).

> **New here, or taking over from another model?** Read [HANDOFF-2026-12.md](../HANDOFF-2026-12.md) first.

> ## 📌 CURRENT PLAN, January 2027
>
> Six assets, self-funding, two slots a day at 11:30 and 23:30 Paramaribo, 0.75 USD each (3 units; [1 unit = 0.25 USD = π/4](protocols/pi-radian-monetary-unit.md) from 1 January). Split approved on 29 December, six assets since 30 December. Read [`DECISIONS/strategy/2026-12-29-january-2027-portfolio.md`](DECISIONS/strategy/2026-12-29-january-2027-portfolio.md) first. It replaces the slot routine below for January.

> ## ⏱ CHECKPOINT ROUTINE — every slot
>
> Slot status is one number: **balance = 3 × slots due − units invested**. A calculator and the calendar are enough.
> At every slot, run the [six voices daily protocol](protocols/six-voices-daily.md) (from 1 January 2027).
> Follow [`protocols/catch-up-process.md`](protocols/catch-up-process.md): time → latest move → harvest → invest → log the slot.
> When ahead, follow [`protocols/ahead-wait-process.md`](protocols/ahead-wait-process.md).
> To size a catch-up batch with any AI, paste [`AI/prompts/catch-up-investment-batch.md`](AI/prompts/catch-up-investment-batch.md). The owed number is **units** (× 0.25 = USD from 1 January 2027; × 0.75 before), never dollars.
> Prices come live from each app. The Google Sheet of 2026 is historical evidence only.

A model-independent trading research, knowledge, experimentation, and decision system.

## Core Principle

> The knowledge belongs to the project, not to the model.

Markdown is the durable knowledge layer.

Obsidian is the human-facing knowledge interface.

Git provides history and reversibility.

AI systems are interchangeable collaborators.

## Repository Structure

- AI/ - AI collaboration and handoff material
- MARKET/ - Market knowledge and observations
- RESEARCH/ - Research
- STRATEGIES/ - Trading and investment strategies
- WATCHLISTS/ - Active areas of interest
- THESIS/ - Investment and market theses
- RISK/ - Risk management
- PORTFOLIO/ - Portfolio structure and reviews
- TRADING/ - Trade planning and execution
- JOURNAL/ - Trading journal
- BACKTESTS/ - Backtesting
- EXPERIMENTS/ - Hypothesis-driven experiments
- DATA/ - Data
- EVIDENCE/ - Evidence supporting conclusions
- INSIGHTS/ - Durable insights and lessons
- DECISIONS/ - Important decisions and their reasoning
- SPECS/ - Specifications
- REFERENCES/ - External references
- CONVERSATIONS/ - AI conversation archive
- REPORTS/ - Periodic reports
- OPS/ - Operational tooling
- ARCHIVE/ - Historical material

## Harvest Calculator Tooling

The repository now includes a small cross-language harvest-calculation scaffold:

```text
src/
├── python/        # Python package + CLI
├── clojure/       # Clojure REPL/project
└── kotlin/        # Wear OS calculator scaffold
```

The Python and Clojure implementations share the same 50% harvest rule documented in the strategy decision. The Kotlin module provides a calculator-style Wear OS UI with:

- asset/currency selector,
- current-price input,
- position input,
- material-anchor input,
- calculation result,
- Binance Convert destination.

The Wear OS UI is deliberately a **pre-trade calculator**, not an execution client. It does not authenticate with Binance or place orders.

See `TRADING/harvest-cli.md` and `src/kotlin/README.md`.

## Porketo Kotlin API

The Ktor API and its loopback-only VPS deployment live in
[`no-sql/kotlin-service/`](no-sql/kotlin-service/). Deployment instructions,
service lifecycle, Atlas configuration, and rollback notes are in that
directory's `README.md` and `deploy/README.md`.

## Crisis Harvest

The project has a formal crisis-harvest specification for anti-stagnation operation.

When the final-harvest-day condition activates, the candidate is selected at the **strategy-lot level** by the smallest **absolute USD/USDC-equivalent gap** to that lot's harvest threshold among lots that have not reached the threshold.

The crisis movement liberates **90% of the selected lot's material anchor**, leaving 10% of that anchor invested. It does not sell 90% of the aggregate wallet balance and does not merge strategy lots.

The actionable notification must identify the exact lot, calculate the native asset quantity for Binance's FROM field from the notification snapshot, and use the Binance-ready move format. If the available position at execution is smaller than the specified quantity, the remaining position is sold rather than canceling the crisis movement.

See SPECS/CRISIS_HARVEST_MECHANICS.md for the full mechanics and worked TAO example.

## Important Rule

Conversations are source material.

Extract durable knowledge from conversations rather than automatically treating conversations as the knowledge base.
