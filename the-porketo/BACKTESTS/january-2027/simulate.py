#!/usr/bin/env -S uv run --script
# /// script
# requires-python = ">=3.11"
# dependencies = ["numpy==2.4.6"]
# ///
# SPDX-License-Identifier: AGPL-3.0-or-later
"""Monte Carlo of the approved January 2027 system: six assets, 62 slots, harvest ladder.

Nothing here predicts prices or places orders. See README.md for the assumptions.
Demo, a few seconds:  uv run simulate.py --demo [--seed 7]
Everything:           uv run simulate.py [--paths 20000] [--seed 2027] [--out results.json]
"""
import argparse, json
from dataclasses import dataclass, replace
from datetime import date
from pathlib import Path
import numpy as np

HERE = Path(__file__).parent
CAL = json.load(open(HERE / "calibration.json"))
ASSETS = CAL["assets"]                                   # ANT IONQ FSLR SOL ALGO RON
STOCK = np.array([True, True, True, False, False, False])
UNIT, SLOTS = 0.75, 62
LADDER = np.array([0.30, 0.45, 0.75, 1.50, 2.25, 3.75, 6.00])
LEMON, BINANCE = 0, 1
HOLIDAYS = {1, 18}                                       # US market closed

# position name, asset index, venue
POS = [("ANT", 0, LEMON), ("IONQ Lemon", 1, LEMON), ("IONQ Binance", 1, BINANCE),
       ("FSLR", 2, LEMON), ("SOL", 3, LEMON), ("ALGO", 4, BINANCE), ("RON", 5, BINANCE)]
P_ASSET = np.array([p[1] for p in POS])
SLOT_POS = {0: 0, 1: 2, 2: 3, 3: 4, 4: 5, 5: 6}          # where a slot buys each asset
# Opening lots after the December clean-up: position -> [(value, anchor)].
OPENING = {0: [(80, 80)], 1: [(4.40, 4.23)], 2: [(9.74, 10.60)],
           3: [(9.28, 9.96), (6, 6)], 4: [(35, 35)],
           5: [(18.92, 17.64), (5.5, 5.5)], 6: [(7.5, 7.5)]}
CASH = (30.0, 18.0)                                      # slot reserve: Lemon, Binance
SCHEDULE = {5: {1: 23.0, 2: 10.0}, 19: {1: 33.0, 5: 5.5, 6: 7.5}}   # second halves


@dataclass(frozen=True)
class Config:
    paths: int = 20000
    seed: int = 2027
    drift: float = 0.0             # expected price change of every asset over the month
    vol_scale: float = 1.0
    ant_rule: str = "half"         # "half" (Albert's exact half) or "ladder"
    pick: str = "score"            # "score", "dip" (biggest dip only) or "even"
    tiers: tuple = (3, 2, 3, 2, 1, 1)   # slots in a row per pick, in ASSETS order
    repeat: bool = True            # harvest again next slot from what is left of the same gain
    without: tuple = ()            # assets left out; their money joins the slot reserve
    slots: bool = True
    harvest: bool = True
    ionq_units: int = 7            # Binance Stocks minimum: 7 units = 5.25
    lemon_fee: float = 0.005
    stock_fee: float = 0.17
    spread: tuple = (0, 0, 0, 0, 0.0025, 0.01)   # hidden Convert cost, ALGO and RON


def is_open(day):
    return date(2027, 1, day).weekday() < 5 and day not in HOLIDAYS


def ladder(excess):
    """Closest step to half the excess; if that is above half, the next step down; else 0."""
    half = np.asarray(excess, float) / 2 + 1e-9
    i = np.abs(half[..., None] - LADDER).argmin(-1)
    i = np.where(LADDER[i] > half, i - 1, i)
    return np.where(i >= 0, LADDER[np.maximum(i, 0)], 0.0)


def exact_half(excess):
    half = np.asarray(excess, float) / 2
    return np.where(half >= LADDER[0], half, 0.0)


def price_steps(c):
    """Growth factor per path, slot and asset. Stocks move only on open mornings."""
    rng = np.random.default_rng(c.seed)
    z = rng.standard_normal((c.paths, SLOTS, 6)) @ np.linalg.cholesky(np.array(CAL["corr"])).T
    z /= np.sqrt(rng.chisquare(5, (c.paths, SLOTS, 1)) / 3)      # Student t, 5 df, unit variance
    z = np.clip(z, -8, 8)
    vol = np.array([CAL["vol"][a] for a in ASSETS]) * c.vol_scale
    x = z / np.sqrt(2) * vol                                      # crypto: half a day per slot
    stock = np.zeros((c.paths, SLOTS, 3))
    opens = [d for d in range(1, 32) if is_open(d)]
    for d in opens:
        s = 2 * (d - 1)
        stock[:, s] = (z[:, s, :3] + z[:, s - 1, :3]) / np.sqrt(2) * vol[:3]
    x[..., :3] = stock
    g = np.exp(x)
    g /= g.mean(0)                                                # no built-in gain or loss
    moves = np.where(STOCK, len(opens), SLOTS)
    step = (1 + c.drift) ** (1 / moves)
    for s in range(SLOTS):
        g[:, s] *= np.where(STOCK, step if s % 2 == 0 and is_open(s // 2 + 1) else 1.0, step)
    return g


def simulate(c=Config(), growth=None, trace=None):
    """Run c.paths Januaries. trace, a list, receives the events of the first one."""
    n = c.paths
    growth = price_steps(c) if growth is None else growth
    noise = np.random.default_rng(c.seed + 1).random((n, SLOTS, 6))
    price = np.ones((n, 6)); high = np.ones((n, 6))
    units = np.zeros((n, len(POS), 4 + SLOTS)); anchor = np.zeros_like(units)
    out = {ASSETS.index(a) for a in c.without}
    skip = {p for p in range(len(POS)) if P_ASSET[p] in out}
    schedule = {d: {p: v for p, v in m.items() if p not in skip} for d, m in SCHEDULE.items()}
    reserve = np.array(CASH)
    for p in skip:
        reserve[POS[p][2]] += sum(v for v, _ in OPENING[p]) + sum(m.get(p, 0) for m in SCHEDULE.values())
    for p, lots in OPENING.items():
        if p in skip:
            continue
        for k, (v, a) in enumerate(lots):
            units[:, p, k], anchor[:, p, k] = v, a
    cash = np.tile(reserve, (n, 1))
    booked = sum(sum(v.values()) for v in schedule.values())      # money kept for the second halves
    start = units[0].sum() + reserve.sum() + booked
    fees = np.zeros(n); harvested = np.zeros((n, len(POS))); times = np.zeros((n, len(POS)))
    spent = np.zeros((n, 6)); pending = np.zeros((n, 6)); kept = np.zeros((n, len(POS)))
    current = np.full(n, -1); left = np.zeros(n, int); ix = np.arange(n)
    tiers = np.array(c.tiers); vol = np.array([CAL["vol"][a] for a in ASSETS])
    lowest = np.full(n, start)

    def cost(p, amount):
        a, venue = P_ASSET[p], POS[p][2]
        if venue == LEMON:
            return amount * c.lemon_fee
        return np.where(amount > 0, c.stock_fee, 0.0) if STOCK[a] else amount * c.spread[a]

    def buy(p, amount, lot):
        f = cost(p, amount)
        units[:, p, lot] += (amount - f) / price[:, P_ASSET[p]]
        anchor[:, p, lot] += amount                               # anchor = everything paid
        return f

    for s in range(SLOTS):
        day, morning = s // 2 + 1, s % 2 == 0
        market = morning and is_open(day)
        price *= growth[:, s]
        high = np.maximum(high, price)
        used = 4 + s

        # 1. Harvest first.
        if c.harvest:
            for p, (_, a, venue) in enumerate(POS):
                if STOCK[a] and not market:
                    continue
                e = np.maximum(units[:, p, :used] * price[:, a, None] - anchor[:, p, :used], 0)
                total = e.sum(1)
                if not c.repeat:
                    kept[:, p] = np.minimum(kept[:, p], total)
                base = total if c.repeat else total - kept[:, p]
                take = exact_half(base) if a == 0 and c.ant_rule == "half" else ladder(base)
                if STOCK[a] and venue == BINANCE:
                    take = np.where(take >= 5.17, take, 0.0)      # venue minimum
                f = cost(p, take)
                share = e / np.where(total > 0, total, 1)[:, None]
                units[:, p, :used] -= share * (take / price[:, a])[:, None]
                cash[:, venue] += take - f
                fees += f; harvested[:, p] += take; times[:, p] += take > 0
                if trace is not None and take[0] > 0:
                    trace.append((s, f"harvest {take[0]:.2f} from {POS[p][0]}"))
                if not c.repeat:
                    kept[:, p] = np.where(take > 0, total - take, kept[:, p])

        # 2. Second halves already agreed (5 and 19 January, morning).
        if morning and day in schedule:
            for p, amount in schedule[day].items():
                fees += buy(p, np.full(n, amount), 2 if day == 5 else 3)
                booked -= amount
                if trace is not None:
                    trace.append((s, f"second half: {amount:.2f} into {POS[p][0]}"))

        # 3. One unit per slot. A pick keeps its asset for as many slots as its team weight.
        if c.slots:
            ratio = np.array([CAL["old_high_ratio"][k][day - 1] for k in ASSETS])
            dip = 1 - price / np.maximum(high, ratio)
            if c.pick == "score":        # news 25% and upside 20% cannot be simulated: random
                score = (0.40 * dip / np.maximum(dip.max(1, keepdims=True), 1e-9)
                         + 0.10 * vol / vol.max() + 0.05 * (price > 1) + 0.45 * noise[:, s])
            else:
                score = dip.copy()
            new = left == 0
            if c.pick == "even":
                choice = (current + 1) % 6
                while out and np.isin(choice, list(out)).any():
                    choice = np.where(np.isin(choice, list(out)), (choice + 1) % 6, choice)
            else:
                score[ix[current >= 0], current[current >= 0]] = -9    # not the same twice running
                score[:, list(out)] = -99
                choice = score.argmax(1)
            current = np.where(new, choice, current)
            left = np.where(new, tiers[current], left) - 1
            pending[ix, current] += 1
            for a in range(6):
                if STOCK[a] and not market:
                    continue                                       # carried to the next open
                p = SLOT_POS[a]; venue = POS[p][2]
                k = np.minimum(pending[:, a], np.floor((cash[:, venue] + 1e-9) / UNIT))
                if a == 1:
                    k = np.where(k >= c.ionq_units, k, 0)
                fees += buy(p, k * UNIT, 4 + s)
                cash[:, venue] -= k * UNIT; pending[:, a] -= k; spent[:, a] += k * UNIT
                if trace is not None and k[0] > 0:
                    trace.append((s, f"invest {k[0] * UNIT:.2f} in {ASSETS[a]}"))
        worth = (units.sum(2) * price[:, P_ASSET]).sum(1) + cash.sum(1) + booked
        lowest = np.minimum(lowest, worth)
        if trace is not None:
            trace.append((s, float(worth[0])))
    return dict(start=float(start), final=worth, lowest=lowest, harvested=harvested, times=times, fees=fees,
                spent=spent, pending=pending, cash=cash, price=price, units=units, anchor=anchor)


def summary(r):
    pnl = r["final"] - r["start"]
    q = np.percentile(pnl, [5, 25, 50, 75, 95])
    n = len(pnl); p = (pnl > 0).mean()
    return {"p_profit": round(float(p), 4), "p_profit_se": round(float(np.sqrt(p * (1 - p) / n)), 4),
            "mean_pnl": round(float(pnl.mean()), 2),
            **{f"pnl_p{k}": round(float(v), 2) for k, v in zip((5, 25, 50, 75, 95), q)},
            "p_loss_over_30": round(float((pnl < -30).mean()), 4),
            "p_gain_over_30": round(float((pnl > 30).mean()), 4),
            "median_harvested": round(float(np.median(r["harvested"].sum(1))), 2),
            "median_harvested_ant": round(float(np.median(r["harvested"][:, 0])), 2),
            "mean_harvests": round(float(r["times"].sum(1).mean()), 1),
            "median_fees": round(float(np.median(r["fees"])), 2),
            "mean_slot_money_spent": round(float(r["spent"].sum(1).mean()), 2),
            "mean_final_cash": round(float(r["cash"].sum(1).mean()), 2),
            "p_ionq_binance_harvest": round(float((r["times"][:, 2] > 0).mean()), 4)}


def scenarios(b):
    return {
        "System as approved, prices flat on average": b,
        "Same prices, hold (no slots, no harvests)": replace(b, slots=False, harvest=False),
        "Same prices, slots but no harvests": replace(b, harvest=False),
        "Same prices, harvests but no slots": replace(b, slots=False),
        "Anthropic by the ladder": replace(b, ant_rule="ladder"),
        "Harvest a gain once, Anthropic exact half": replace(b, repeat=False),
        "Harvest a gain once, Anthropic by the ladder": replace(b, repeat=False, ant_rule="ladder"),
        "Prices up 10% on average": replace(b, drift=0.10),
        "Prices up 10%, hold": replace(b, drift=0.10, slots=False, harvest=False),
        "Prices down 10% on average": replace(b, drift=-0.10),
        "Prices down 10%, hold": replace(b, drift=-0.10, slots=False, harvest=False),
        "Calmer market (swings 30% smaller)": replace(b, vol_scale=0.7),
        "Slots always buy the biggest dip": replace(b, pick="dip"),
        "Slots spread evenly by team": replace(b, pick="even"),
        "All assets one slot per pick": replace(b, tiers=(1,) * 6),
        "Option: five assets, no Ronin, prices flat": replace(b, without=("RON",)),
        "Option: five assets, prices up 10%": replace(b, without=("RON",), drift=0.10),
        "Option: five assets, prices down 10%": replace(b, without=("RON",), drift=-0.10),
        "IonQ one unit at a time (0.17 fee on each 0.75)": replace(b, ionq_units=1),
    }


def demo(seed):
    print("SIMULATED January 2027. Invented prices, paper money, no account is touched.\n")
    trace, notes = [], []
    r = simulate(Config(paths=4000, seed=seed), trace=trace)
    for s, event in trace:
        if isinstance(event, str):
            notes.append(event)
            continue
        print(f"{s // 2 + 1:2d} Jan {'11:30' if s % 2 == 0 else '23:30'}  {event:7.2f} USD  {'; '.join(notes)}")
        notes = []
    print(f"\nThis invented January: {r['final'][0] - r['start']:+.2f} USD on {r['start']:.2f}.")
    q = summary(r)
    print(f"4,000 invented Januaries: {q['p_profit']:.0%} end in profit, 9 in 10 between {q['pnl_p5']:+.0f} and {q['pnl_p95']:+.0f} USD.")


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--paths", type=int, default=20000)
    ap.add_argument("--seed", type=int, default=2027)
    ap.add_argument("--out", default=str(HERE / "results.json"))
    ap.add_argument("--demo", action="store_true", help="replay one invented January, slot by slot")
    a = ap.parse_args()
    if a.demo:
        return demo(a.seed)
    out = {}
    for name, c in scenarios(Config(paths=a.paths, seed=a.seed)).items():
        out[name] = summary(simulate(c))
        s = out[name]
        print(f"{name:48s} P(profit) {s['p_profit']:.1%}  median {s['pnl_p50']:+.2f}  5-95% {s['pnl_p5']:+.0f}..{s['pnl_p95']:+.0f}  "
              f"mean {s['mean_pnl']:+.2f}  harvested {s['median_harvested']:.1f} (ANT {s['median_harvested_ant']:.1f})", flush=True)
    json.dump({"paths": a.paths, "seed": a.seed, "scenarios": out}, open(a.out, "w"), indent=1)


if __name__ == "__main__":
    main()
