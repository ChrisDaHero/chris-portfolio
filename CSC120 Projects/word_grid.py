"""
    File: word_grid.py
    Author: Chris G. Peña
    Purpose: This file will use a random number generator to create a grid of
    randomly generated lower-case letters and then print out the grid of
    letters one row per line.
    CSC 120, 001 , Fall 2022
"""
import random


def init():
    """
    This function will read in the value of three different parameters two of
    which are input and one of which is a random seed value.

    Parameters:
        This function has no parameters instead it will be called later
        on inside the project.

    Returns: This function will return grid_size which is an integer
    which will be used in later functions.

    """
    import random
    grid_size = int(input())
    seed_value = input()
    random.seed(seed_value)
    return grid_size


def make_grid(grid_size):
    """
    This function will loop through and gather a set amount of random letters
    based off of the size of "grid_size" and will append into a list which
    will then be looped through as well creating a list of lists which will
    be returned

    Parameters:
        grid_size -- This parameter will be used as a unit of measurement which
        will dictate the size of the grid

    Returns: This function will return a list of lists of length and width
    dictated by grid_size
    """
    alphabet = "abcdefghijklmnopqrstuvwxyz"
    firstlist = []  # This is where the initial letters will be appended to
    finallist = []
    # This is where the final list of lists will be appended to
    count = 0

    while count < grid_size * grid_size:
        letters = alphabet[random.randint(0, 25)]
        # This will produce a random letter in "alphabet"
        count = count + 1
        firstlist.append(letters)

    if grid_size > 0:
        for i in range(0, len(firstlist), grid_size):
            # This loop will iterate and append from "firstlist"
            finallist.append(firstlist[i: i + grid_size])
    return finallist


def print_grid(grid):
    """
    This function will loop through "grid" and make sure to print the values
    located inside the list of list one line at a time.
    Parameters:
        grid -- This parameter represents the list of lists and will be looped
        through and joined
    Returns: This function returns the values found within "grid" printing them
    one line at a time and joining them with a "," between them
    """
    for i in grid:
        print(",".join(i))


def main():
    """
    This function will gather everything into one function which will
    print a grid oF the previous function "make_grid" based off of an
    inputed grid_size and inputed seed value.
    Parameters:
        This function does not hold a parameter instead it will call
        from previous functions
    Returns: This function will return a grid of random letters dictated
    with a grid size and value from the print_grid function and print it.
    """
    print_grid(make_grid(init()))


main()
