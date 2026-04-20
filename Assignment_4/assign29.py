def partition(arr, low, high):
    pivot = arr[high]   
    i = low - 1

    for j in range(low, high):
        if arr[j] <= pivot:
            i += 1
            arr[i], arr[j] = arr[j], arr[i]

    arr[i+1], arr[high] = arr[high], arr[i+1]
    return i + 1


def iterative_quicksort(arr):
    stack = []

    low = 0
    high = len(arr) - 1

    
    stack.append((low, high))

    while stack:
        low, high = stack.pop()

        if low < high:
            pivot_index = partition(arr, low, high)

           
            stack.append((low, pivot_index - 1))

            
            stack.append((pivot_index + 1, high))



arr = list(map(int, input("Enter numbers: ").split()))

iterative_quicksort(arr)

print("Sorted array:", arr)