snake = input("Enter snake_case string: ")

words = snake.split('_')


pascal = ''.join(word.capitalize() for word in words)


camel = words[0].lower() + ''.join(word.capitalize() for word in words[1:])


kebab = '-'.join(words)

print("Pascal Case:", pascal)
print("Camel Case:", camel)
print("Kebab Case:", kebab)