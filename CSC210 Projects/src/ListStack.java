/**
 * Chris Peña 03/17/23
 * Project #4 Inside Stacks and Queues
 * This Java file is the ListStack which will implement the StackInterface and its
 * methods along with a copy constructor!
 */

public class ListStack implements StackInterface {
    private LinkedList stack;

    ListStack() {
        stack = new LinkedList();
    }


    /**
     * This method will add an element to the top of stack and will have a time
     * complexity of O(1)
     * @param value -- This is the integer which will be added
     */
    public void push(int value) {
        stack.addLast(value);
    }


    /**
     * This method will return and remove the top element of the stack and
     * return -1 if the stack is empty. Its time-complexity is O(N)
     * @return -- will return the top element of the stack or -1 if stack is empty
     */
    public int pop() {
        if (stack.size() != 0) {
            int poppeditem = stack.get(stack.size - 1);
            stack.removeLast();
            return poppeditem;
        }
        return -1;
    }


    /**
     * This method will return but not remove the top element of the stack and
     * return -1 if the stack is empty. Its time-complexity is O(N)
     * @return -- will return the top element of the stack or -1 if stack is empty
     */
    public int peek() {
        if (stack.size() != 0)
            return stack.get(stack.size - 1);

        return -1;
    }


    /**
     * This method will return True if the Stack is empty and False otherwise
     * and its Time Complexity is O(1)
     * @return -- will return True if size is 0 and False otherwise
     */
    public boolean isEmpty() {
        return stack.size() == 0;
    }


    /**
     * This method will return an integer which represents the size of the stack
     * and its time complexity is O(1)
     * @return -- will return an integer which is the size of the stack
     */
    public int size() {
        return stack.size;
    }


    /**
     * This method will remove all the elements of a stack and has a time complexity
     * of O(1)
     */
    public void clear() {
        stack.clear();
    }


    /**
     * This method creates and returns a string which represents the items of the stack
     * and has a time complexity of O(N)
     * @return -- will return a string of the stacks information
     */
    public String toString() {
        StringBuilder newstring = new StringBuilder("{");
        for (int i = stack.size() - 1; i > 0; i--) {
            newstring.append(stack.get(i)).append(",");
        }
        return (newstring + String.valueOf(stack.get(0)) + "}");
    }


    /**
     * Is a method that returns true if a stack equals another and false otherwise
     * and has a time complexity of O(1)
     * @param obj -- is the object which will represent a stack comparison
     * @return -- will return true if equals eachother and false otherwise
     */
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;

        ListStack other = (ListStack) obj;
        return stack.equals(other.stack);
    }


    /**
     * This is the copy constructor of the singly LinkedList!
     */
    public ListStack(ListStack e) {
        stack = new LinkedList();
        if (e.isEmpty())
            return;
        String f = e.toString().substring(1, e.toString().length() - 1);
        String[] g = f.split(",");
        for (int i = 0; i < g.length; i++) {
            this.push(Integer.parseInt(g[i]));
        }
    }


}
