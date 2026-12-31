# Rig

**Rig** is short for Esperanto **rigardi**, “to glance” or “to look at”. The name is deliberately compact for a wrist-sized app: a quick look at the Borso portfolio.

Rig is the wrist companion in the BORSO group. Its first screen is intentionally tiny: **Say hello to Qimono**.

## First screen

This is a bare ClojureDart + Flutter scaffold. The first screen is static. It has no portfolio data, MCP client, navigation, authentication, or device-specific behavior yet. Those will be added after the MongoDB model and the watch snapshot contract meet in the middle.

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

## Architecture boundary

The watch will communicate with a Borso MCP server. It will **not** connect directly to MongoDB. MongoDB remains behind the server boundary.

The current scaffold intentionally contains no guessed portfolio schema or snapshot model. Those will be defined from the live MongoDB inspection and then implemented on the device side.

## Upstream

ClojureDart Flutter Quick Start:
https://github.com/Tensegritics/ClojureDart/blob/main/doc/flutter-quick-start.md

## Licence

AGPL-3.0-or-later, in accordance with the BORSO group repository.
