def prime_generator():
    primes = []         
    num = 2             

    while True:         
        is_prime = True

       
        for p in primes: # here i am checing the condition by the previous primes number .
            if p * p > num:
                break
            if num % p == 0:
                is_prime = False
                break

        if is_prime:
            primes.append(num)
            yield num    

        num += 1



gen = prime_generator()

for _ in range(20):     
    print(next(gen))