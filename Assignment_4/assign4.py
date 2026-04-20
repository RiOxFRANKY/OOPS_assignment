import re

pattern = r'^(\+91|91)?[6-9]\d{9}$'

phone = input("Enter mobile number: ")

if re.fullmatch(pattern, phone):
    print("Valid Indian mobile number")
else:
    print("Invalid mobile number")