# Tuple Stuff!!!

# Tuple Constructor
my_tuple = (2, 4, 6)
print(my_tuple)  # will print '(2, 4, 6)'
print(my_tuple[2])  # will print '6'

# A couple of edge cases:
one = (8,)  # note the comma
print(one)  # will print "(8,)"

empty = ()
print(empty)  # will print '()'

# Forbidden assignment/mutation
my_tuple = (2, 4, 6)
# my_tuple[1] = 99 will produce and error as assignment and mutation is forbidden

# Tuples as dictionary keys
alice = ("Alice", "Jones")
betty = ("Betty", "Smith")
gpa = {}
gpa[alice] = 4.0
gpa[betty] = 3.9
print(gpa)
# The above will print {('Alice', 'Jones'): 4.0, ('Betty', 'Smith'): 3.9}

# For loop example
alice = ("Alice", "Jones")
betty = ("Betty", "Smith")
gpa = {}
gpa[alice] = 4.0
gpa[betty] = 3.9
print(gpa)
for key in gpa:
    value = gpa[key]
    print(key, value)
# The above shows how to loop the key with a tuple!

# Tuples have unusual uses and syntax
(a, b) = (3, 5)
print(a)  # will print '3'
print(b)  # will print '5'

# One convenient use of tuples
L = ["hello", "world", "all"]
for index, value in enumerate(L):
    print(index, value)

# and
D = {"Alice": 27, "Bob": 93}
for name, age in D.items():
    print(name, age)

# What's good for the left is good for the right(?)
a, b = 3, 5  # Note the lack of parenthesis on either side
print(a)  # will print  '3'
print(b)  # will print  '5'


# Tuple return values => "multiple return values"
def low_high(x, y):
    if x < y:
        return x, y
    else:
        return y, x


small, big = low_high(4, 2)
print(small, big)             # prints "2, 4"

small, big = low_high(1, 5)
print(small, big)             # prints "1, 5"


def odds_evens(numbers):
    odds = []
    evens = []
    for num in numbers:
        if num % 2 > 0:
            odds.append(num)
        if num % 2 == 0:
            evens.append(num)
    return odds, evens


print(odds_evens([2, 6, 1, 5, 10, 15]))    # returns two lists one is odd the other even


# Variable-length parameter list
# Sometimes you want to handle a variable number of parameters E.g., print.
def print_parameters(*values):
    print(values)


print_parameters(1, 2)
print_parameters(5, 6, 7)
print_parameters()


def maximize(*Values):
    max = 0
    if Values == ():
        return None
    for value in Values:
        if value > max:
            max = value
    return max


assert maximize(1) == 1
assert maximize(3, 1) == 3
assert maximize(2, 4, 6) == 6
assert maximize() == None


def diction_2_tuples(dictionary):
    newtuple = []
    for key in dictionary:
        value = dictionary[key]
        newtuple.append(key)
        newtuple.append(value)
    return newtuple


def tuples_2_diction(tuples):
    newdict = {}
    for value in tuples:
        newdict[value[0]] = value[1]
    return newdict


