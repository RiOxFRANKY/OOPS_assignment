def fibonacci():
    a, b = 0, 1
    while True:
        yield a
        a, b = b, a + b

# generate the fibbonaci series 
gen = fibonacci()

print("First 7 Fibonacci numbers:")
for _ in range(7):
    print(next(gen), end=" ")        


# checking fibonacci 
def is_fibonacci(num):
    gen = fibonacci()
    
    while True:
        value = next(gen)
        
        if value == num:
            return True
        if value > num:
            return False
  
n = int(input("\nEnter a number to check: "))

if is_fibonacci(n):
    print("It is a Fibonacci number")
else:
    print("It is NOT a Fibonacci number")