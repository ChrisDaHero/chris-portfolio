"""
PracticeTest2.py

This file has functions that are like the functions hat will be on the real Test 2.
You will solving problems in Python using strings, numbers, and Python control structures

   if   if...else   elif    while    for

Programmers: Rick Mercer and Chris G. Pena
"""

# ------------------------------------------------------------------------
# ------------------------------------------------------------------------
# Precondition: Both a and b are positive integers or a and or b can be 0,
# but not both.  GCD(0, 0) is undefined. We do not have an test for GCD(0,0).


# noinspection PyPep8Naming


# noinspection PyPep8Naming
def GCD(a, b):
    """
    In mathematics, the greatest common divisor (GCD) of two or more
    integers, which are not all zero, is the largest positive integer
    that divides each of the integers. For example, GCD(2, 12) is 2.
    Euclid's solution to finding the GCD is refuted to be the first
    algorithm known to mankind. It is definitely old.
    GCD(a, b) can be computed as follows:

    while(b != 0):
    .. other = a
    .. a = b
    .. b = other % b
    a is the GCD

    GCD(378, 378) returns 378
    GCD(378, 0) returns 378
    GCD(0, 378) returns 378
    GCD(3, 2) returns 1
    GCD(22, 4) returns 2
    """
    while b != 0:
        other = a
        a = b
        b = other % b
    if a == 0:
        return b
    elif b == 0:
        return a
    elif a == b:
        return b


# Test code
assert(GCD(555, 0) == 555)
assert(GCD(22, 4) == 2)
assert(GCD(11, 9) == 1)
assert(GCD(378, 378) == 378)
assert(GCD(0, 378) == 378)
assert(GCD(30, 21) == 3)
assert(GCD(40, 4) == 4)


# ------------------------------------------------------------------------
# ------------------------------------------------------------------------
# Precondition: The argument to sequence is always a valid Python string
# and could have upper or case letters
# noinspection PyPep8Naming
def howSwedish(sequence):
    """
    ABBA is a band, they have many songs including Dancing Queen, and
    Fernando. ABBA is actually a Swedish band, so if we wanted to find
    out howSwedish a String is, we could simply find out how many times
    the String contains the substring "abba". We want to look for this
    substring in a case insensitive manner. So "abba" counts, and so
    does "aBbA". We also want to check for overlapping abba's such as
    in the String "abbAbba" that contains "abba" twice.

    In short, return the number of times 'abba' occurs in sequence as an integer

    howSwedish("ABBA a b b a") returns 1
    howSwedish("abbabba") returns 2
    howSwedish('aBbAbBa') returns 2)
    """

    abbacounter = 0
    for i in range(1, len(sequence)-1):
        newword = sequence[i - 1: i + 3]
        if newword.lower() == "abba":
            abbacounter = abbacounter + 1
    return abbacounter


# Test code
assert (howSwedish('abba') == 1)
assert (howSwedish('AbBa') == 1)
assert (howSwedish("abbaabba") == 2)
assert (howSwedish('aBbAbBa') == 2)
assert (howSwedish("ABBA a b b a") == 1)
assert (howSwedish("") == 0)
assert (howSwedish("AbAABABBaabBABAb") == 2)


# ------------------------------------------------------------------------
# ------------------------------------------------------------------------
# noinspection PyPep8Naming
def isPalindrome(sequence):
    # Write a program that decides if the argument is a palindrome
    # Assume all inputs are always in the same case, all uppercase or
    # all lowercase and have a length > 0.
    # TODO: Complete this function
    if sequence[0:] == sequence[:: -1]:
        return True
    else:
        return not True


assert(isPalindrome('abba'))
assert(not isPalindrome('AbBa'))
assert(not isPalindrome('Chris'))
assert(isPalindrome('BorroworroB'))
assert(isPalindrome('anna'))
assert(isPalindrome('kayak'))
assert(isPalindrome('racecar'))
assert(isPalindrome('amanaplanacanalpanama'))


# ------------------------------------------------------------------------
# ------------------------------------------------------------------------
# Precondition: x >= 0.0 and precision < 1.0e-10
def sqrt(x, precision):
    """
    The square root of a number be found using the using the Newton/Raphson
    method by making successful approximations until it is "close enough".
    A call to function sqrt(x)Starting begins with an approximation of x/2.0.
    Successive approximations use the formula shown below.

    app =  x / 2.0
    app =  app = (app + x / app) / 2  (approximation 2)
    app =  app = (app + x / app) / 2  (approximation 3)

    For example:

    If x = 16.0
    approximation 1 = 16.0 / 2; == 8.0
    approximation 2 = (8.0 + 16.0 / 8.0) / 2.0 which is 5.0
    approximation 3 = (5.0 + 16.0 / 5.0) / 2.0 which is 4.1
    """

    app = x / 2
    while abs(x - app * app) > precision:
        if x >= 0:
            app = (app + x / app) / 2
    return app


# Test code
number = 16.0
difference = 1.0e-8
# The next two prints should have output close to this
# Approximation 4.000000000000004
# How near? 3.552713678800501e-14
# ('Approximation', sqrt(number, difference))
# ('How near?', abs(sqrt(number, difference) ** 2 - number))
assert (abs(sqrt(16, difference) ** 2 - number) <= difference)

number = 9
difference = 1.0e-8
# (sqrt(number, difference))
# (abs(sqrt(number, difference)**2 - number))
assert (abs(sqrt(9, difference) ** 2 - number) <= difference)

number = 81.0
difference = 1.0e-8
# (sqrt(number, difference))
# (abs(sqrt(number, difference)**2 - number))
assert (abs(sqrt(81, difference) ** 2 - number) <= difference)
