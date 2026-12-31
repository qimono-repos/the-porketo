#!/usr/bin/env -S uv run --script
# /// script
# requires-python = ">=3.11"
# dependencies = ["numpy==2.4.6"]
# ///
# SPDX-License-Identifier: AGPL-3.0-or-later
"""Half of the gain with a fixed anchor, against 150% of the gain with a moving anchor.

Nothing here predicts prices or places orders. See README.md for the assumptions.
Example of the rule:        uv run harvest_rules.py rule 89 80
Simulated January:          uv run harvest_rules.py january [--paths 20000] [--seed 2027]
Replay of your own prices:  uv run harvest_rules.py replay prices.csv     (lines: date,close, oldest first)
Every possible start day:   uv run harvest_rules.py windows prices.csv --moves 21
"""
import argparse, csv, json, math
from datetime import date
from pathlib import Path
import numpy as np

EASY = np.array([0, 1/6, 1/4, 1/3, 1/2, 2/3, 3/4, 5/6])      # easy angles, as parts of a dollar


def round_down(x):
    """Whole dollars stay; the rest goes down to an easy angle."""
    whole = np.floor(np.asarray(x, float) + 1e-9)
    return whole + EASY[np.searchsorted(EASY, x - whole + 1e-9, side="right") - 1]


def harvest(worth, anchor, share=1.5, most=0.5):
    """USD to harvest from one position. share = part of the gain, most = largest part of the position."""
    gain = worth - anchor
    return 0.0 if gain <= 0 else float(round_down(min(share * gain, most * worth)))


def new_anchor(worth, taken, anchor, how="left"):
    """left: what is left (the proposal). fixed: never moves (rule of 2026).
    minus and cost are two plausible mistakes, kept here to show what they do."""
    if taken <= 0 or how == "fixed":
        return anchor
    return {"left": worth - taken, "minus": anchor - taken, "cost": anchor * (1 - taken / worth)}[how]


def replay(closes, share, how, usd=100.0, minimum=1.0, fee=0.005, bought_at=None, most=1.0):
    """One position, one move a day. Returns what is left, the cash and the number of harvests."""
    units, anchor, cash, times = usd / (bought_at or closes[0]), usd, 0.0, 0
    for price in closes:
        worth = units * price
        taken = min(harvest(worth, anchor, share, most), worth)
        if taken < minimum:
            continue
        anchor = new_anchor(worth, taken, anchor, how)
        units -= taken / price
        cash += taken * (1 - fee)
        times += 1
    left = units * closes[-1]
    return dict(units=round(units, 4), left=round(left, 2), cash=round(cash, 2), total=round(left + cash, 2), harvests=times)


def windows(closes, moves):
    """Buy 100 USD on every possible day and make one move a day. Rule now against the proposal."""
    pairs = [(replay(w, 0.5, "fixed"), replay(w, 1.5, "left", most=0.5), 100 * w[-1] / w[0])
             for w in (closes[i:i + moves + 1] for i in range(len(closes) - moves))]
    gap = [new["total"] - old["total"] for old, new, _ in pairs]
    apart = [d for d in gap if abs(d) > 0.005]
    mean = lambda xs: round(sum(xs) / len(xs), 2)
    return dict(starts=len(pairs), never_sold=mean([h for *_, h in pairs]),
                total=(mean([o["total"] for o, *_ in pairs]), mean([n["total"] for _, n, _ in pairs])),
                cash=(mean([o["cash"] for o, *_ in pairs]), mean([n["cash"] for _, n, _ in pairs])),
                proposal_ahead=sum(d > 0 for d in apart), different=len(apart),
                worst_gap=round(min(gap), 2), best_gap=round(max(gap), 2))


# ---- January 2027, simulated with the real opening positions

CAL = json.load(open(Path(__file__).parent / "calibration.json"))
ASSETS = CAL["assets"]                                          # ANT IONQ FSLR JKS SOL ALGO
STOCK = np.array([True] * 4 + [False] * 2)
APPS = ("Lemon", "Robinhood", "Binance")
APP = np.array([0, 0, 0, 0, 1, 2])
MINIMUM, FEE = np.array([1.0, 0.5, 0.0]), np.array([0.005, 0.0085, 0.008])
CASH = np.array([25.63, 14.16, 10.20])
# asset, worth on 30 or 31 December, anchor
LOTS = [(0, 79.01, 80.0), (1, 4.34, 4.23), (1, 74.95, 75.33), (2, 12.02, 12.94), (3, 12.03, 12.06),
        (4, 9.17, 8.91), (4, 8.43, 8.21), (4, 7.84, 7.64), (5, 22.99, 20.69), (5, 7.35, 7.30)]
SLOTS, SLOT_USD = 62, 0.75


def is_open(day):
    return date(2027, 1, day).weekday() < 5 and day not in (1, 18)


def price_steps(paths, drift, seed):
    """Growth per path, slot and asset. Stocks move only on open mornings. Fat tails (Student t, 5 df)."""
    rng = np.random.default_rng(seed)
    z = rng.standard_normal((paths, SLOTS, 6)) @ np.linalg.cholesky(np.array(CAL["corr"])).T
    z = np.clip(z / np.sqrt(rng.chisquare(5, (paths, SLOTS, 1)) / 3), -8, 8)
    vol = np.array([CAL["vol"][a] for a in ASSETS])
    x = z / np.sqrt(2) * vol
    stock = np.zeros((paths, SLOTS, 4))
    opens = [d for d in range(1, 32) if is_open(d)]
    for d in opens:
        s = 2 * (d - 1)
        stock[:, s] = (z[:, s, :4] + z[:, s - 1, :4]) / np.sqrt(2) * vol[:4]
    x[..., :4] = stock
    g = np.exp(x)
    g /= g.mean(0)                                              # no built-in gain or loss
    step = (1 + drift) ** (1 / np.where(STOCK, len(opens), SLOTS))
    for s in range(SLOTS):
        g[:, s] *= np.where(STOCK, step if s % 2 == 0 and is_open(s // 2 + 1) else 1.0, step)
    return g


def january(g, share, moving, most=1.0, active=True, seed=5):
    """Every slot: harvest first, then one voice picked at random invests from its app's own cash."""
    n, rng = len(g), np.random.default_rng(seed)
    ix, size = np.arange(n), len(LOTS) + SLOTS
    units, anchor, asset = np.zeros((n, size)), np.zeros((n, size)), np.zeros((n, size), int)
    for i, (a, worth, paid) in enumerate(LOTS):
        units[:, i], anchor[:, i], asset[:, i] = worth, paid, a
    price, cash, pot = np.ones((n, 6)), np.tile(CASH, (n, 1)), np.zeros((n, 3))
    owed, orders = np.zeros(n), np.zeros(n)
    start = sum(lot[1] for lot in LOTS) + CASH.sum()
    for s in range(SLOTS):
        price = price * g[:, s]
        market, used = s % 2 == 0 and is_open(s // 2 + 1), len(LOTS) + s
        if not active:
            continue
        worth = units[:, :used] * price[ix[:, None], asset[:, :used]]
        gains = np.maximum(worth - anchor[:, :used], 0)
        for a in range(6):
            if STOCK[a] and not market:
                continue
            mine = gains * (asset[:, :used] == a)               # lots of one asset are harvested together
            total = mine.sum(1)
            take = round_down(np.minimum(share * total, most * (worth * (mine > 0)).sum(1)))
            take = np.where(take >= max(MINIMUM[APP[a]], 1/6 - 1e-9), take, 0.0)
            part = np.minimum(mine / np.where(total > 0, total, 1)[:, None] * take[:, None], worth)
            units[:, :used] -= part / price[:, a][:, None]
            if moving:
                anchor[:, :used] = np.where(part > 0, worth - part, anchor[:, :used])
            pot[:, APP[a]] += part.sum(1) * (1 - FEE[APP[a]])
            orders += take > 0
        owed += SLOT_USD
        score = rng.random((n, 6))
        can = np.where(STOCK, market, True) & (cash[:, APP] >= np.maximum(MINIMUM[APP], 0.25) - 1e-9)
        score = np.where(can, score, -1)
        a = score.argmax(1)
        amount = np.where(STOCK[a], np.where(owed >= 1, np.minimum(owed, 1.5), 0), np.minimum(owed, 0.75))
        amount = np.floor(np.minimum(amount, cash[ix, APP[a]]) * 4 + 1e-9) / 4
        amount = np.where((score.max(1) >= 0) & (amount >= np.maximum(MINIMUM[APP[a]], 0.25) - 1e-9), amount, 0.0)
        lot = len(LOTS) + s
        units[:, lot], anchor[:, lot], asset[:, lot] = amount * (1 - FEE[APP[a]]) / price[ix, a], amount, a
        cash[ix, APP[a]] -= amount
        owed -= amount
    position = (units * price[ix[:, None], asset]).sum(1)
    return dict(start=start, position=position, pot=pot, orders=orders, final=position + cash.sum(1) + pot.sum(1))


def summary(r):
    result, pot = r["final"] - r["start"], r["pot"].sum(1)
    low, mid, high = np.percentile(result, [5, 50, 95])
    return {"ends_in_profit": round(float((result > 0).mean()), 3), "middle_result": round(float(mid), 2),
            "nine_in_ten_between": [round(float(low), 1), round(float(high), 1)],
            "harvest_pot_middle": round(float(np.median(pot)), 1),
            "harvest_pot_middle_by_app": {k: round(float(v), 1) for k, v in zip(APPS, np.median(r["pot"], 0))},
            "pot_pays_a_sixth": round(float((pot >= r["start"] / 6).mean()), 3),
            "left_in_the_six_middle": round(float(np.median(r["position"])), 1),
            "harvest_orders": round(float(r["orders"].mean()), 1)}


RULES = {"No moves at all": dict(share=0, moving=False, active=False),
         "Rule now: half, fixed anchor": dict(share=0.5, moving=False),
         "150%, fixed anchor": dict(share=1.5, moving=False),
         "Proposal: 150%, moving anchor, at most half": dict(share=1.5, moving=True, most=0.5)}


def main():
    ap = argparse.ArgumentParser()
    sub = ap.add_subparsers(dest="what", required=True)
    p = sub.add_parser("rule"); p.add_argument("worth", type=float); p.add_argument("anchor", type=float)
    p = sub.add_parser("replay"); p.add_argument("csv"); p.add_argument("--bought-at", type=float)
    p = sub.add_parser("windows"); p.add_argument("csv"); p.add_argument("--moves", type=int, default=21)
    p = sub.add_parser("january"); p.add_argument("--paths", type=int, default=20000); p.add_argument("--seed", type=int, default=2027)
    a = ap.parse_args()
    if a.what == "rule":
        h = harvest(a.worth, a.anchor)
        print(f"harvest {math.floor(h * 100 + 1e-6) / 100:.2f}, new anchor {new_anchor(a.worth, h, a.anchor):.2f}")
    elif a.what in ("replay", "windows"):
        closes = [float(row[1]) for row in csv.reader(open(a.csv)) if row]
        if a.what == "windows":
            return print(windows(closes, a.moves))
        for name, share, how in (("Rule now", 0.5, "fixed"), ("150%, fixed anchor", 1.5, "fixed"), ("Proposal", 1.5, "left"),
                                 ("Mistake: anchor minus harvest", 1.5, "minus"), ("Mistake: average cost", 1.5, "cost")):
            print(f"{name:32s}", replay(closes, share, how, bought_at=a.bought_at))
    else:
        out = {}
        for label, drift in (("flat", 0.0), ("up 10%", 0.10), ("down 10%", -0.10)):
            g = price_steps(a.paths, drift, a.seed)
            out[label] = {name: summary(january(g, **kw)) for name, kw in RULES.items()}
            for name, v in out[label].items():
                print(f"{label:9s}{name:45s}{v}")
        json.dump({"paths": a.paths, "seed": a.seed, "prices_on_average": out},
                  open(Path(__file__).parent / "results.json", "w"), indent=1)


if __name__ == "__main__":
    main()
