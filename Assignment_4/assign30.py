def series(n, k, current=None, subtract=True):
    
    if current is None:
        current = n

    print(current, end=" ")

    if current == n and not subtract:
        return

    if subtract:
        if current - k <= 0:
            series(n, k, current - k, False)
        else:
            series(n, k, current - k, True)
    else:
        series(n, k, current + k, False)



N = int(input("Enter N: "))
K = int(input("Enter K: "))

series(N, K)