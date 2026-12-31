# Wheels to Watch — Borso Watch Companion Specification

**Status:** Meeting specification, v0.1  
**Project:** Borso  
**Repository at time of writing:** `qimono-repos/the-porketo`  
**Target path:** `specs/wheels-to-watch-specification.md`  
**Platforms:** Samsung Galaxy Watch first; Apple Watch second

## 1. Purpose

Build a very small watch companion for Borso. Its job is to let the user glance at portfolio information on the watch and move between a small number of chart views.

This is a financial dashboard, not a trading terminal. The watch experience should be minimal, legible, and focused on visualising financial data.

## 2. Product principles

- **Glance first:** the user should understand the displayed information with a brief look.
- **Charts and bare numbers:** prioritise a chart and its essential numeric labels; avoid explanatory prose and dashboard clutter.
- **Swipe to switch views:** horizontal swipe navigation changes the currently displayed chart.
- **No trading workflow:** the watch companion does not place, prepare, or confirm trades.
- **Keep the scope small:** do not add alerts, operational checklists, menus, or extra controls unless separately requested.

## 3. Initial screen

When the user opens the app, the first screen is a portfolio-distribution pie chart.

The reference concept supplied in the meeting uses:
- A central pie/donut-style visual showing the portfolio distribution.
- Holding and cash categories represented as individual slices.
- Bare numeric information, including asset/category, dollar value, and percentage.
- Platform attribution for where the assets or cash are held (for example Lemon, Binance, and Robinhood), where that information is part of the supplied design reference.

The first screen should preserve the information hierarchy of the reference screenshot while adapting it to the watch display. The chart remains the primary element; labels and numbers must remain readable at watch scale.

The screenshot is the visual source of truth for this first screen. Do not redesign it or invent additional data categories without review.

## 4. Navigation and interaction

- Opening the app displays the portfolio-distribution chart immediately.
- A horizontal swipe to the left or right switches to another chart view.
- The swipe gesture is the only user action defined in this meeting.
- No trading buttons, order controls, confirmation flows, menus, or other action buttons.
- The exact number, order, and content of the additional chart views are not yet specified. They must be defined from the user's next references or instructions, not guessed.

## 5. Platform sequence

1. **First:** Samsung Galaxy Watch companion.
2. **Next:** Apple Watch companion.

The product concept and chart semantics should remain consistent across both platforms. Platform-specific implementation details may differ to respect each watch operating system and screen constraints.

## 6. Data and presentation boundaries

- Display financial information supplied by Borso's portfolio data model.
- Preserve the distinction between asset/holding and platform attribution where shown in the reference.
- Do not invent balances, prices, percentages, timestamps, or holdings.
- The displayed figures must be derived from the same authoritative portfolio data used by Borso, rather than manually maintained watch-only values.
- Data freshness, offline behaviour, refresh cadence, and the precise watch-to-phone/backend data path remain technical decisions for a later design pass.

## 7. Explicit non-goals

The following are outside the scope agreed in this meeting:

- Buying, selling, swapping, or otherwise executing trades.
- Harvesting or investment decisions.
- Trade receipts, slot reminders, event-booking status, or operational task lists.
- Push alerts and warning panels.
- A miniature version of the full mobile dashboard.
- Additional chart pages invented before the user supplies their intended content.

## 8. Decisions captured

| Topic | Decision |
|---|---|
| Product | Minimal Borso watch companion |
| First platform | Samsung Galaxy Watch |
| Second platform | Apple Watch |
| App launch view | Portfolio-distribution pie chart |
| Visual style | Chart-led, bare numbers, glanceable |
| Navigation | Swipe horizontally between chart views |
| Available action | Switching chart views only |
| Trading actions | None |
| Additional chart pages | To be specified by the user |

## 9. Open technical questions

These questions are intentionally unresolved; this specification does not assume answers.

1. Which exact Galaxy Watch models and Wear OS versions are in scope?
2. Which exact Apple Watch models and watchOS versions are in scope?
3. What are the additional chart views, and in what order should swipes reveal them?
4. What is the minimum acceptable data freshness?
5. Should the watch read data through the phone companion, a Borso API, or another existing data path?
6. What should be shown when data is unavailable or stale?
7. What are the final chart dimensions, typography, contrast, and interaction details for each watch form factor?

## 10. Acceptance criteria for the first prototype

- Launching the app opens directly to the portfolio-distribution chart.
- The chart and its essential numeric labels are legible on the target Galaxy Watch.
- A horizontal swipe changes to a separate chart view when that view has been specified and implemented.
- No trade or other operational action is exposed.
- Displayed values come from Borso's authoritative portfolio data and are not fabricated.
- The prototype remains deliberately small and does not grow into a miniature phone dashboard.

---

**Meeting outcome:** The first deliverable is this product specification. Implementation architecture and the remaining chart pages are subsequent decisions.
