#!/usr/bin/env -S uv run --script
# /// script
# requires-python = ">=3.11"
# dependencies = ["numpy==2.4.6"]
# ///
# SPDX-License-Identifier: AGPL-3.0-or-later
"""Turn price history into calibration.json (volatility, correlation, old highs).

Usage: uv run calibrate.py prices.json calibration.json
The raw prices stay out of this public repo; the sources are named in README.md.
"""
import json, sys
from datetime import date, datetime, timedelta, timezone
import numpy as np

ASSETS = ["ANT", "IONQ", "FSLR", "SOL", "ALGO", "RON"]
WINDOW = 60                      # "last ~2 months" in the buy criteria
START = date(2026, 12, 31)       # the simulated month starts after this day


def load(path):
    raw = json.load(open(path))
    series = {}
    for k, s in raw["stocks"].items():
        skip = set(s["skip"])
        d, end, days = date.fromisoformat(s["first"]), date.fromisoformat(s["last"]), []
        while d <= end:
            if d.weekday() < 5 and d.isoformat() not in skip:
                days.append(d)
            d += timedelta(1)
        px = s["close_newest_first"][::-1]
        assert len(px) == len(days), (k, len(px), len(days))
        series[k] = dict(zip(days, px))
    c = raw["crypto"]
    for k in ("SOL", "ALGO", "RON"):
        assert len(c[k]) == 120, (k, len(c[k]))
        series[k] = (np.linspace(c["start_ts"], c["end_ts"], 120), np.array(c[k]))
    return raw, series


def main(src, dst):
    raw, s = load(src)
    vol, n = {}, {}
    for k in ("ANT", "IONQ", "FSLR"):
        r = np.diff(np.log(list(s[k].values())))
        vol[k], n[k] = float(r.std(ddof=1)), len(r)          # per trading day
    for k in ("SOL", "ALGO", "RON"):
        t, p = s[k]
        r = np.diff(np.log(p))
        vol[k], n[k] = float(r.std(ddof=1) / np.sqrt((t[1] - t[0]) / 86400)), len(r)  # per calendar day

    def close_on(k, d):
        """Price at the New York close (21:00 UTC) of day d, or None."""
        if isinstance(s[k], dict):
            return s[k].get(d)
        t, p = s[k]
        x = datetime(d.year, d.month, d.day, 21, tzinfo=timezone.utc).timestamp()
        return float(np.interp(x, t, p)) if t[0] <= x <= t[-1] else None

    corr = np.eye(6)
    for i, a in enumerate(ASSETS):
        for j in range(i):
            b = ASSETS[j]
            days = sorted(s["IONQ"].keys() | s["FSLR"].keys() | s["ANT"].keys())
            pairs = [(close_on(a, d), close_on(b, d)) for d in days]
            pairs = np.array([p for p in pairs if None not in p])
            r = np.diff(np.log(pairs), axis=0)
            corr[i, j] = corr[j, i] = np.corrcoef(r.T)[0, 1]
    off = corr[~np.eye(6, dtype=bool)].mean()
    shrunk = 0.5 * corr + 0.5 * (off + (1 - off) * np.eye(6))   # samples are short
    assert np.linalg.eigvalsh(shrunk).min() > 0

    # Highest known price, relative to the last price, still inside the 60-day
    # window on each day of January.
    old_high = {}
    for k in ASSETS:
        if isinstance(s[k], dict):
            hist = dict(s[k])
            if k in raw["last_29_dec"]:
                hist[date(2026, 12, 29)] = raw["last_29_dec"][k]
            pts = sorted(hist.items())
        else:
            t, p = s[k]
            pts = [(datetime.fromtimestamp(x, timezone.utc).date(), float(y)) for x, y in zip(t, p)]
        last = pts[-1][1]
        old_high[k] = [round(max([p for d, p in pts if d >= START + timedelta(day - WINDOW)] + [last]) / last, 4)
                       for day in range(1, 32)]
    out = {"assets": ASSETS, "observations": n,
           "vol_unit": "log return per trading day (stocks) or calendar day (crypto)",
           "vol": {k: round(v, 5) for k, v in vol.items()},
           "corr_raw": corr.round(3).tolist(), "corr": shrunk.round(4).tolist(), "old_high_ratio": old_high}
    json.dump(out, open(dst, "w"), indent=1)
    print({k: f"{v:.1%}" for k, v in vol.items()}, "\n", corr.round(2), "\nmean corr", round(off, 2))
    print({k: (v[0], v[-1]) for k, v in old_high.items()})


if __name__ == "__main__":
    main(*sys.argv[1:3])
