def process_file(filename):
    token_dict = {}  
    token_id = 1
    tokenized_lines = []

    
    with open(filename, 'r') as f:
        for line in f:
            tokens = line.strip().split()   
            tokenized_line = []

            for token in tokens:
                if token not in token_dict:
                    token_dict[token] = token_id
                    token_id += 1
                tokenized_line.append(token_dict[token])

            tokenized_lines.append(tokenized_line)

    
    max_len = max(len(line) for line in tokenized_lines)

   
    padded_lines = []
    for line in tokenized_lines:
        padded = line + [0]*(max_len - len(line))  
        padded_lines.append(padded)

    return token_dict, padded_lines



dictionary, lines = process_file("input.txt")

print("Token Dictionary:")
print(dictionary)

print("\nPadded Numerical Lines:")
for l in lines:
    print(l)