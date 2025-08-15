/**
 * Chris Peña 03/17/23
 * Project #4 Inside Stacks and Queues
 * This Java file is the ArrayStack which will implement the StackInterface and its
 * methods along with a copy constructor!
 */

public class ArrayStack implements StackInterface
{
    private DynamicArray stack;

    ArrayStack()
    {
        stack = new DynamicArray();

    }

    /**
     * This method will add an element to the top of stack and will have a time
     * complexity of O(1).
     * @param value -- This is the integer which will be added
     */
    public void push(int value)
    {
        stack.add(value);
    }

    /**
     * This method will return and remove the top element of the stack and
     * return -1 if the stack is empty. Its time-complexity is O(1)
     * @return -- will return the top element of the stack or -1 if stack is empty
     */
    public int pop() {
        if (stack.size() != 0) {
            int poppeditem = stack.get(stack.size);
            stack.remove(stack.size);
            return poppeditem;
        }
        return -1;
    }

    /**
     * This method will return but not remove the top element of the stack and
     * return -1 if the stack is empty. Its time-complexity is O(1)
     * @return -- will return the top element of the stack or -1 if stack is empty
     */
    public int peek() {
        if (stack.size() != 0)
            return stack.get(stack.size());

        return -1;
    }

    /**
     * This method will return True if the Stack is empty and False otherwise
     * and its Time Complexity is O(1)
     * @return -- will return True if size is 0 and False otherwise
     */
    public boolean isEmpty() {return stack.size() == 0;}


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
     * of O(N)
     */
    public void clear() {
        for (int i = 0; i <= stack.size(); i++)
        {
            stack.remove(i);
        }

    }

    /**
     * This method creates and returns a string which represents the items of the stack
     * and has a time complexity of O(N)
     * @return -- will return a string of the stacks information
     */
    public String toString(){
        StringBuilder newstring = new StringBuilder("{");
        for (int i = stack.size() - 1; i > 0; i--)
        {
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
    public boolean equals(Object obj){
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;

        ArrayStack other = (ArrayStack) obj;
        return stack.equals(other.stack);

    }


    /**
     * This method will return a specific object which is located at the index
     * @param index -- the index in which this method will "get"
     * @return -- will return the object located at the index of the array
     */
    public int get(int index)
    {
        return this.stack.get(index);
    }


    /**
     * This is the copy constructor of the DynamicArray!
     */
    public ArrayStack(ArrayStack e) {
        stack = new DynamicArray();
        for (int i = 0; i < e.size(); i++)
            this.push(e.get(i));
    }
}


