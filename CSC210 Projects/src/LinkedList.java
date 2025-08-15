/**
 * Chris Peña 03/17/23
 * Project #4 Inside Stacks and Queues
 * This Java file is the Singly Linked List which will be used as the data structure
 * in stacks and queues
 */

public class LinkedList {
    private class Node {
        private int data;
        private Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head = null;
    private Node tail = null;
    public int size = 0;

    /**
     * This method will add the integer at the tail end of the linked list
     * @param data -- This parameter is the integer which will be added "last" in the list
     * This will not return anything
     */
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    /**
     * The method will return the last object of the linked list or the "last".
     * @return -- this will return the tail data.
     */
    public int getLast() {
        return tail.data;
    }

    /**
     * This method will return the data located at the int idx index of the linked list.
     * @param idx -- This is the index which will be used to "get" the item located at that
     *            index
     * @return -- will return the item located at the index of the linked list
     */
    public int get(int idx) {
        Node p = head;
        for (int i = 0; i < idx; i++)
            p = p.next;
        return p.data;
    }

    /**
     * This method will "remove" the last item in the linked list
     */
    public void removeLast() {
        if (head != tail) {
            Node p = head;
            while (p.next != tail) {
                p = p.next;
            }
            tail = p;
            tail.next = null;
        } else {
            head = tail = null;
        }
    }

    /**
     * This method will simply return the size of the linked list
     * @return -- will return the size of the linked list
     */
    int size() {
        return size;
    }

    /**
     * This method will clear and or delete all of the items from the linked list
     */
    public void clear() {
        head = null;
        tail = null;
        size = 0;

    }

    /**
     * This method will remove an indexed item from the linked list
     * @param index -- This is the index of the item you want to remove from the linked list
     */
    public void remove(int index) {
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            head = head.next;
        }
        current.next = current.next.next;
        size--;
    }
}
