# /// script
# requires-python = ">=3.11"
# dependencies = ["jsonschema"]
# ///
"""Check a trade message and turn it into a document for the trade book.

    uv run book_message.py message.json              # check only
    uv run book_message.py message.json EVT-0072     # check, then print the document

It never connects to MongoDB. Look up the last event number first.
Python, not Clojure (FUNDAMENTO P1): AI teammates can run it in their own sandbox.
"""
import json
import sys
from datetime import datetime, timezone
from decimal import ROUND_HALF_EVEN, Decimal
from fractions import Fraction
from pathlib import Path

from jsonschema import Draft202012Validator

HERE = Path(__file__).parent
sys.path.insert(0, str(HERE.parents[2] / "SCRIPTS"))
from pi_notation import usd  # noqa: E402  reads "(1 + 3/4)π" as 7/4

CENT = Decimal("0.01")


def check(m: dict) -> list[str]:
    """Problems found, in plain words. An empty list means the message is good."""
    schema = json.loads((HERE / "trade-message.schema.json").read_text("utf-8"))
    bad = [f"{'.'.join(map(str, e.path)) or 'message'}: {e.message}" for e in Draft202012Validator(schema).iter_errors(m)]
    if bad:
        return bad
    try:
        datetime.fromisoformat(m["executedAt"])
    except ValueError:
        bad.append("executedAt: not a real date")
    may_miss = ("executionPrice", "fee", "slot", "lotUnitsBefore", "anchorBefore", "markPrice")
    nulls = {k for k in may_miss if k in m and m[k] is None}
    if nulls - set(m["missing"]):
        bad.append(f"missing: also list {sorted(nulls - set(m['missing']))}")
    if [k for k in m["missing"] if m.get(k) is not None]:
        bad.append("missing: names a field that has a value")
    if m["executionPrice"]:
        gross, amount = Decimal(m["units"]) * Decimal(m["executionPrice"]), Decimal(m["amount"])
        if abs(gross - amount) > max(amount * Decimal("0.015"), CENT):
            bad.append(f"units x price is {gross:.4f}, but the amount is {amount}")
    if m.get("lotUnitsBefore") and Decimal(m["units"]) > Decimal(m["lotUnitsBefore"]):
        bad.append("units: more than the lot holds")
    return bad


def document(m: dict, event_id: str) -> dict:
    """The MongoDB document, as Extended JSON. Call check() first."""
    def dec(x):
        return None if x is None else {"$numberDecimal": format(Decimal(x), "f")}

    def date(t):
        return {"$date": t.astimezone(timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ")}

    buy = m["action"] == "BUY"
    if not buy and m["anchorBefore"] is None:
        raise ValueError("anchorBefore is missing: a sale cannot be booked without it")
    flow = ("-" if buy else "") + m["amount"]
    when = datetime.fromisoformat(m["executedAt"])
    notes = [m.get("notes", ""), f"Source: {m['source']}.", f"Message from {m['from']}."]
    if m["missing"]:
        notes.append("Not seen: " + ", ".join(m["missing"]) + ".")
    d = {
        "_id": event_id,
        "executedAt": date(when),
        "executedAtLocal": when.strftime("%Y-%m-%d %H:%M:%S") + " (UTC-3, Paramaribo time)",
        "executedAtPrecision": m["executedAtPrecision"],
        "assetClass": m["assetClass"], "asset": m["asset"], "action": m["action"], "harvest": m["harvest"],
        "quoteAsset": m["quoteAsset"],
        "anchorUsdc": dec(m["amount"] if buy else m["anchorBefore"]),
        "executionPrice": dec(m["executionPrice"]),
        "units": dec(m["units"]),
        "signedUnits": dec(("" if buy else "-") + m["units"]),
        "fee": m["fee"] and {"asset": m["fee"]["asset"], "qty": dec(m["fee"]["qty"])},
        "venue": m["venue"], "method": m["method"], "venueOrderId": m.get("venueOrderId"),
        "relatedEvents": m.get("lots", []),
        "usdcEqCashFlow": dec(flow),
        "usdcWalletFlow": dec(flow if m["quoteAsset"] == "USDC" else "0"),
        "usdtWalletFlow": dec(flow if m["quoteAsset"] == "USDT" else "0"),
        "slots": m["slot"] and {"first": m["slot"], "last": m["slot"]},
        "notes": " ".join(n for n in notes if n),
        "bookedAt": date(datetime.now(timezone.utc)),
        "bookedBy": "book_message.py",
    }
    if m["harvest"] and m["markPrice"] and m["lotUnitsBefore"]:
        left = Decimal(m["lotUnitsBefore"]) * Decimal(m["markPrice"]) - Decimal(m["amount"])
        d["markPrice"] = dec(m["markPrice"])
        d["anchorAfterUsdc"] = dec(left.quantize(CENT, ROUND_HALF_EVEN))
    if m.get("decidedUsd"):
        f: Fraction = usd(f"({m['decidedUsd']})π")
        whole, rest = divmod(f, 1)
        text = "π" if f == 1 else f"{whole}π" if not rest else f"({f'{whole} + ' if whole else ''}{rest})π"
        d["exact"] = {"usd": {"num": f.numerator, "den": f.denominator}, "theta": text, "fee": None}
    return d


if __name__ == "__main__":
    if len(sys.argv) not in (2, 3):
        sys.exit(__doc__)
    message = json.loads(Path(sys.argv[1]).read_text("utf-8"))
    problems = check(message)
    if problems:
        sys.exit("NOT READY\n- " + "\n- ".join(problems))
    print("Message is good." + (f" Still missing: {', '.join(message['missing'])}." if message["missing"] else ""), file=sys.stderr)
    if len(sys.argv) == 3:
        print(json.dumps(document(message, sys.argv[2]), indent=2, ensure_ascii=False))
