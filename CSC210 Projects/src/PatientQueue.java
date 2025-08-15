/**
 * Chris Peña 04/13/23
 * Project #5 PatientQueue
 * This project is the implementation of a priority queue using a binary minimum heap to simulate a hospital
 * with patients and associated priority levels. To accomplish this multiple functions are used along with a heap
 * of size 10!
 */


public class PatientQueue {
    Heap pq; // initialized Heap pq = priority queue!

    /**
     * In this constructor a new empty queue will be created that does not contain any patients and
     * whose internal heap array will have a capacity of 10 elements. The frontmost element will also
     * make sure to be stored at index 1 in the array!
     */
    public PatientQueue() {
        pq = new Heap();
    }

    /**
     * This function will add the given person (name) into the patient queue with given priority (priority).
     * The function will make sure to "bubble up" to keep proper order along with duplicate names and priorities.
     * Importantly this function will also make sure to resize the array into one double the size if it becomes
     * full!
     * @param name -- The string name of the patient which will be added to the queue!
     * @param priority -- The integer which makes up the associated priority of the patient (smaller numbers means
     *                 more pain!)
     */
    public void enqueue(String name, int priority){
        pq.enqueue(name, priority);
    }

    /**
     * This function is fundamentally the same as the other enqueue function but will take the patient object
     * directly instead of a name and priority but will do just the same (i.e. resize, take in same names and
     * priorities etc.)
     * @param patient -- The direct Patient object which will be included in the queue.
     */
    public void enqueue(Patient patient){
        pq.enqueue(patient);
    }

    /**
     * This function will remove the frontmost patient in the queue and return the name as a string. The function
     * will also make sure to throw an exception if the queue is empty!
     * @return -- Will return the name of the frontmost patient as a string! Or throw an exception if empty.
     */
    public String dequeue() throws Exception{
        return pq.dequeue();
    }

    /**
     * This function will return the name of the frontmost patient in the queue without removing it or altering
     * it in any major way. This function will make sure to throw an exception if the queue is empty though!
     * @return -- Will return the name of the patient who is at the front of the queue.
     */
    public String peek() throws Exception{
        return pq.peek();
    }

    /**
     * This function will return the integer priority of the existing patient at the front of the queue without
     * removing it or altering it in any way. This function will make sure to throw an exception if the queue is
     * empty!
     * @return -- Will return the integer priority of the patient at the front of the queue!
     */
    public int peekPriority() throws Exception{
        return pq.peekPriority();
    }

    /**
     * This function will modify the priority of a given existing patient in the queue! If their condition changes
     * for better or for worse this function will make the alteration and bubble up or down the patient depending
     * on if their condition worsened or got better! This function will make sure to alter the first instance of
     * the name when searching through the entire queue and if the name doesn't exist, nothing will happen!
     * @param name -- The string name of the patient whose priority will change, this name will be searched in the
     *             queue.
     * @param newPriority -- The integer of a new priority which will be given to the name and will be bubbled up or
     *                    down.
     */
    public void changePriority(String name, int newPriority){
        pq.changePriority(name, newPriority);
    }

    /**
     * This boolean will return true if the queue is empty and false otherwise!
     * @return -- Will return true if the queue is empty and false if it is not.
     */
    public boolean isEmpty(){
        return pq.isEmpty();
    }

    /**
     * This function will return an integer which represents the amount of patients in the current queue!
     * @return -- Will return an integer which represents the size of the queue.
     */
    public int size(){
        return pq.size();
    }

    /**
     * This function will remove all elements from the patient queue.
     */
    public void clear() {
        pq.clear();
    }

    /**
     * The function will print the elements in the queue separated by a comma and space and in the order they appear
     * in the heap array!
     * @return -- Will return a string representing the people and priorities that are present in the heap
     */
    public String toString(){
        return pq.toString();
    }


    static class Heap { // this class has all the necessary functions and info for a heap!
        private Patient[] heap;
        private int size;

        /**
         * This function creates the heap of size 10 which is used throughout the project!
         */
        public Heap()
        {
            heap = new Patient[10]; // Necessary size of array which is 10!
            size = 0;
        }

        /**
         * This function is used to access and return the info inside the parent function!
         * @param i -- The integer used to access the parent
         * @return -- Will return the info in the parent of the heap!
         */
        private int parent(int i) {
            return i / 2;
        }

        /**
         * This function allows for the access of info found in the left node.
         * @param i --Integer which is used to access left node.
         * @return -- Will return info that is found in the "left" node.
         */
        private int left(int i) {
            return 2 * i;
        }

        /**
         * This function allows for the access of info found in the right node.
         * @param i -- Integer which is used to access right node.
         * @return -- Will return info that is found in the right node.
         */
        private int right(int i) {
            return 2 * i + 1;
        }

        /**
         * This function is used to "bubble up" or increase the priority of a node given its value compared
         * to its parent! This function also makes sure to account for equal names while "bubbling up" and will
         * accommodate for the same names and values while bubbling up!
         * @param i -- The integer which is used to check if bubbling up shall occur!
         */
        private void bubbleUp(int i) {
            if (i > 1) {
                if (heap[i].priority < heap[parent(i)].priority) // simple check for bubbling up
                {
                    Patient e = heap[parent(i)];
                    heap[parent(i)] = heap[i];
                    heap[i] = e;
                    bubbleUp(parent(i)); // recurse
                }
                else if ((heap[i].priority == heap[parent(i)].priority) && // more complicated check which accounts for
                        (heap[parent(i)].name.compareTo(heap[i].name) > 0)) { // same name and bubble up accordingly
                    Patient e = heap[parent(i)];
                    heap[parent(i)] = heap[i];
                    heap[i] = e;
                    bubbleUp(parent(i)); // recurse
                }
            }
        }

        /**
         * This function will move a part of the heap down the "priority queue" if it has a priority deemed less
         * "important" than another "priority". It will continue to go down until it fits a spot perfect for its
         * priority!
         * @param i -- Integer which is used to check if bubbling down should occur!
         */
        private void bubbleDown(int i) {
            if (left(i) <= size) {
                int higherpriorityChild = left(i);
                if (right(i) <= size && heap[(right(i))].priority < heap[(i)].priority)
                    higherpriorityChild = right(i);

                if (heap[(higherpriorityChild)].priority < heap[(i)].priority)
                {
                    Patient e = heap[(higherpriorityChild)];
                    heap[(higherpriorityChild)] = heap[(i)];
                    heap[i] = e;
                    bubbleDown(higherpriorityChild); // recurse
                }
                else if (heap[(higherpriorityChild)].priority == heap[(i)].priority
                        && heap[i].name.compareTo(heap[higherpriorityChild].name) > 0){
                    Patient e = heap[(higherpriorityChild)];
                    heap[(higherpriorityChild)] = heap[(i)];
                    heap[i] = e;
                    bubbleDown(higherpriorityChild); // recurse
                }
            }

        }

        /**
         * This function will add the given person (name) into the patient queue with given priority (priority).
         * The function will make sure to "bubble up" to keep proper order along with duplicate names and priorities.
         * Importantly this function will also make sure to resize the array into one double the size if it becomes
         * full!
         * @param name -- The string name of the patient which will be added to the queue!
         * @param priority -- The integer which makes up the associated priority of the patient (smaller numbers means
         *                 more pain!)
         */
        void enqueue(String name, int priority)
        {
            if (size == heap.length - 1) // checks to see if size is at capacity!
            {
                resize(heap.length * 2); // must resize by doubling the capacity if there is no space
            }
            size++; // if not will add new patient and priority and bubble up.
            heap[size] = new Patient(name, priority);
            bubbleUp(size);

        }


        /**
         * This function is fundamentally the same as the other enqueue function but will take the patient object
         * directly instead of a name and priority but will do just the same (i.e. resize, take in same names and
         * priorities etc.)
         * @param patient -- The direct Patient object which will be included in the queue.
         */
        void enqueue(Patient patient)
        {
            if (size == heap.length - 1) // similar check in other enqueue
            {
                resize(heap.length * 2);
            }
            size++;
            heap[size] = patient; // adds patient directly and bubbles up.
            bubbleUp(size);
        }

        /**
         * This function will remove the frontmost patient in the queue and return the name as a string. The function
         * will also make sure to throw an exception if the queue is empty!
         * @return -- Will return the name of the frontmost patient as a string! Or throw an exception if empty.
         */
        public String dequeue() throws Exception
        {
            if (isEmpty()){ // uses isEmpty function useful here!
                throw new Exception("It's empty right now....Sorry!");
            }

            else {
                Patient p = heap[1];
                heap[1] = heap[size];
                size--;
                bubbleDown(1);
                return p.name; // this process identifies the top of the queue removes and reduces the size of the heap
                               // and returns string version of the name.
            }
        }

        /**
         * This boolean will return true if the queue is empty and false otherwise!
         * @return -- Will return true if the queue is empty and false if it is not.
         */
        public boolean isEmpty(){
            return size == 0;
        }

        /**
         * The function will print the elements in the queue separated by a comma and space and in the order they appear
         * in the heap array!
         * @return -- Will return a string representing the people and priorities that are present in the heap
         */
        @Override
        public String toString()
        {
            StringBuilder coolstring = new StringBuilder("{");
            for (int i = 1; i <= size; i++)
                coolstring.append(i == 1 ? "" : ", ").append(heap[i]); // loops and gathers info into cool string!
            return coolstring + "}";

        }

        /**
         * This function will return an integer which represents the amount of patients in the current queue!
         * @return -- Will return an integer which represents the size of the queue.
         */
        public int size(){
            return size;
        }

        /**
         * This function makes sure to resize the heap if necessary!
         * @param capacity -- The amount of room that is available in this project will be ten.
         */
        public void resize(int capacity)
        {
            Patient[] temp = new Patient[capacity];
            if (size + 1 - 1 >= 0) System.arraycopy(heap, 1, temp, 1, size + 1 - 1);
            heap = temp;
        }

        /**
         * This function will remove all elements from the patient queue.
         */
        public void clear()
        {
            size = 0;
        }

        /**
         * This function will return the name of the frontmost patient in the queue without removing it or altering
         * it in any major way. This function will make sure to throw an exception if the queue is empty though!
         * @return -- Will return the name of the patient who is at the front of the queue.
         */
        public String peek() throws Exception
        {
            if (size == 0){
                throw new Exception("HEY IT'S EMPTY");
            }
            else{
                return heap[1].name;
            }
        }

        /**
         * This function will return the integer priority of the existing patient at the front of the queue without
         * removing it or altering it in any way. This function will make sure to throw an exception if the queue is
         * empty!
         * @return -- Will return the integer priority of the patient at the front of the queue!
         */
        public int peekPriority() throws Exception
        {
            if (size == 0){
                throw new Exception("hey it's empty");
            }
            else {
                return heap[1].priority;
            }
        }

        /**
         * This function will modify the priority of a given existing patient in the queue! If their condition changes
         * for better or for worse this function will make the alteration and bubble up or down the patient depending
         * on if their condition worsened or got better! This function will make sure to alter the first instance of
         * the name when searching through the entire queue and if the name doesn't exist, nothing will happen!
         * @param name -- The string name of the patient whose priority will change, this name will be searched in the
         *             queue.
         * @param newPriority -- The integer of a new priority which will be given to the name and will be bubbled up or
         *                    down.
         */
        public void changePriority(String name, int newPriority)
        {
            for (int i = 1; i < size + 1; i++){ // loops throughout the whole heap
                if (heap[i].name.equals(name)) { // name equals string parameter the patient will have a new priority
                    heap[i].priority = newPriority;
                    if (newPriority < heap[i].priority) { // check if priority is smaller if it is...
                        bubbleUp(i); // bubble up!
                        return;
                    }
                    if (newPriority > heap[i].priority){ // check if priority is bigger if it is...
                        bubbleDown(i); // bubble down!
                        return;
                    }
                }
            }
        }
    }
}
