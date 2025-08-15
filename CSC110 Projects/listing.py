"""
Chris Gerardo Peña
chrispea@email.arizona.edu
CSC 110/002
Project 4
"""


def second_largest(numbers):
    largest = 0
    secondbiggest = 0
    for number in range(len(numbers)):
        if numbers[number] > largest:
            secondbiggest = largest
            largest = numbers[number]
        elif numbers[number] > secondbiggest:
            secondbiggest = numbers[number]
    return secondbiggest


def between(numbers, lower, upper):
    newstring = []
    count = 0
    while count < len(numbers):
        if numbers[count] >= lower and numbers[count] <= upper:
            newstring.append(numbers[count])
        count = count + 1
    return newstring


def no_duplicates(numbers):
    result = []
    for number in numbers:
        if number not in result:
            result.append([number])
    return result


def del_duplicate_adjacents(numbers):
    increment = 1
    while increment < len(numbers):
        if numbers[increment] == numbers[increment - 1]:
            del numbers[increment]
            increment = increment - 1
        increment = increment + 1


def sum_sublists(lists):
    finallist = []
    for L in lists:
        value = 0
        for number in L:
            value = value + number
        finallist.append(value)
    return finallist


def flatten(lists):
    finallist = []
    for multiplelists in lists:
        for numbers in multiplelists:
            finallist.append(numbers)
    return finallist


def is_median(number, target):
    b4target = 0
    aftertarget = 0
    counter = 0
    if target not in number:
        return False
    while counter < len(number):
        if number[counter] < target:
            b4target = b4target + 1
        elif number[counter] > target:
            aftertarget = aftertarget + 1
        counter = counter + 1
    if b4target <= aftertarget:
        return True
    else:
        return False


print(is_median([1, 2, 2, 4, 5], 2))


def differences(numbers):
    counter = 0
    finallist = []
    if len(numbers) == 1:
        return []
    while counter < len(numbers) - 1:
        finallist.append(numbers[counter + 1] - numbers[counter])
        counter = counter + 1
    return finallist


def odd_or_evens(numbers):
    oddlist = []
    evenlist = []
    counter = 0
    while counter < len(numbers):
        if numbers[counter] % 2 > 0:
            oddlist.append(numbers[counter])
        elif numbers[counter] % 2 == 0:
            evenlist.append(numbers[counter])
        counter = counter + 1
    if len(oddlist) > len(evenlist):
        return oddlist
    else:
        return evenlist


def running_total(numbers):
    finallist = []
    index = 0
    for iteration in numbers:
        index = index + iteration
        finallist.append(index)
    return finallist


def comma_separated(numbers):
    final = ""
    count = 0
    newfinal = ""
    if len(numbers) == 1:
        return final + str(numbers[0])
    elif len(numbers) == 0:
        return ""
    else:
        while count < len(numbers) - 1:
            final = final + str(numbers[count]) + "," + " "
            count = count + 1
            newfinal = final + str(numbers[-1])
        return newfinal
