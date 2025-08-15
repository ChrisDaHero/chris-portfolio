public class testheaap {
    public static void main(String[] args) {
        Heap<Employee> h = new Heap<>();
        h.add(new Employee("Chris", 145000.00));
        h.add(new Employee("Rajeev", 100000.00));
        h.add(new Employee("Andrea", 115000.00));
        h.add(new Employee("Dan", 105000.00));
        h.add(new Employee("Bill", 95000.00));
        System.out.println(h.toString());
        }
    }

    class Employee implements Comparable<Employee> {
        private String name;
        private double salary;


        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public double getSalary() {
            return salary;
        }

        public String toString() {
            return "Employee{" + "name='" + name + '\'' + ", salary=" + salary + '}';

        }


        @Override
        public int compareTo(Employee employee) {
            if (this.getSalary() > employee.getSalary())
                return 1;
            else if (this.getSalary() < employee.getSalary())
                return -1;
            else
                return 0;
        }
    }

    class Heap<E extends Comparable<E>>
    {
        private java.util.ArrayList<E> heap;
        private int size;
        public Heap()
        {
            heap = new java.util.ArrayList<>();
            heap.add(null);
            size = 0;
        }

        private boolean compare(E a, E b) {return ((Comparable<E>)a).compareTo(b) < 0;}
        private int parent(int i) {return i/2;}
        private int left(int i) {return 2 * i;}
        private int right(int i) {return 2 * i + 1;}

        private void bubbleUp(int i) {
            if (i > 1) {
                if (compare(heap.get(i), heap.get(parent(i)))) {
                    E e = heap.get(parent(i));
                    heap.set(parent(i), heap.get(i));
                    heap.set(i, e);
                    bubbleUp(parent(i));
                }
            }
        }
        private void bubbleDown(int i) {
            if (left(i) <= size) {
                int higherpriorityChild = left(i);
                if (right(i) <= size && compare(heap.get(right(i)), heap.get(i)))
                    higherpriorityChild = right(i);

                if (compare(heap.get(higherpriorityChild), heap.get(i))) {
                    E e = heap.get(higherpriorityChild);
                    heap.set(higherpriorityChild, heap.get(i));
                    heap.set(i, e);
                    bubbleDown(higherpriorityChild);
                }
            }

        }
        public void add(E e)
        {
            size++;
            heap.add(e);
            bubbleUp(size);
        }

        public E remove()
        {
            if (isEmpty())
                return null;
            E e = heap.get(1);
            heap.set(1, heap.get(size));
            size--;
            bubbleDown(1);
            return e;
        }

        public boolean isEmpty() {return size == 0;}
        public int size() {return size;}

        public String toString()
        {
            String s = "{";
            for (int i = 1; i <= size; i++)
                s += (i == 1 ? "" : ", ") + heap.get(i);
            return s + "}";
        }
    }
