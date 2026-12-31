# /// script
# requires-python = ">=3.11"
# dependencies = []
# ///
"""Run: uv run test_pi_notation.py"""
from fractions import Fraction as F
from pi_notation import angle, exact, harvest, new_anchor, number, parse, record, usd


def refuses(f, *args):
    try:
        f(*args)
    except (ValueError, TypeError):
        return
    raise AssertionError(f"{f.__name__}{args} should be refused")


def test_text():
    for v, text in [(F(93, 2), "(46 + 1/2)π"), (F(3, 4), "(3/4)π"), (F(1, 4), "(1/4)π"), (1, "π"), (80, "80π"),
                    (0, "0"), (-1, "−π"), (F(-93, 2), "−(46 + 1/2)π"), (F(1, 800), "(1/800)π")]:
        assert angle(v) == text and usd(text) == v, text


def test_round_trip():
    for n in range(-300, 300):
        for d in (1, 3, 4, 10, 800):
            assert usd(angle(F(n, d))) == F(n, d)


def test_other_ways_to_write_it():
    for text in ("3π/4", "3*pi/4", "(3/4) × π", "π × 3/4", "(1/2 + 1/4)π", "π − π/4", "3(1/4)π"):
        assert usd(text) == F(3, 4), text
    assert parse("(π + 1)²") == {2: 1, 1: 2, 0: 1}  # polynomials work too


def test_refused():
    for text in ("46.5π", "46,5π", "1/2π", "π/0", "π/(1 − 1)", "1/π", "", "()", "(3/4π", "3 4π", "__import__('os')",
                 "e", "π^99", "2π)", "3/4", "π²", "p", "ip", "9" * 300):
        refuses(usd, text)
    refuses(exact, 0.1)
    refuses(exact, True)


def test_latex_and_record():
    assert angle(F(93, 2), True) == r"\left(46 + \frac{1}{2}\right)\pi"
    assert number(F(-93, 2)) == "−(46 + 1/2)"
    assert record("0.75") == {"usd": {"num": 3, "den": 4}, "theta": "(3/4)π"}
    assert exact("0.7493") * F(1, 200) == F(7493, 2000000)


def test_harvest():
    assert record(harvest(89, 80)) == {"usd": {"num": 27, "den": 2}, "theta": "(13 + 1/2)π"}
    assert angle(harvest(89, 80), True) == r"\left(13 + \frac{1}{2}\right)\pi"
    assert harvest(15, 15) == harvest(12, 15) == harvest("80.10", 80) == 0
    assert harvest("88.90", 80) == F(40, 3) and harvest(F(721, 9), 80) == F(1, 6)
    assert harvest("80.40", 80) == F(1, 2) and harvest("100.6", "100.1") == F(3, 4)
    assert harvest("81.70", 80) == F(5, 2)
    assert harvest(86, 80) == 9 and harvest(89, 80) == F(27, 2)
    assert new_anchor(89, 80) == F(151, 2) and new_anchor("80.10", 80) == 80 and new_anchor(78, 80) == 80
    assert harvest(F(151, 2), F(151, 2)) == 0  # the same price never harvests twice
    assert harvest(300, 100) == 150  # never more than half of the position
    for cents in range(8000, 9000):  # never more than 150% of the gain, never more than 1/6 below it
        c = F(cents, 100)
        assert 0 <= (c - 80) * 3 / 2 - harvest(c, 80) <= F(1, 6)


if __name__ == "__main__":
    for name, f in list(globals().items()):
        if name.startswith("test_"):
            f()
            print("ok", name)
