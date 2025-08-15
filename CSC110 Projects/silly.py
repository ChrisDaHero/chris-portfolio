def silly():
    """
    This function makes sure to print all of the contents found within the
    file!!
    :return:
    """
    new = open("silly.py", "w")
    new.write("this\nis\nreally\nsilly")
    new.close()

brandnew = open("silly.py", "r")
newnew = brandnew.read()
print(newnew)


def print_file_length(filename):
    oof = "oof"

