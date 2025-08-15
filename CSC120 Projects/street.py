"""
    File: street.py
    Author: Chris G. Peña
    Purpose: This assignment will prompt the user for a one line specification
    of a city street and then will print a simple ASCII rendering of it!
    CSC 120, 001 , Fall 2022
"""


def main():
    x = input("Street: ")
    x = x.split()
    height = maximumheight(heights(x, [])) + 1
    width = find_width(x)
    print("+" + ("-" * width) + "+")
    newlist = analyzelist(x, [], height)
    newlist = newgrid(newlist, [])
    print(iteratelist(newlist, "", height))
    print("+" + ("-" * width) + "+")


def heights(oldlist, newlist):
    """
    This function will take a list of the street objects and will append the
    height of each object into a "newlist"!
    Parameters:
     oldlist -- This parameter represents a list of all the street objects
     into one list.
     newlist -- This parameter is the newlist in which the heights of the
     street objects will be appended to.
    Returns: This function returns the list of the objects heights.
    """
    if not oldlist:
        return newlist
    else:
        if oldlist[0][0] == "p":
            newlist.append(int(5))
            return heights(oldlist[1:], newlist)
        elif oldlist[0][0] == "e":
            newlist.append(int(1))
            return heights(oldlist[1:], newlist)
        else:
            y = oldlist[0].split(":", 1)
            y = y[1].split(",")[1]
            newlist.append(int(y))
            return heights(oldlist[1:], newlist)


def maximumheight(oldlist):
    """
    This function recursively finds the biggest height in a list
    Parameters:
     oldlist -- This paramater holds a list of heights that
     correlate with the heights of the street objects
    Returns: The biggest height inside the list
    """
    if not oldlist:
        return 0
    else:
        if oldlist[0] > maximumheight(oldlist[1:]):
            return oldlist[0]
        else:
            return maximumheight(oldlist[1:])


def find_width(oldlist):
    """
    This function takes a list of the street objects and finds the
    width of all the objects as one huge object to find how long
    the width of the ASCII drawing should be.
    Parameters:
     oldlist -- This parameter is a list of all the ASCII
     representation of the objects on the street.
    Returns: The total width of the drawing found by adding
    all the objects together into one.
    """
    if not oldlist:
        return 0
    else:
        y = oldlist[0].split(":", 1)
        return int(y[1].split(",")[0]) + find_width(oldlist[1:])


def createbuilding(width, height, block, newstring, maxheight):
    """
    This function will create a building recursively making sure
    that each row creates a new string with the correct amount
    of "block" and also will make sure that the buildings height
    is accounted for when dealing with the height of the total
    area creating space in between when needed
    Parameters:
     width -- The total width of the building that will be created
     height -- The total height of the building that will be created
     block -- The "building material" or the string that will make
     up the floors of the building
     newstring -- The string that represent the building as a whole
     maxheight -- This is the check for the maximum height of the
     objects found in the street
    Returns:
    """
    if height != maxheight:
        newstring += " " * width + "\n"
        return createbuilding(width, height, block, newstring, maxheight - 1)
    else:
        if height == 1:
            newstring += (block * width)
            return newstring
        else:
            newstring += (block * width + "\n")
            return \
                createbuilding\
                    (width, height - 1, block, newstring, maxheight - 1)


def build_park(width, leavesoftree, necessaryheight, newstring, height):
    """
    This function builds a park recursively making sure that
    the park does not become taller than the height of the park
    and that the leaves on the tree are represented with the
    correct width and height as an object
    Paramters:
     width -- The total width of the park created
     leavesoftree -- The representation of the "leaves" of the tree
     found within the park as a string
     necessaryheight -- This parameter represent the required height of
     any park to be created
     newstring -- This is the string that will return the final creation
     height -- This represents the total height of all the objects
     found on the street (the string representation)
    Returns: A drawing representing a park.
    """
    if height != necessaryheight:
        newstring += " " * width + "\n"
        return build_park\
            (width, leavesoftree, necessaryheight, newstring, height - 1)
    else:
        half = width // 2
        if necessaryheight == 1:
            newstring += ((" " * half) + "|" + (" " * half))
            return newstring
        if necessaryheight == 2:
            newstring += ((" " * half) + "|" + (" " * half) + "\n")
            return build_park\
                (width, leavesoftree, necessaryheight - 1,
                 newstring, height - 1)
        if necessaryheight == 3:
            newstring += (" " * (half - 2)) + \
                         (leavesoftree * 5) + (" " * (half - 2)) + "\n"
            return build_park\
                (width, leavesoftree, necessaryheight - 1,
                 newstring, height - 1)
        if necessaryheight == 4:
            newstring += (" " * (half - 1)) + \
                         (leavesoftree * 3) + (" " * (half - 1) + "\n")
            return build_park\
                (width, leavesoftree, necessaryheight - 1,
                 newstring, height - 1)
        else:
            newstring += ((" " * half) + leavesoftree + (" " * half) + "\n")
            return build_park\
                (width, leavesoftree, necessaryheight - 1,
                 newstring, height - 1)


def protoemptylot(width, extra, newstring, height):
    """
    This function will create an empty lot recursively given the
    paramaters above.
    Parameters:
     width -- This is the width of the empty lot
     extra -- This is the string that is repeated in the empty lot
     newstring -- This is the string that returns the drawing
     height -- This represents the total height of all the objects
     found on the street (the string representation)
    Returns: The representation of an empty lot on street
    """
    if height > 1:
        newstring += " " * width + "\n"
        return protoemptylot(width, extra, newstring, height - 1)
    else:
        if width < len(extra):
            newstring += extra[0:width]
            return newstring
        else:
            newstring += extra
            return protoemptylot(width - len(extra), extra, newstring, height)


def finalemptylot(lot):
    """
    This will create the final representation of an empty lot
    by converting the underscores inside "lot" to just
    whitespaces
    Parameter:
     lot -- This is the string representation of the lot which
     will converted within this function
    Returns: A processed and final empty lot string
    """
    if lot == "":
        return ""
    else:
        if lot[0] == "_":
            return " " + finalemptylot(lot[1:])
        else:
            return lot[0] + finalemptylot(lot[1:])


def analyzelist(oldlist, newlist, height):
    """
    This function will go through a list of the representations
    of objects on the street and will append the object that
    comes up "either a b or p object" into a newlist
    Parameters:
     oldlist -- The list of the representations of the objects
     found on the street
     newlist -- The empty list that will be appended to
     height -- The max height of the street
    Returns: The newlist containing the required objects that
    were appended to it
    """
    if not oldlist:
        return newlist
    else:
        x = oldlist[0].split(":", 1)
        y = x[1].split(",")
        if x[0] == "b":
            newlist.append\
                (createbuilding(int(y[0]), int(y[1]), y[2], "", height))
            return analyzelist(oldlist[1:], newlist, height)
        elif x[0] == "p":
            newlist.append(build_park(int(y[0]), y[1], 5, "", height))
            return analyzelist(oldlist[1:], newlist, height)
        else:
            newlist.append\
                (finalemptylot(protoemptylot(int(y[0]), y[1], "", height)))
            return analyzelist(oldlist[1:], newlist, height)


def newgrid(oldlist, newlist):
    """
    This function will in essence create a grid by splitting up
    each object on the street and adding a "newline" to get each
    object into its own line

    Parameters
     oldlist -- The list of all objects on the street
     newlist -- The new list where the split and newline objects
     will get appended to
    Returns: A 2-D list of the streets objects
    """
    if not oldlist:
        return newlist
    else:
        newlist.append(oldlist[0].split("\n"))
        return newgrid(oldlist[1:], newlist)


def createcolumn(alist, num):
    """
    This function will return a concatenation from the elements
    inside alist which is a 2-D list
    Parameters:
     alist -- The 2-D list which will be concatenated
     num -- The integer which represents an index of the 2-D list
    Returns: A string which holds the concatenated elements found
    within alist
    """
    if not alist:
        return ""
    else:
        return alist[0][num] + createcolumn(alist[1:], num)


def iteratelist(finallist, finalstring, index):
    """
    This function will iterate through the 2-D list to and concatenate
    the items of each row and include that into an empty string.
    Parameters:
     finallist -- the 2-D list that represents the street objects on
     the street
     finalstring -- the empty string that will be added and returned
     index -- height index of the streets objects
    Returns: The final image with all the objects on the street and proper
    border with proper height
    """
    if index == 1:
        finalstring += "|" + createcolumn(finallist, -index) + "|"
        return finalstring
    else:
        finalstring += "|" + createcolumn(finallist, -index) + "|" + "\n"
        return iteratelist(finallist, finalstring, index - 1)


main()
