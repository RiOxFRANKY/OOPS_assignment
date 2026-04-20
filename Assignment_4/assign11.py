class TextAnalyzer:

    @classmethod
    def analyze(cls, text):
        text = text.lower()
        cleaned = ""
        for ch in text:
            if ch.isalnum() or ch == " ":
                cleaned += ch
            else:
                cleaned += " "
    
        words = cleaned.split()
        
        unique_words = set(words)
        
        palindromes = []
        for w in unique_words:
            if len(w) > 1 and w == w[::-1]:
                palindromes.append(w)
        
        return unique_words, palindromes


text = input("Enter text: ")

unique, pal = TextAnalyzer.analyze(text)

print("Unique words:", sorted(unique))
print("Palindrome words:", sorted(pal))