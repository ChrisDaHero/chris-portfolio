from linked_list import LinkedList, Node

def main():
    file = open(input("Input file: "), "r")
    dictionary = {}
    namedict(file, dictionary)
    linkedlist = LinkedList()
    addednode(dictionary, linkedlist)
    firstfriend = input("Name 1: ")
    secondfriend = input("Name 2: ")
    if_friends = are_friends(dictionary, firstfriend, secondfriend)
    if if_friends == True:
        firstfriendship = friends(linkedlist, firstfriend)
        friendoffriend = friend_of_friends(linkedlist, secondfriend, firstfriendship)
        if friendoffriend._head != None:
            friendoffriend.sort()
            print("Friends in common:")
            new = friendoffriend._head
            while new != None:
                print(new._name)
                new = new._next


def namedict(file, dictionary):
    for eachline in file:
        specificname = eachline.strip("\n\t").split()
        if specificname[0] not in dictionary:
            dictionary[specificname[0]] = []
        if specificname[1] not in dictionary[specificname[0]]:
            dictionary[specificname[0]].append(specificname[1])
        if specificname[1] not in dictionary:
            dictionary[specificname[1]] = []
        if specificname[0] not in dictionary[specificname[1]]:
            dictionary[specificname[1]].append(specificname[0])


def addednode(dictionary, linkedlist):
    for specificname in dictionary:
        linkedlist.add(Node(specificname))
    for specificname in dictionary:
        new = linkedlist._head
        while new._specificname != specificname:
            new = new._next
        for fellow in dictionary[specificname]:
            new.add_friend(Node(fellow))


def friends(linkedlist, name):
    newlist = []
    new = linkedlist._head
    while new._head != name:
        new = new._next
    new = new._friends._head
    while new != None:
        newlist.append(new._name)
        new = new._next
    return newlist


def friend_of_friends(linkedlist, friendname, listoffriends):
    friendsoffriends = LinkedList()
    new = linkedlist._head
    while new._friendname != friendname:
        new = new._next
    new = new._friendname._head
    while new != None:
        if new._name in listoffriends:
            friendsoffriends.add(Node(new._name))
        new = new._next
    return friendsoffriends


def are_friends(dictionary, firstfriend, secondfriend):
    if firstfriend not in dictionary:
        print("ERROR: Unknown person " + firstfriend)
        return False
    if secondfriend not in dictionary:
        print("ERROR: Unknown person " + secondfriend)
        return False
    return True


main()