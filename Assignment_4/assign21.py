import re

ones = ["","one","two","three","four","five","six","seven","eight","nine"]
teens = ["ten","eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen"]
tens = ["","","twenty","thirty","forty","fifty","sixty","seventy","eighty","ninety"]

def number_to_words(n):
    n = int(n)

    if n < 10:
        return ones[n]

    elif n < 20:
        return teens[n-10]

    elif n < 100:
        return tens[n//10] + " " + ones[n%10]

    elif n < 1000:
        return ones[n//100] + " hundred and " + number_to_words(n%100)

    elif n < 10000:  
        first = n // 100
        last = n % 100
        return number_to_words(first) + " hundred and " + number_to_words(last)

    else:
        return str(n)



with open("input.txt","r") as f:
    text = f.read()


numbers = re.findall(r'\d+', text)


for num in numbers:
    print(num, "→", number_to_words(num))