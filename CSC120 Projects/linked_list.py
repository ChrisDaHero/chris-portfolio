class Node():
    def __init__(self, name):
        """
        This function will initialize _name to name, _friends to the
        linked list and _next to None

        Parameters:
            This function has no parameters

        Returns: This function will not return anything as its purpose is to
        initialize
        """
        self._name = name
        self._friends = LinkedList()
        self._next = None

    def add_friend(self, node):
        """
        This function will add the node to _friends which contains
        LinkedList

        Parameters:
            node -- This is the node which will be will be added to
            the list

        Returns: This function will not return anything as its purpose
        is to add the node to _friends

        """
        self._friends.add(node)


class LinkedList():
    def __init__(self):
        """
        This function will initialize the head of the linked list.

        Parameters:
            This function has no parameters

        Returns: This function will not return anything as its purpose is to
        initialize the head of the linked list
        """
        self._head = None

    def is_empty(self):
        """
        This function will return a Boolean indicating whether or not the
        list contains any nodes

        Parameters:
            This function has no parameters

        Returns: This function will return a Boolean indicating whether
        or not the list contains any nodes
        """
        return self._head == None

    def add(self, node):
        """
        This function will make sure to have the next node in the linked list
        be the head of the list once something is added.

        Parameters:
            node -- this is the node which will become the head of the
            linked list

        Returns: does not return anything instead making sure the next
        node becomes the next head
        """
        node._next = self._head
        self._head = node

    def sort(self):
        """
        This function will sort the linked list in descending order by
        _count

        Parameters:
            This function has no parameters

        Returns: a sorted linked list in descending order
        """
        sortedlist = LinkedList()
        if self._head != None and self._head._next != None:
            while self._head != None:
                new = self._head
                self._head = new._next
                if sortedlist._head == None or sortedlist._head._name >= \
                        new._name:
                    sortedlist.add(new)
                else:
                    n2 = sortedlist._head
                    while n2 != None:
                        if n2._next == None or n2._next._name >= new._name:
                            new._next = n2._next
                            n2._next = new
                            break
                        n2 = n2._next
            self._head = sortedlist._head