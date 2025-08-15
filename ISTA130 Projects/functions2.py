import math
"""
Name: Chris Peña
Date: 09/10/24
Class: ISTA 130
Section Leader: Brooke Hesse
"""

"""
This homework has multiple functions which will each run and produce different results.
"""


def print_word(integer, word):
    """
    This function will print out the times you want to print the word along
    with an arrow and the word using a for loop
    :param integer: The amount of times the word will be printed
    :param word: The word that will be printed
    :return: Will print out word multiple times in this format int -> word
    """
    for x in range(1, integer + 1):
        print(str(x) + " --> " + word)


def bacteria(minutes, currbacteria):
    """
    This function will simulate the bacteria growth depending on how many
    minutes you choose to include and the bacteria you choose to grow.
    :param minutes: The minutes you start with in the function
    :param currbacteria: The amount of times your bacteria will grow
    :return: Will print out currbacteria amount of times showing growth in time and bacteria
    """
    bactval = 2
    minval = minutes
    for x in range(1, currbacteria + 1):
        print("after " + str(minutes) + " minutes:  " + str(bactval) + " bacteria")
        minutes += minval
        bactval *= 2


def convert_to_copper(goldpiece, silverpiece, copperpiece):
    """
    This function takes three parameters and prints out the pieces of "money" you have
    and then using the standard conversion rates converts it all to copper and prints out the value.
    :param goldpiece: Highest piece it takes 10 silver or 50 copper to equal one gold
    :param silverpiece: Middle piece 10 silver becomes one gold and 5 copper becomes one silver
    :param copperpiece: Lowest value all converts to a higher value
    :return: Prints out how many pieces you have and its total conversion to copper.
    """
    newsilverpiece = silverpiece + goldpiece * 10
    newcopperpiece = copperpiece + newsilverpiece * 5
    print(str(goldpiece) + " gp, " + str(silverpiece) + " sp, " + str(copperpiece) +
          " cp converted to copper is: " + str(newcopperpiece) + " cp")


def convert_from_copper(copperpiece):    # 5 copper = 1 silver, 10 silver = 1 gold
    """
    A slightly different version of the previous function which takes one value
    and converts it out to gold silver and whatever remaining copper pieces you may have left.
    :param copperpiece: The starting amount of copper you have which will be converted to higher amounts
    :return: Will print out the new amounts of gold, silver and copper you have after conversion.
    """
    gp = 0
    sp = 0
    cp = 0
    for x in range(copperpiece):
        cp += 1
        if cp == 5:
            sp += 1
            cp = 0

        if sp == 10:
            gp += 1
            sp = 0

    print(str(copperpiece) + " copper pieces is: " + str(gp) + " gp, " + str(sp) + " sp, "
          + str(cp) + " cp")


def repeat_word(word, rows, repeats):
    """
    Will take a word row and repeat value and repeat that word over the amount of rows
    :param word: The word that will be repeated
    :param rows: The amount of rows you want this word repeated
    :param repeats: The amount of times you want the word repeated in one row
    :return: Will print out the repeated word a "repeats" amount of times of a "rows" amount of rows.
    """
    for x in range(0, rows):
        print(word * repeats)


def text_triangle(length):
    """
    Will print out a text triangle of X over a dedicated amount of times.
    :param length: The length of the triangle
    :return: Will print out the triangle over a length amount of rows increasing the amount of x's in each row
    """
    for x in range(1, length):
        print("X" * x)
    print("X" * length)


def surface_area_of_cylinder(radius, height):
    """
    Given a radius and height of a cylinder this function will print out the surface area.
    :param radius: The given radius
    :param height: The given height
    :return: Will print out the radius and height along with a surface area.
    """
    coolsurfacearea = 2 * math.pi * radius ** 2 + 2 * math.pi * radius * height
    print("The surface area of a cylinder with radius " + str(radius) + " and height "
          + str(height) + " is " + str(coolsurfacearea))


def tree_height(a, c):
    """
    Given an "a" and "c" value which represents the parts of the equation a^2 + b^2 = c^2
    will calculate will b will be in this hypothetical equation
    :param a: The "a" value of the equation
    :param c: The "c" value of the equation
    :return: Will print out the kite string "c", the distance "a" then finally the calculated
    height "b".
    """
    print("Kite string: " + str(c))
    print("Distance: " + str(a))
    print("Height: " + str(math.sqrt(c ** 2 - a ** 2)))
