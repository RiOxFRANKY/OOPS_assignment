import re

s = input()

pattern = r'([a-zA-Z0-9])\1+'
match = re.search(pattern, s)

if match:
    print("Group():", match.group(1))
    print("Groups():", match.groups())
    
    pattern_named = r'(?P<repeat>[a-zA-Z0-9])\1+'
    match_named = re.search(pattern_named, s)
    print("Groupdict():", match_named.groupdict())
else:
    print(-1)