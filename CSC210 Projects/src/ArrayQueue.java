/**
 * Chris Peña 03/17/23
 * Project #4 Inside Stacks and Queues
 * This Java file is the ArrayQueue which will implement the QueueInterface and its
 * methods along with a copy constructor!
 */

public class ArrayQueue implements QueueInterface{

    private DynamicArray queue;

    ArrayQueue()
    {
        queue = new DynamicArray();
    }

    /**
     * This method will add an element to the back of the queue and has a time
     * complexity of O(1)
     * @param value -- This is the integer which will be added to the queue
     */
    public void enqueue(int value) {queue.add(value);}


    /**
     * This method will remove and return the top of the queue if the queue has a
     * size greater than 0 and -1 otherwise. This has a time complexity of O(1).
     * @return -- will return top of the queue and -1 if empty
     */
    public int dequeue() {
        if (queue.size() != 0) {
            int poppeditem = queue.get(0);
            queue.remove(queue.size());
            return poppeditem;
        }
        return -1;
    }


    /**
     * This method will return but not remove the top of the queue and -1 if the
     * queue is empty and has a time complexity of O(1).
     * @return -- will return top of queue and -1 otherwise
     */
    public int peek() {
        if (queue.size() != 0)
            return queue.get(0);

        return -1;
    }


    /**
     * Will return true if the size of the queue is empty and false otherwise and
     * has a time complexity of O(1)
     * @return -- will return a boolean if true or false
     */
    public boolean isEmpty() {return queue.size() == 0;}


    /**
     * Will return an integer which represents the size of the queue and has a
     * time complexity of O(1)
     * @return -- returns an integer of the size of the queue
     */
    public int size() {return queue.size;}


    /**
     * This method will clear a queue and has a time complexity of O(N)
     */
    public void clear() {
        for (int i = 0; i <= queue.size(); i++)
        {
            queue.remove(i);
        }

    }

    /**
     * This method will create and return a string of the items of the queue and
     * has a time complexity of O(N)
     * @return -- will return the string of the items inside the queue
     */
    public String toString(){
        StringBuilder newstring = new StringBuilder("{");
        for (int i = 0; i < queue.size() - 1; i++)
        {
            newstring.append(String.valueOf(queue.get(i))).append(",");

        }
        return (newstring + String.valueOf(queue.get(queue.size() - 1)) + "}");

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

        ArrayQueue other = (ArrayQueue) obj;
        return queue.equals(other.queue);
    }


    /**
     * This method will return a specific object which is located at the index
     * @param index -- the index in which this method will "get"
     * @return -- will return the object located at the index of the array
     */
    public int get(int index)
    {
        return this.queue.get(index);
    }


    /**
     * Copy constructor of the Dynamic Array!
     */
    public ArrayQueue(ArrayStack e) {
        queue = new DynamicArray();
        for (int i = 0; i < e.size(); i++)
            this.enqueue(e.get(i));
    }

}
