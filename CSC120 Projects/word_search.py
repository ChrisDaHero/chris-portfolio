"""
    File: word_search.py
    Author: Chris G. Peña
    Purpose: This file will search a grid for legal words collect them
    into a list and print them out.
"""


def main():
    substr, word_list = occurs_in()
    actualwordlist = horizontalwordfinder(substr, word_list)
    vertical = verticalwordfinder(substr, word_list)
    diagonal = diagonalwordfinder(substr, word_list)
    finallisst = actualwordlist + vertical + diagonal
    finallisst.sort()
    for loop in finallisst:
        print(loop)


def occurs_in():
    """
    This function will open two files read them and then turn them into listsin
    Parameters:
        No parameter here as I want to simply input a two value and turn them
        into lists.

    Returns: This function will return both lists

    """
    word_list = []
    substr = []
    initiallist = []
    lotsofwords = open(input(), "r")
    grid = open(input(), "r")
    for line in lotsofwords:
        word_list.append(line.strip("\n"))
    for g in grid:
        g = g.strip("\n")
        for specific in g:
            if specific != "":
                initiallist.append(specific)
        substr.append(initiallist)
        initiallist = []

    return substr, word_list


def horizontalwordfinder(substr, word_list):
    """
    This function will return the words found in the grid substr from the
    list word_list

    Parameters:
    substr -- is a list of lists grid of letters
    word_list -- is a list of words that are allowed

    Returns: a list of words that were found horizontally

    """
    actualwordlist = []
    for index in substr:  # this for spotting horizontal words
        for new in word_list:
            if new in ("".join(index)):
                actualwordlist.append(new)

    for epic in substr:
        reverse = [epic[:: -1]]
        # this is for spotting backwards horizontal letters
        for diff in reverse:
            for q in word_list:
                if q in ("".join(diff)):
                    actualwordlist.append(q)
    return actualwordlist


def diagonalwordfinder(substr, word_list):
    """
    This function will return the words found in the grid substr from the
    list word_list

    Parameters:
    substr -- list of lists grid of letters
    word_list -- list of words

    Returns: list of words found diagonally
    """
    count = 0
    diagonallist = []
    diagonalcount = 0
    actualwordlist = []
    while count < len(substr):
        diagonallist.append(substr[count][diagonalcount])
        # this is for spotting diagonal letters
        count += 1
        diagonalcount += 1
        for words in word_list:
            if words in ("".join(diagonallist)):
                actualwordlist.append(words)

        for words in word_list:
            reversediagonal = diagonallist[::-1]
            # this is for spotting reverse diagonal letters
            if words in ("".join(reversediagonal)):
                actualwordlist.append(words)
    return diagonallist


def verticalwordfinder(substr, word_list):
    """
    This function will return the words found in the grid substr that
    are vertical and belong in word_list.

    Parameters:
    substr -- the list of lists grid
    word_list -- the word list of legal words

    Returns: list of words found vertically
    """
    columnlist = []
    increment1 = 0
    listofvertical = []
    actualwordlist = []
    listofreverse = []
    reverselist = []
    while increment1 < len(substr[0]):
        # this is for spotting vertical words
        increment2 = 0
        brandnew = []
        while increment2 < len(substr):
            brandnew.append(substr[increment2][increment1])
            increment1 += 1
        increment2 += 1
        columnlist.append(brandnew)

    for flatten in columnlist:
        word = ""
        for new in flatten:
            word += new
        listofvertical.append(word)

    for words in word_list:
        for new in listofvertical:
            if words in new:
                actualwordlist.append(words)

    for reverseelement in columnlist:
        listofreverse.append(reverseelement)

    for reverseflatten in listofreverse:
        reverseword = ""
        for reversenew in reverseflatten:
            reverseword += reversenew
        reverselist.append(reverseword)

    for words in word_list:
        for new in reverselist:
            if words in new:
                actualwordlist.append(words)
    return actualwordlist


main()
