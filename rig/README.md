# Rig

**Rig** is short for Esperanto **rigardi**, “to glance” or “to look at”. The name is deliberately compact for a wrist-sized app: a quick look at the Borso portfolio.

Rig is the wrist companion in the BORSO group. Its home screen says **Say hello to Qimono**.

## Swipe prototype

The scaffold now has a two-axis swipe shell:

- Home: Say hello to Qimono.
- Swipe right: Screen 2 right.
- Swipe left: Screen 2 left.
- Swipe up: Screen 2 up.
- Swipe down: Screen 2 down.

These are navigation placeholders for testing gesture recognition and page transitions. They contain no portfolio data or actions yet. The horizontal and vertical Flutter PageViews are nested on separate axes.

## Toolchain

- Clojure CLI tools (1.10.3.814 or newer)
- Flutter SDK (stable)
- Dart SDK (bundled with Flutter)
- Java 8 or newer

Initialize Flutter platform files from this directory:

    clj -M:cljd init

Start the ClojureDart Flutter watcher:

    clj -M:cljd flutter

Check connected targets with:

    flutter devices

Then select the Galaxy Watch 5 device using Flutter's -d DEVICE_ID option.

Generated Dart output is kept under lib/cljd-out/ and is not committed.

## Project layout

- deps.edn: pinned ClojureDart dependency and Flutter build alias.
- pubspec.yaml: Flutter package metadata.
- src/rig/main.cljd: ClojureDart application entry point.
- AGENTS.md: local development boundaries.
- docs/portfolio-snapshot-contract.md: draft GraphQL-first data contract.

## Architecture boundary

MongoDB remains the canonical event store. The Borso domain layer derives positions and valuations. GraphQL is the preferred API; the Borso MCP server is the watch-facing boundary and must reuse the same domain service.

The watch will not connect directly to MongoDB. The app-facing integration boundary is Borso MCP. No server endpoint or live market-price feed is claimed to exist yet.

## Upstream

ClojureDart Flutter Quick Start:
https://github.com/Tensegritics/ClojureDart/blob/main/doc/flutter-quick-start.md

## Licence

AGPL-3.0-or-later, in accordance with the BORSO group repository.
