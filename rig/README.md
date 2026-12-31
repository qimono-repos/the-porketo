# Rig

**Rig** is short for Esperanto **rigardi**, “to glance” or “to look at”. The name is deliberately compact for a wrist-sized app: a quick look at the Borso portfolio.

Rig is the wrist companion in the BORSO group. Its home screen says **Say hello to Qimono**.

## Borrowed foundation

Rig follows the working ClojureDart + Flutter setup proven in [qimono-repos/fidi/baza](https://github.com/qimono-repos/fidi/tree/trunk/baza):

- Same pinned ClojureDart commit and clj -M:cljd build alias.
- Same Flutter SDK baseline and Material dependencies.
- Same dark Material theme and black watch background.
- Same reactive f/widget + atom pattern for state-driven redraws.
- Same physical Wear OS workflow and live-reload approach documented in Fidi.

Rig keeps its own namespace, app identity, and portfolio-specific screens. It does not copy Baza's Iron Pair feature.

## Swipe prototype

The home screen responds to four swipe directions:

- Swipe right: **Screen 2 right**
- Swipe left: **Screen 2 left**
- Swipe up: **Screen 2 up**
- Swipe down: **Screen 2 down**

These are placeholders for testing gesture recognition on the watch. No portfolio data or actions are wired yet.

## Toolchain

Use the Qimono Android dev shell and physical-watch workflow documented in [Fidi's bootstrap guide](https://github.com/qimono-repos/fidi/blob/trunk/wiki/bootstrap-clojuredart.md).

From this directory:

    clj -M:cljd init
    clj -M:cljd flutter

Check the physical watch:

    flutter devices

Then select its device ID with Flutter's -d option. Keep the watcher attached to a terminal for live reload.

Generated Dart output is kept under lib/cljd-out/ and is not committed.

## Project layout

- deps.edn: pinned ClojureDart dependency and Flutter build alias.
- pubspec.yaml: Flutter package metadata, aligned with Fidi/Baza.
- src/rig/main.cljd: ClojureDart application entry point and swipe prototype.
- AGENTS.md: local development boundaries.
- docs/portfolio-snapshot-contract.md: draft GraphQL-first data contract.

## Architecture boundary

MongoDB remains the canonical event store. The Borso domain layer derives positions and valuations. GraphQL is the preferred API; the Borso MCP server is the watch-facing boundary and must reuse the same domain service.

The watch will not connect directly to MongoDB. No server endpoint or live market-price feed is claimed to exist yet.

## Upstream

ClojureDart Flutter Quick Start:
https://github.com/Tensegritics/ClojureDart/blob/main/doc/flutter-quick-start.md

## Licence

AGPL-3.0-or-later, in accordance with the BORSO group repository.
