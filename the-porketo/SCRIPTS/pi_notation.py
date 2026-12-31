# /// script
# requires-python = ">=3.11"
# dependencies = []
# ///
"""Python twin of pi_notation.clj, for Jupyter and as an independent check.

The Clojure tool is the main one (FUNDAMENTO P1, Lisp by default). Change that one
first. A GitHub Action compares the two on 1,400 harvests at every push.

    uv run pi_notation.py                    # demo: a Markdown report with formulas
    uv run pi_notation.py "(46 + 1/2)π"      # one expression
    uv run pi_notation.py harvest 89 80      # worth 89, anchor 80
    uv run test_pi_notation.py               # tests

The stored text is plain Unicode. 1 USD = π, so the number in front of π is the
amount in USD, and 1 unit = (1/4)π. Everything here is a fraction of whole
numbers; decimals are refused in the notation, and floats everywhere.

The text is read by the small parser below. It knows whole numbers, π,
+ − × / ( ) and whole powers, and nothing else. eval is never used, so text
from the database cannot run code.

Why Python here (FUNDAMENTO P1, clause 3): Jupyter notebooks run it directly.
"""
import math  # floor: the whole part of a number
import re    # regular expressions: finding patterns in text
import sys   # the words typed after the script's name, and exit messages
from decimal import Decimal     # decimal figures, digit for digit
from fractions import Fraction  # exact fractions of whole numbers

UNIT = Fraction(1, 4)  # USD, from 1 January 2027
# The easy angles of the half circle, as parts of π, largest first.
FRIENDLY = [Fraction(n, d) for n, d in ((5, 6), (3, 4), (2, 3), (1, 2), (1, 3), (1, 4), (1, 6), (0, 1))]

# ---- numbers in

def exact(x) -> Fraction:
    """A receipt figure or whole number as a fraction: "0.7493" -> 7493/10000."""
    if isinstance(x, bool) or not isinstance(x, (int, str, Decimal, Fraction)):
        raise TypeError(f"not exact: {x!r}. Pass text, such as '0.75'")
    return Fraction(x)


def parse(text: str) -> dict[int, Fraction]:
    """Expression -> polynomial in π, as {power: coefficient}. (3/4)π -> {1: 3/4}."""
    if len(text) > 200:
        raise ValueError("expression too long")
    if re.search(r"\d\s*[.,]\s*\d", text):
        raise ValueError(f"no decimals in the notation: {text!r}. Write 46 + 1/2, not 46.5")
    s = text.replace("pi", "π")
    for a, b in (("−", "-"), ("×", "*"), ("·", "*"), ("²", "^2"), ("³", "^3")):
        s = s.replace(a, b)
    if re.sub(r"[0-9π+\-*/^()\s]", "", s):
        raise ValueError(f"unknown symbol in {text!r}")
    toks = re.findall(r"[0-9]+|[π+\-*/^()]", s)
    pos = 0

    def peek():
        return toks[pos] if pos < len(toks) else None

    def take(want=None):
        nonlocal pos
        t = peek()
        if t is None or (want and t != want):
            raise ValueError(f"cannot read {text!r}")
        pos += 1
        return t

    def add(a, b, sign=1):
        return clean({k: a.get(k, 0) + sign * b.get(k, 0) for k in a.keys() | b.keys()})

    def mul(a, b):
        out = {}
        for i, x in a.items():
            for j, y in b.items():
                out[i + j] = out.get(i + j, 0) + x * y
        if any(k > 20 for k in out):
            raise ValueError("power too large")
        return clean(out)

    def clean(p):
        return {k: Fraction(v) for k, v in p.items() if v}

    def expr():
        v = term()
        while peek() in ("+", "-"):
            v = add(v, term(), 1) if take() == "+" else add(v, term(), -1)
        return v

    def term():
        v = signed()
        divided = False
        while peek() and peek() not in ("+", "-", ")"):
            t = peek()
            if t in ("*", "/"):
                take()
                w = signed()
                if t == "*":
                    v = mul(v, w)
                else:
                    if set(w) != {0}:
                        raise ValueError(f"can only divide by a number other than 0: {text!r}")
                    v = mul(v, {0: 1 / w[0]})
                divided = t == "/"
            elif divided:  # 1/2π could mean (1/2)π or 1/(2π)
                raise ValueError(f"ambiguous: {text!r}. Write (1/2)π, with brackets")
            elif t.isdigit():
                raise ValueError(f"cannot read {text!r}")
            else:
                v = mul(v, power())
        return v

    def signed():
        if peek() in ("+", "-"):
            return mul({0: Fraction(-1 if take() == "-" else 1)}, signed())
        return power()

    def power():
        t = take()
        if t == "(":
            v = expr()
            take(")")
        elif t == "π":
            v = {1: Fraction(1)}
        elif t.isdigit():
            v = clean({0: Fraction(int(t))})
        else:
            raise ValueError(f"cannot read {text!r}")
        if peek() == "^":
            take()
            n = take()
            if not n.isdigit() or int(n) > 20:
                raise ValueError(f"powers must be whole numbers up to 20: {text!r}")
            out = {0: Fraction(1)}
            for _ in range(int(n)):
                out = mul(out, v)
            v = out
        return v

    value = expr()
    if pos != len(toks):
        raise ValueError(f"cannot read {text!r}")
    return value


def usd(text: str) -> Fraction:
    """Stored angle -> exact USD. The turns are kept: 80π is 80, not 0."""
    p = parse(text)
    if p and set(p) != {1}:
        raise ValueError(f"not an amount of money: {text!r}. It must be a number times π")
    return p.get(1, Fraction(0))

# ---- text out

def number(v, latex=False) -> str:
    """46 + 1/2: the whole part, then the fraction. Never a decimal."""
    v = exact(v)
    whole, rest = divmod(abs(v), 1)
    frac = rf"\frac{{{rest.numerator}}}{{{rest.denominator}}}" if latex else str(rest)
    body = " + ".join(([str(whole)] if whole or not rest else []) + ([frac] if rest else []))
    if v >= 0:
        return body
    if whole and rest:
        body = rf"\left({body}\right)" if latex else f"({body})"
    return ("-" if latex else "−") + body


def angle(v, latex=False) -> str:
    """USD -> the text we store, (46 + 1/2)π, or its LaTeX."""
    v = exact(v)
    pi = r"\pi" if latex else "π"
    if v == 0:
        return "0"
    sign = "" if v > 0 else ("-" if latex else "−")
    v = abs(v)
    if v == 1:
        return sign + pi
    if v.denominator == 1:
        return f"{sign}{v}{pi}"
    return sign + (rf"\left({number(v, True)}\right)\pi" if latex else f"({number(v)})π")


def record(v) -> dict:
    """What the trade book stores for a decided amount."""
    v = exact(v)
    return {"usd": {"num": v.numerator, "den": v.denominator}, "theta": angle(v)}

# ---- the harvest

def harvest(c, a) -> Fraction:
    """150% of the gain above the anchor, rounded down to an easy angle. In USD.

    c: worth now (quantity × price). a: the anchor, what was paid or what was left after the last harvest.
    Never more than half of the position. Keep the whole dollars, then the largest of
    5/6 3/4 2/3 1/2 1/3 1/4 1/6 that fits.
    """
    c, a = exact(c), exact(a)
    if c <= a:
        return Fraction(0)
    whole, rest = divmod(min((c - a) * 3 / 2, c / 2), 1)
    return whole + next(f for f in FRIENDLY if f <= rest)


def new_anchor(c, a) -> Fraction:
    """What is left after the harvest. Without a harvest the anchor stays."""
    h = harvest(c, a)
    return exact(c) - h if h else exact(a)


def to_type(v) -> str:
    """What to type in an app: USD rounded down to the cent."""
    cents = math.floor(100 * exact(v))
    return f"{cents // 100}.{cents % 100:02d}"


def table() -> str:
    """The same lines as `table` in pi_notation.clj."""
    hs = ((c, harvest(Fraction(c, 100), 80)) for c in range(7900, 9300))
    return "\n".join(" | ".join((str(c), angle(h), number(h), angle(h, True), to_type(h))) for c, h in hs)


def show(v) -> str:
    r = record(v)
    return (f"stored text  {r['theta']}\nnum, den     {r['usd']['num']}, {r['usd']['den']}"
            f"\nUSD          {number(v)}\nunits        {number(v / UNIT)}\nLaTeX        {angle(v, True)}")


def report() -> str:
    rows = [("One unit", UNIT), ("Harvest: worth 86, anchor 80", harvest(86, 80)), ("One slot", 3 * UNIT),
            ("One day", 6 * UNIT), ("January, 62 slots", 186 * UNIT), ("Eighty dollars", 80 * Fraction(1)),
            ("Fee of 1/200 on one unit", UNIT / 200)]
    out = ["| What | Stored text | Formula | USD | Units |", "|---|---|---|---|---|"]
    for name, v in rows:
        text = angle(v)
        assert usd(text) == v
        out.append(f"| {name} | `{text}` | ${angle(v, True)}$ | {number(v)} | {number(v / UNIT)} |")
    h = harvest(89, 80)
    out += ["", f"Harvest: worth 89, anchor 80, so $h = {angle(h, True)}$, stored as `{angle(h)}`."]
    return "\n".join(out)


if __name__ == "__main__":
    if len(sys.argv) > 1:
        if sys.argv[1:] == ["table"]:
            sys.exit(print(table()))
        try:
            v = harvest(*sys.argv[2:4]) if sys.argv[1] == "harvest" and len(sys.argv) == 4 else usd(" ".join(sys.argv[1:]))
        except (ValueError, TypeError) as e:
            sys.exit(f"Error: {e}")
        print(show(v))
    else:
        print(report())
