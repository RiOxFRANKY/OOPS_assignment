import heapq

numbers = list(map(int, input("Enter numbers separated by space: ").split()))

N = int(input("Enter N: "))

largest_items = heapq.nlargest(N, numbers)
smallest_items = heapq.nsmallest(N, numbers)

print("Largest", N, "items:", largest_items)
print("Smallest", N, "items:", smallest_items)