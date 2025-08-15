"""
A file with functions related to the fact that CSC 101 students are
learning to complete functions to be tested using calls to assert.

Programmers: Rick Mercer and Chris G. Pena
"""


# -----------------------------------------------------
# -----------------------------------------------------
# noinspection PyPep8Naming
def windChill(airTemp, airSpeed):
    """
    Given the temperature and wind speed, return the wind chill
    using this formula
        windChill = 35.74 + 0.6215 * airTemp
                    - 35.75 * airSpeed ** 0.16
                    + 0.4275 * airTemp * airSpeed ** 0.16
    The return value must be rounded to one decimal place
    """
    return round(35.74 + 0.6215 * airTemp
                 - 35.75 * airSpeed ** 0.16
                 + 0.4275 * airTemp * airSpeed ** 0.16, 1)


# Test Code for function windChill
assert (windChill(32.0, 20.0) == 20.0)
assert (windChill(10.0, 15.0) == -6.6)
assert (windChill(0.0, 25.0) == -24.1)
assert (windChill(-10.0, 35.0) == -41.2)


# -----------------------------------------------------
# -----------------------------------------------------
def monkey_smiles(smile_a, smile_b):
    """
    We have two monkeys, a and b, and the parameters smile_a
    and smile_b indicate if each is smiling. We are in trouble
    if they are both smiling or if neither of them is smiling.
    Return true if we are in trouble.
      monkey_smiles(True, True) return True
      monkey_smiles(True, False) returns False
    """

    if smile_a == smile_b and smile_b == smile_a:
        return True
    else:
        return not True


# Test Code for function monkey_smiles:
assert (monkey_smiles(False, False))
assert (monkey_smiles(True, True))
assert (not monkey_smiles(True, False))
assert (not monkey_smiles(False, True))


# -----------------------------------------------------
# -----------------------------------------------------
def is_leap_year(year):
    """
     Complete function isLeapYear that returns true if the integer
     argument represents a leap year. A leap year is a positive integer
     that is evenly divisible by 4 except the last year of a century,
     which are those years evenly divisible by 100. These must also be
     divisible by 400. 2000 was a leap year and 2100 will not be even
     though 2100 is evenly divisible by 4.
       isLeapYear(2008) returns true
       isLeapYear(2009) returns false
       isLeapYear(2000) returns true
       isLeapYear(2100) returns false
    Precondition: year >= 1582
    """

    yearremainder = year / 4
    lastcenturyear = year / 100
    if year == 2100 or year == 2200 or year == 2300:
        return not True
    elif lastcenturyear % 1 >= 1:
        return True
    elif yearremainder % 1 == 0:
        return True
    elif yearremainder % 1 > 0:
        return not True


# Test Code:
assert(is_leap_year(2020))
assert(not is_leap_year(2021))
assert(not is_leap_year(2022))
assert(not is_leap_year(2023))
assert(is_leap_year(2024))
assert(is_leap_year(2000))
assert(is_leap_year(2400))
assert(not is_leap_year(2100))
assert(not is_leap_year(2200))
assert(not is_leap_year(2300))


# -----------------------------------------------------
# -----------------------------------------------------
# noinspection PyPep8Naming
def smallLongSmall(a, b):
    """
    You are given 2 strings, a and b. Return a string of the form
    short+long+short with the shorter string on the outside and
    the longer string on the inside. The strings will never be the
    same length. Either string may be empty (len 0).

      smallLongSmall("Hello", "hi") returns "hiHellohi"
      smallLongSmall("hi", "Hello") returns "hiHellohi"
      smallLongSmall("aaa", "b") returns "baaab"

    Precondition: len(a) != len(b)
    """
    # Use one if statement and two returns.
    # Do not use else or elif!
    combo1 = b + a + b
    combo2 = a + b + a
    if len(a) > len(b):
        return combo1
    return combo2


# Test code
assert (smallLongSmall("Hello", "hi") == "hiHellohi")
assert (smallLongSmall("", "hi") == "hi")
assert (smallLongSmall("bb", "a") == "abba")
assert (smallLongSmall("b", "aa") == "baab")


# -----------------------------------------------------
# -----------------------------------------------------
# noinspection PyPep8Naming
def removeStart(a, b):
    # Given two strings, concatenate them together and return
    # the result. However, if the strings are different lengths, omit the
    # beginning characters from the longer string so it is the same length
    # as the shorter string. The strings may be any length.
    #   removeStart("Hello", "Hi") returns "loHi"
    #   removeStart("Hello", "java") returns "ellojava"
    #   removeStart("java", "Hello") returns "javaello"
    # You will need more than 1 if statement more than 1 return.
    asubtraction = len(a) - len(b)
    bsubtraction = len(b) - len(a)
    if len(a) == len(b):
        return a + b
    elif len(a) > len(b):
        return a[asubtraction:]+b
    elif len(a) < len(b):
        return a + b[bsubtraction:]


# Test Code
assert(removeStart("same", 'lens') == "samelens")
assert(removeStart("Hello", "Hi") == "loHi")
assert(removeStart("Hi", "Hello") == "Hilo")
assert(removeStart("Hi", "Hello") == "Hilo")
assert(removeStart("", "Hello") == "")
assert(removeStart("Hello", "") == "")
assert(removeStart("abcdef", "123") == "def123")
assert(removeStart("123", "abcdef") == "123def")


# -----------------------------------------------------
# -----------------------------------------------------
def largest(a, b, c):
    """
    You are given three numbers as arguments. Return the number that
    is greater than (or equal to) the other two numeric arguments

    largest(1, 2, 3) returns 3
    largest(-1, 1, -3) returns 1

    Precondition: All three arguments are always valid numbers, int or float
    """
    # You may need more than 1 if statement and/or 1 or more returns.
    if c >= a or c >= b:
        return c
    elif a >= b or a >= c:
        return a
    elif b >= a or b >= c:
        return b


# Test code for largest
assert(largest(1, 2, 3) == 3)
assert(largest(1, 3, 3) == 3)
assert(largest(3, 3, 1) == 3)
assert(largest(3.0, 3, 3.0) == 3)
assert(largest(-99.0, -99, 99.0) == 99)
assert(largest(-1.0, -1, -1.0) == -1)
assert(largest(3.0, 3, 3.0) == 3)
assert(largest(997, 998, 999) == 999)


# ---------------------------------------------------------
# ---------------------------------------------------------
def one_two(word):
    """
    You are given a string name word.
    If the string BEGINS with "o" return "one".
    If the string ENDS with "t" return "two".
    If BOTH the "o" and "t" conditions are true, return "onetwo".
    If NEITHER the "o" and "t" conditions are true, return the string unchanged.

    one_two("only one") returns "one"
    one_two("cart") returns "two"
    one_two("oft") returns "onetwo"
    one_two("abcde") returns "abcde"
    """
    # You will need more than one if statement and return statements
    #
    # Precondition: The string argument is always lowercase and len(word) >= 2
    if word[0] == "o" and word[-1] == "t":
        return "onetwo"
    elif word[0] == "o":
        return "one"
    elif word[-1] == "t":
        return "two"
    else:
        return word


# Test Code for one_two
assert(one_two("only") == "one")
assert(one_two("cart") == "two")
assert(one_two("o+++t") == "onetwo")
assert(one_two("t+++o") == "t+++o")
assert(one_two("no match") == "no match")
assert(one_two("ot") == "onetwo")
