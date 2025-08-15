/**
 * Chris Peña 03/17/23
 * Project #4 Inside Stacks and Queues
 * This Java file is the Dynamic Array which will be used as the data structure
 * in stacks and queues
 */

public class DynamicArray
{
    private int[] array;
    public int size;
    private static final int DEFAULT_CAPACITY = 3;

    DynamicArray()
    {
        array = new int[DEFAULT_CAPACITY];
        size = 0;
    }

    /**
     * This method will add an integer value to the Array
     * @param value - This is the integer which will be added to the Array
     */
    void add(int value)
    {
        if (size >= array.length)
            resize(2 * array.length);
        array[size] = value;
        size++;
    }

    /**
     * This method will return a specific object which is located at the index
     * @param index -- the index in which this method will "get"
     * @return -- will return the object located at the index of the array
     */
    int get(int index)
    {
        return array[index];
    }

    /**
     * This will remove the object located at the index "index"
     * @param index -- the location in which the object will be removed from the array
     */
    void remove(int index)
    {
        if (size > 0)
        {
            for (int i = index; i < size - 1; i++)
            {
                array[i] = array[i + 1];
            }
            array[size - 1] = 0;
            size--;
        }

    }

    /**
     * This will resize the dynamic array depending on the integer capacity
     * @param capacity -- this integer alters how the array is resized
     */
    void resize(int capacity)
    {
        int[] temp = new int[capacity];
        for (int i = 0; i < size; i++)
            temp[i] = array[i];
        array = temp;

    }

    /**
     * This method will return the size of the dynamic array
     * @return -- will return an integer which represents the size of the array
     */
    int size()
    {
        return size;
    }

}
