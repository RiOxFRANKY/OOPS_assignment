from operator import itemgetter
from itertools import groupby

stocks1 = {
    "AAPL": 800,
    "GOOG": 1200,
    "MSFT": 700,
    "AMZN": 1500,
    "TSLA": 800,
    "META": 900
}

stocks2 = {
    "AAPL": 800,
    "GOOG": 1100,
    "MSFT": 700,
    "NFLX": 950,
    "TSLA": 820
}

print("First dictionary:", stocks1)
print("Second dictionary:", stocks2)


print("Minimum price stock:", min(stocks1.items(), key=itemgetter(1)))
print("Maximum price stock:", max(stocks1.items(), key=itemgetter(1)))


print("Sorted using itemgetter:", sorted(stocks1.items(), key=itemgetter(1)))
print("Sorted using lambda:", sorted(stocks1.items(), key=lambda x: x[1]))


only_first = stocks1.keys() - stocks2.keys()
print("Items only in first dictionary:", only_first)


price_mismatch = {k for k in stocks1.keys() & stocks2.keys() if stocks1[k] != stocks2[k]}
print("Items with different prices:", price_mismatch)


unique_stocks = {}
for k, v in stocks1.items():
    if v not in unique_stocks.values():
        unique_stocks[k] = v
print("First dictionary after removing duplicate prices:", unique_stocks)


sorted1 = dict(sorted(stocks1.items(), key=lambda x: x[1]))
sorted2 = dict(sorted(stocks2.items(), key=lambda x: x[1]))
print("Sorted first dictionary:", sorted1)
print("Sorted second dictionary:", sorted2)


sorted_items = sorted(stocks1.items(), key=lambda x: x[1] // 500)
print("Grouping items by price multiple of 500:")
for key, group in groupby(sorted_items, key=lambda x: x[1] // 500):
    print(f"{key*500} - {(key+1)*500} :", list(group))


items1 = [k for k, v in stocks1.items() if v == 800]
items2 = [k for k, v in stocks2.items() if v == 800]

print("Items with price 800 in first dictionary:", items1)
print("Items with price 800 in second dictionary:", items2)