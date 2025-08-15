# Dictionary Stuff

def count_value(numbers):
    """
    Counting Things
    :param numbers:
    :return:
    """
    counters = {}
    for num in numbers:
        if num in counters:
            counters[num] = counters[num] + 1
        else:
            counters[num] = 1
    return counters


values = [10, 20, 10, 30, 10]
result = count_value(values)
print(result)


def group(words):
    """
    Grouping Things
    :param words:
    :return:
    """
    by_length = {}
    for word in words:
        key = len(word)
        if key not in by_length:
            by_length[key] = []
        by_length[key].append(word)
    return by_length


values = ["dog", "dog", "cat", "cat", "hamster", "hamster"]
result = group(values)
print(result)


def transpose(table):
    result = {}
    for name in table:
        zip = table[name]
        if zip not in result:
            result[zip] = []
        result[zip].append(name)
    return result

assert transpose( { "Alice": 54981, "Bob": 75080, "Carol": 75080 } ) == { 54981: ["Alice"], 75080: ["Bob", "Carol"] }


def inverse(original):
    result = {}
    for zip in original:
        names = original[zip]
        for name in names:
            result[name] = zip
    return result

assert inverse({ 54981: ["Alice"], 75080: ["Bob", "Carol"] } ) == { "Alice": 54981, "Bob": 75080, "Carol": 75080 }


        
