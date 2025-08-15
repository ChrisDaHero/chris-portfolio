import math
import random

'''
Name: Chris Peña
Date: 09/10/24
Class: ISTA 130
Section Leader: Brooke Hesse
'''

"""
This homework has multiple functions which will each run and produce different results.
"""


""" 
    *********************************
    Answers to questions:
    1) 11112142
    2) 81 %
    3) 14 %
    4) 1.571
    5) 3.142
    6) 2.293
    7) 3.902
    8) 9.626
    ********************************* 
"""


# Put your function definitions below this line:


def chases(firstword, secondword):
    """
    In this function the first argument and second argument will be
    printed along with the rest of the words to make a complete sentence.
    :param firstword: The first word in the sentence will go before "chases the "
    :param secondword: Word that goes at the end of the sentence
    :return: will print the complete sentence "The WORD1 chases the WORD2"
    """
    print("The " + firstword + " chases the " + secondword)


def sum3(num1, num2, num3):
    """
    This function will sum the three arguments and then print them
    out along with the required printed text.
    :param num1: The first number
    :param num2: The second number
    :param num3: The third number
    :return: Will print "The sum of the arguments is: " then the sum of all three nums
    """
    totalsum = num1 + num2 + num3
    print("The sum of the arguments is:", + totalsum)


def forecast():
    """
    This function uses random.randrange to calculate the chance of rain
    and then prints it out as a percentage.
    :return: Will print "Chance of rain today:" and the random number.
    """
    chanceofrain = random.randrange(101)
    print("Chance of rain today:", chanceofrain, "%")


def radians(angle):
    """
    This function multiplies the angle with pi and divides it by 180 and
    then rounds it up to three places.
    :param angle: The number which will be multiplied by pi and divided by 180
    :return: Will print the subsequently rounded number of the radians
    """
    print("The angle in radians is:", round(angle * math.pi / 180, 3))


def decimal(coolnum):
    """
    This function uses math.floor to round down then subtracts with the
    decimal and rounds up three ways to get only the decimal part.
    :param coolnum: The number which will be used to get the decimal segments
    :return: Will print the decimal parts of the number only.
    """
    newNum = math.floor(coolnum)
    print("Decimal part:", round(coolnum - newNum, 3))


def erf_plus_gamma(numba):
    """
    This function rounds to three places the error of the given number
    plus the gamma of the given number and prints it out!
    :param numba: The number which will find error and gamma then added and rounded.
    :return: Will print the result text and number
    """
    print("Result:", round(math.erf(numba) + math.gamma(numba), 3))
