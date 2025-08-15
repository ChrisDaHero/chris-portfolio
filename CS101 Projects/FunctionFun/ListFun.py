"""
This file has four functions related by the fact that CSC 101
is learning to write functions that process Python lists.

Programmers: Rick Mercer and Chris G. Pena
"""


# Precondition: aList elements are all the same type
# noinspection PyPep8Naming
def pairs(aList):
    """
    Return the number of times a pair occurs in a list.
    A pair is any two consecutive list elements that are
    equal. The list may be empty or have only one element,
    in these two cases, return 0.
    """
    # TODO: Complete this function
    paircount = 0
    for index in range(len(aList) - 1):
        if aList[index] == aList[index + 1]:
            paircount += 1
    return paircount


assert (pairs([]) == 0)
assert (pairs(['a']) == 0)
assert (pairs(['a', 'a']) == 1)
assert (pairs(['a', 'a', 'a']) == 2)
assert (pairs(['a', 'b', 'a', 'c', 'a']) == 0)
assert (pairs([1, 1, 1]) == 2)
assert (pairs(["one", "one", "two", "two"]) == 2)
assert (pairs(["one", 2, 3 > 4, "one"]) == 0)
#####################################################################


# Precondition: aList elements are all the same type
# noinspection PyPep8Naming
def howMany(aList, element):
    """
    Return how many occurrences of element are found in aList, which could be 0.
    """
    elementcounter = 0
    for index in range(len(aList)):
        if element == aList[index]:
            elementcounter = elementcounter + 1
    return elementcounter


assert(howMany([], 99) == 0)
assert(howMany([1, 2, 3], 1) == 1)
assert(howMany([1, 2, 3], 3) == 1)
assert(howMany([1, 2, 3], 99) == 0)
assert(howMany(['Chris', 'Kim', 'Devon', 'Chris'], 'Chris') == 2)
assert(howMany([1.5, 1.6, 1.5, 1.6], 1.5) == 2)
assert(howMany([1.5, 1.6, 1.5, 1.6], 1.6) == 2)
#####################################################################


# Precondition: aList elements are all the same type
# noinspection PyPep8Naming
def exists(aList, element):
    """
    Return True if element is found anywhere in aList
    or False if element is not found in aList.
    """
    for index in range(len(aList)):
        if element == aList[index]:
            return True
    return False


assert (exists([1, 2, 3], 1))
assert (exists([1, 2, 3], 2))
assert (exists([1, 2, 3], 3))
assert (not exists([1, 2, 3], 4))
assert (exists(['a', 'bc', 'def'], 'def'))
assert (exists(['a', 'bc', 'def'], 'a'))
assert (not exists(['a', 'bc', 'def'], 'XYZ'))
#####################################################################


# Precondition: aList elements are all the same type
# noinspection PyPep8Naming
def isSorted(aList):
    """
    Return True if the array elements are in sorted in ascending
    order or False if any element is not in order. Sorted means every
    element is less than or equal to the element in the next index.
       aList[index] <= aList[index + 1]
    """
    sortedaList = sorted(aList)
    for index in range(len(aList)):
        if aList == sortedaList:
            return True
        else:
            return False


assert (isSorted(['a', 'a', 'b', 'b']))
assert (isSorted([1, 2, 3]))
assert (isSorted([1.1, 1.2, 1.3, 1.4]))
assert (not isSorted([1, 2, 1]))
assert (not isSorted(['a', 'b', 'c', 'd', 'c']))
assert (not isSorted(['a', 'A']))  # Upper case letters < uppercase
#####################################################################
