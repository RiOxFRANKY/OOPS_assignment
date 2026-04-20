import pytest

def power(a, b):
    if a < 0 or b < 0:
        raise ValueError("Negative values not allowed")
    return a ** b


@pytest.mark.parametrize("base, exp, result", [
    (2, 2, 4),
    (2, 3, 8),
    (1, 9, 1),
    (0, 9, 0)
])
def test_power(base, exp, result):
    assert power(base, exp) == result


def test_power_error():
    with pytest.raises(ValueError):
        power(-2, 3)