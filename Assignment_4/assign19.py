import cProfile

def pythagorean_triples(n):
    triples = []
    for a in range(1, n):
        for b in range(a, n):
            for c in range(b, n):
                if a*a + b*b == c*c:
                    triples.append((a, b, c))
    return triples


def main():
    n = 100
    result = pythagorean_triples(n)
    print(result)


cProfile.run("main()")