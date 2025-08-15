def maxkeyvalue(dictionary):
    largestkey = None
    for key in dictionary:
        v = dictionary[key]
        if largestkey == None or v > dictionary[largestkey]:
            largestkey = key
    return largestkey, dictionary[largestkey]

print(maxkeyvalue(({"a": 1, "b": 2, "c": 3})))
print(maxkeyvalue(({10: 1, 18: 2, 9: 3})))


def flatten(list):
    flatlist = []
    for value in list:
        for specific in value:
            if specific not in flatlist:
                flatlist.append(specific)
    return flatlist

print(flatten([[1, 2, 3], [4, 5, 6]]))


def counts(list):
    dictionary = {}
    for number in list:
        if number not in dictionary:
            dictionary[number] = 1
        else:
            dictionary[number] = dictionary[number] + 1
    return dictionary

print(counts([1, 2, 3, 1, 2]))