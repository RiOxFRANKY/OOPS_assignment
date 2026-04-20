from collections import Counter

class CustomString:
    def __init__(self, text):
        self.text = text

    def __len__(self):
        words = self.text.split()
        count = Counter(words)

        repeated = [word for word, c in count.items() if c > 1]

        if repeated:
            return sum(len(word) * count[word] for word in repeated)
        else:
            return len(self.text)

    def most_frequent(self):
        words = self.text.split()
        count = Counter(words)
        return count.most_common()


print("Enter the text string")
text=input()
obj = CustomString(text)
print("Overloaded len():", len(obj))
print("Most frequent words:", obj.most_frequent())
