# /// script
# requires-python = ">=3.11"
# dependencies = ["numpy==2.4.6"]
# ///
"""Run: uv run test_simulate.py"""
import numpy as np
from dataclasses import replace
import simulate as S

SMALL = S.Config(paths=2000)


def test_ladder_matches_the_protocol():
    # excess -> step, from protocols/harvest-ladder.md and Albert's Anthropic examples
    for excess, step in [(1.02, .45), (.41, 0), (.59, 0), (.60, .30), (1.66, .75), (6, 2.25), (9, 3.75), (40, 6), (0, 0)]:
        assert S.ladder(excess) == step, excess
    x = np.linspace(0, 50, 5001)
    assert (S.ladder(x) <= x / 2 + 1e-6).all()
    assert S.exact_half(6) == 3 and S.exact_half(9) == 4.5


def test_calendar():
    assert sum(S.is_open(d) for d in range(1, 32)) == 19


def test_no_moves_no_fees_keeps_the_money():
    c = replace(SMALL, lemon_fee=0, stock_fee=0, spread=(0,) * 6)
    r = S.simulate(c, np.ones((c.paths, S.SLOTS, 6)))
    assert abs(r["start"] - 303.34) < 1e-6
    assert np.allclose(r["final"], r["start"])


def test_fees_are_the_only_leak():
    r = S.simulate(SMALL, np.ones((SMALL.paths, S.SLOTS, 6)))
    assert np.allclose(r["final"], r["start"] - r["fees"])


def test_prices_have_no_built_in_gain_and_the_right_swings():
    c = replace(SMALL, paths=20000)
    end = S.price_steps(c).prod(1)
    assert np.allclose(end.mean(0), 1, atol=.02)
    moves = np.where(S.STOCK, 19, 31)
    want = np.array([S.CAL["vol"][a] for a in S.ASSETS]) * np.sqrt(moves)
    assert np.allclose(np.log(end).std(0), want, rtol=.04)


def test_slots_and_cash_limits():
    r = S.simulate(SMALL)
    units = r["spent"].sum(1) / S.UNIT + r["pending"].sum(1)
    assert np.allclose(units, 62)
    assert (r["cash"] > -1e-6).all() and (r["units"] > -1e-9).all()


def test_leaving_an_asset_out_keeps_the_total():
    r = S.simulate(replace(SMALL, without=("RON",)))
    assert abs(r["start"] - 303.34) < 1e-6
    assert (r["units"][:, 6] == 0).all() and (r["spent"][:, 5] == 0).all()
    assert np.allclose(r["spent"].sum(1) / S.UNIT + r["pending"].sum(1), 62)


def test_harvest_never_leaves_a_lot_below_its_anchor():
    g = np.ones((SMALL.paths, S.SLOTS, 6)); g[:, 6] = 1.2      # one jump on 4 January
    r = S.simulate(replace(SMALL, slots=False), g)
    v = r["units"] * r["price"][:, S.P_ASSET, None]
    assert (v[:, 0, 0] >= 80 - 1e-6).all() and r["harvested"][0, 0] > 8


if __name__ == "__main__":
    for k, f in list(globals().items()):
        if k.startswith("test_"):
            f(); print("ok", k)
