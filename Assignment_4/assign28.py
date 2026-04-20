from collections import defaultdict

words = input("Enter words separated by space: ").split()

groups = defaultdict(int)

for word in words:
    key = ''.join(sorted(word))   
    groups[key] += 1

largest_subset = max(groups.values())

print("Largest anagram subset size:", largest_subset)