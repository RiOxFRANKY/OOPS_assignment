from itertools import compress, count, islice

# Iterator that generates natural numbers (1, 2, 3, 4, ...)
numbers = count(1)

# Selector for even numbers (True if even, False otherwise)
even_selector = (n % 2 == 0 for n in count(1))

# Selector for odd numbers (True if odd, False otherwise)
odd_selector = (n % 2 != 0 for n in count(1))

# Compressed iterators
even_numbers = compress(count(1), even_selector)
odd_numbers = compress(count(1), odd_selector)

# Print first 10 even numbers
print("First 10 Even Numbers:")
for num in islice(even_numbers, 10):
    print(num, end=" ")

print("\n")

# Print first 10 odd numbers
print("First 10 Odd Numbers:")
for num in islice(odd_numbers, 10):
    print(num, end=" ")