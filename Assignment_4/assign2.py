# Dictionary storing coupon codes and discount rates for each day
coupons = {
    "monday":    {"code": "MON10", "discount": 10},
    "tuesday":   {"code": "TUE15", "discount": 15},
    "wednesday": {"code": "WED20", "discount": 20},
    "thursday":  {"code": "THU12", "discount": 12},
    "friday":    {"code": "FRI18", "discount": 18},
    "saturday":  {"code": "SAT25", "discount": 25},
    "sunday":    {"code": "SUN30", "discount": 30}
}

# Take user input
day = input("Enter the day of the week: ").lower()
amount = float(input("Enter the purchase amount: "))

# Check if the day exists in dictionary
if day in coupons:
    discount_rate = coupons[day]["discount"]
    coupon_code = coupons[day]["code"]
    
    discount_amount = (discount_rate / 100) * amount
    final_amount = amount - discount_amount
    
    print("\nCoupon Code:", coupon_code)
    print("Discount Rate:", discount_rate, "%")
    print("Discount Amount:", discount_amount)
    print("Final Amount to Pay:", final_amount)
else:
    print("Invalid day entered!")