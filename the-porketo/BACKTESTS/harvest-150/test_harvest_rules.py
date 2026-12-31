#!/usr/bin/env -S uv run --script
# /// script
# requires-python = ">=3.11"
# dependencies = ["numpy==2.4.6"]
# ///
# SPDX-License-Identifier: AGPL-3.0-or-later
"""Tests: uv run test_harvest_rules.py"""
from harvest_rules import harvest, new_anchor, replay, round_down

# The worked example: anchor 80, worth 89.
h = harvest(89, 80)
assert h == 13.5 and new_anchor(89, h, 80) == 75.5
# No gain, no harvest. The same price never harvests twice.
assert harvest(80, 80) == harvest(78, 80) == 0
assert harvest(75.5, 75.5) == 0
# Rounding goes down to an easy angle: 1.5 x 0.7 = 1.05 becomes 1.
assert round_down(1.05) == 1 and abs(round_down(4.69) - (4 + 2/3)) < 1e-9
# A price that triples would sell everything; the safety line keeps half.
assert harvest(300, 100, most=1.0) == 300 and harvest(300, 100) == 150
# In 10% steps the position shrinks by 5% a step and stays above zero.
up = [100 * 1.1 ** i for i in range(1, 30)]
r = replay(up, 1.5, "left", minimum=0, fee=0, bought_at=100)
assert 0 < r["left"] < 100 and abs(replay(up[:1], 1.5, "left", minimum=0, fee=0, bought_at=100)["left"] - 95) < 0.01
# The two mistaken anchors sell 98% or more of the position in 30 days, while the price stands still.
for how in ("minus", "cost"):
    assert replay([110] * 30, 1.5, how, minimum=0, fee=0, bought_at=100)["left"] < 2
assert replay([110] * 30, 1.5, "left", minimum=0, fee=0, bought_at=100)["harvests"] == 1
print("all tests pass")
