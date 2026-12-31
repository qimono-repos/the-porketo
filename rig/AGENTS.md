# AGENTS.md: RIG

Rig is the wrist companion in the BORSO group monorepo.

## Scope

- Keep the watch UI minimal, glanceable, and chart-led.
- Write application source in ClojureDart and render through Flutter.
- Never connect the watch directly to MongoDB. The app-facing integration boundary is Borso MCP.
- Do not invent portfolio fields, prices, or derived values. Use the verified MongoDB model and an agreed snapshot contract.
- Keep presentation separate from domain and data-access code as those layers are introduced.
- Do not add trading, order placement, or portfolio mutation to the watch.

## Build

See README.md for prerequisites and commands.
