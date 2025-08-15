def largest_key_value(dictionary):
    key_of_largest = None
    for k in dictionary:
        print(k)
        v = dictionary[k]
        print(v)
        if key_of_largest == None or v > dictionary[key_of_largest]:
            key_of_largest = k
    return key_of_largest, dictionary[key_of_largest]





print(largest_key_value({'a': 1, 'c': 3, 'b': 2}))