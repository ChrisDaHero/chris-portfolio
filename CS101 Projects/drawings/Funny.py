
def addlist(list):
    if list == []:
        return 0
    else:
        return list[0] + addlist(list[1:])

def sum(list):
    if list == []:
        return 0
    else:
        return list[0] + addlist(list[1:])

print()