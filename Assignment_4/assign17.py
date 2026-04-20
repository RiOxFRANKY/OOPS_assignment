def flatten_dict(d, parent='', sep='.'):
    flat = {}
    for k, v in d.items():
        key = parent + sep + k if parent else k
        if isinstance(v, dict):
            flat.update(flatten_dict(v, key, sep))
        else:
            flat[key] = v
    return flat


nested = {
    'fullname': 'Alessandra',
    'age': 41,
    'phone-numbers': ['+447421234567', '+447423456789'],
    'residence': {
        'address': {
            'first-line': 'Alexandra Rd',
            'second-line': ''
        },
        'zip': 'N8 0PP',
        'city': 'London',
        'country': 'UK'
    }
}

result = flatten_dict(nested)
print(result)