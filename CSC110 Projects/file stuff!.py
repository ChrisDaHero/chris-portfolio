"""
Notes on File Stuff!!!
"""

# Demo: Program that prints its current working directory
import os
cwd = os.getcwd()
print(cwd)
# Gives full explanation of where current directory is!!!!

# Let's create a file with python!!!
# It must "write" the file
# It must/should "close" this file!
f = open("abc.txt", "w")
f.write("hello\neveryone")
f.close()

# IMPORTANT DETOUR the "\n" is the newline character!
# print("hello\nworld")
# The above prints "hello world" with the second word after \n will be on a newline!!

# READING A FILE
"""
 * The program must open the file "for reading".
 * It must "write" to the file
 * It must/should "close" this file.
"""
# Example to reading a file below...
f = open("abc.txt", "r")  # abc.txt is file's name,
                          # "r" indicates its for "r"eading!!!
s = f.read() # This gets contents of file 'f'
print(s)

# EXCEPTIONS
"""
# Programs can "throw" or "raise" exceptions when they encounter an erroneous
situation. E.g.,
 * Using a key that isn't in a dictionary
 * Using an index that is out of range
 * Dividing by zero
 * Accessing the values of a variable that hasn't been assigned to and,
 * Try to use files in erroneous ways.
    * Trying to open a file and read a file that doesn't exist
    * Trying to write a file opened for reading.
"""
# Exceptions crash the program unless "caught"
# The code below actually shows the problem with the crash and "catches" it!
"""
f = open("blah.txt", "r")
VERSUS
try:
    f = open("blah.txt", "r")
except:
    print("oops!")
print("got here!")
"""

# Selectively catching exceptions
try:
    f = open("blah.txt", "r")
    # print( 3 / 0 )
except FileNotFoundError:  # only catch this exception kinds
    print("oops!")
print("got here!")

# Exceptions are actually Python values!
# It can even catch and print it
try:
    f = open("blah.txt", "r")
except FileNotFoundError as e:
    print("Error Message:", e )
print("got here!")
