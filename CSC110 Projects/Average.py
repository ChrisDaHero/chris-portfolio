def get_file_contents(filename):
    try:
        read = open(filename, "r")
        new = read.read()
        return new
    except FileNotFoundError:
        return None


def get_votes(string):
    splitstring = string.split()
    print(splitstring)





print(winner({"a": 1, "b": 4, "c": 3}))
print(winner({"a": 1, "b": 1, "c": 1}))



