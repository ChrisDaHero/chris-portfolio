def innerThree(string):
    print(string[(len(string)-1)])

assert (innerThree("and") == "and")
assert (innerThree("cand") == "can")
assert (innerThree("candy") == "and")
assert (innerThree("candys") == "and")
assert (innerThree("12345678") == "345")
