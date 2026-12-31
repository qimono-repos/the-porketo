# ChatGPT coverage: IONQ and QBTS

**Assigned:** 2026-12-30  
**Owner:** ChatGPT  
**Held position:** IonQ (IONQ), Lemon  
**Outside candidate:** D-Wave Quantum (QBTS), not in the January six

> **Note, 31 December 2026:** the harvest rule changed after this file was written. It is now 150% of the gain with a moving anchor ([harvest protocol](../../protocols/harvest-ladder.md)). The harvest figures below use the old half.

## Mandate

ChatGPT is the vocal decision-maker for these two coverage names. It must produce an explicit decision, evidence, and next action: invest, harvest, retain with a measurable trigger, admit to the portfolio, or reject. "Hold" and unexplained "do nothing" are not acceptable conclusions. ChatGPT researches and recommends; it does not place trades or alter execution records.

All decisions remain subordinate to:
- `DECISIONS/strategy/2026-10-16-buy-and-harvest-decision-criteria.md`
- `DECISIONS/strategy/2026-12-29-january-2027-portfolio.md`
- Actual execution evidence in MongoDB and venue receipts.

## IONQ: initial position decision

**Decision: retain the existing position, do not add fresh capital at this checkpoint, and prepare a minimum-aware harvest on the old lot.**

Evidence available at the checkpoint:
- The January portfolio records approximately USD 79.29 of IONQ, around 27.6% of the total portfolio.
- MongoDB `EVT-0013` records the old Lemon lot anchor as USD 4.23. Its unit count is unknown in the opening record.
- MongoDB `EVT-0064` records the new lot as 2.196483516 shares, bought at USD 34.13, with USD 75.33 debited including the fee. Its anchor is USD 75.33.
- The 30 December regular close was USD 33.92. At that close the new lot's indicative value is about USD 74.50, below its USD 75.33 anchor. This is a calculation from the recorded quantity and the published close, not an execution quote.
- Subtracting that indicative new-lot value from the handoff's USD 79.29 total position snapshot implies roughly USD 4.80 for the old lot. Compared with its USD 4.23 anchor, that suggests a gain of about USD 0.56, but the residual is approximate because the total-position snapshot and close are not perfectly time-aligned.
- Half of that indicative gain is about USD 0.28, rounded down under the π harvest ladder to USD 0.25. Lemon's documented stock minimum is about USD 1, so this indicative harvest is not presently executable.
- IonQ's 3Q26 release reported USD 173.8m revenue, up 336% year over year, raised FY2026 revenue guidance to USD 505–515m, and reported USD 1.7bn cash and investments at 30 September, or USD 3.7bn pro forma for the October equity offering. The quarter's adjusted EBITDA loss was USD 133.6m. The revenue includes acquired SkyWater operations, so headline growth should not be read as organic quantum-computing growth.
- IonQ closed at USD 33.92 on 30 December, up 5.83% that day, after the S&P MidCap 400 inclusion announcement. This creates a near-term index-flow catalyst, but not proof of durable demand.

**Next action:** at the next Lemon review, recover the old lot's exact units or a reliable current lot value from venue records. Recalculate from a live quote. The old lot becomes a harvest candidate when its formula produces at least the documented USD 1 Lemon minimum; the new lot remains unharvestable until its value exceeds USD 75.33. Reconsider fresh investment only after comparing the live two-month swing high plus current news and the portfolio concentration. Do not use the lot anchor as the buy-side dip reference.

## QBTS: initial outsider decision

**Decision: reject a January entry. Keep QBTS as a monitored outsider, not a seventh position.**

Reasons:
- The January portfolio decision explicitly limits the active universe to ANT, IONQ, ALGO, SOL, JKS and FSLR, and retains only one quantum company because of the budget. IONQ is that quantum position.
- QBTS was sold during the December clean-up. MongoDB `EVT-0006` records an opening anchor of USD 16.33; `EVT-0068` records the exit. The event notes do not contain a confirmed sale price or realised P&L, so the historical loss should not be recalculated from incomplete data.
- D-Wave's 3Q26 revenue was USD 4.5m, up 21% year over year. Nine-month bookings were USD 37.4m, up 611%, and remaining performance obligations were USD 38.3m, up 1,221%. However, quarterly bookings fell 19% year over year, adjusted EBITDA loss rose to USD 37.7m, and cash plus marketable securities were USD 503.4m at 30 September.
- The NTT DOCOMO production deployment is a meaningful commercial proof point: D-Wave reported reductions in network signaling metrics from its optimization application. This is more substantial than a generic partnership headline.
- D-Wave's dual-platform strategy is differentiated: annealing for optimization today, plus a developing gate-model platform after its Quantum Circuits acquisition. The gate-model roadmap still needs independent technical and commercial validation.
- QBTS closed at USD 8.81 on 30 December, about 60% below its reported 52-week high of USD 22.00. A large drawdown alone is not a buy signal; the canonical buy rule requires the live two-month swing-high calculation and news together.

**Next action:** maintain an active outsider dossier. Re-open the admission decision only after the January six-asset mandate is explicitly changed, and after checking the next reported results for production-derived revenue, bookings conversion, cash burn, dilution and gate-model progress. Do not use a falling share price as the admission trigger.

## Source distinction

Project facts above come from the repository and MongoDB event records. Market facts are from company releases and market data available on 30 December 2026. Calculations are labelled as indicative where the underlying position snapshot is approximate. This note is a research and decision record, not an execution receipt.
