#Write a code which yields all terms of the geometric progression a, aq, aq2  , aq3  , ....
# When the progression produces a term that is greater than 100,000, the generator stops
# (with a return statement). Compute total time and time within the loop.

import time 

def geometrical_progression(a,q):
          term=a
          while term<=100000:
                    yield term
                    term*=q
          return 

a=float(input("Enter the first term"))
q=float(input("ENter the ratio of the progression"))

start_time=time.time()
gen=geometrical_progression(a,q)

for value in gen:
          start_loop=time.time()
          print(value)
          end_loop=time.time()
          loop_time=end_loop-start_loop

end_time=time.time()

print("\nTotal execution time:", end_time - start_time)
print("Time spent inside loop:", loop_time)