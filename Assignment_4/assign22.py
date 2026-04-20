import re


n, m = map(int, input().split())

matrix = [input() for _ in range(n)]


decoded = ''.join(matrix[row][col] for col in range(m) for row in range(n))


decoded = re.sub(r'(?<=\w)[^\w]+(?=\w)', ' ', decoded)

print(decoded)