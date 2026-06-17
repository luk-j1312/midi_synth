public class RingBuffer {


    //  instance variable for array of doubles
    //  on which client can operate as a 'ring'
    private double[] ring;

    //  instance variable for index of first
    //  (non-empty) entry in ring
    private int first;

    //  instance variable for index of last
    //  (non-empty) entry in ring
    private int last;

    //  instance variable for number of valid
    //  (non-empty) entries in ring
    private int size;

    // Creates an empty ring buffer with the specified capacity.
    public RingBuffer(int capacity) {
        ring = new double[capacity];
        first = 0;
        last = 0;
        size = 0;
    }

    // Returns the capacity of this ring buffer.
    public int capacity() {
        return ring.length;
    }

    // Returns the number of items currently in this ring buffer.
    public int size() {
        return size;
    }

    // Is this ring buffer empty (size equals zero)?
    public boolean isEmpty() {
        return (size == 0);
    }

    // Is this ring buffer full (size equals capacity)?
    public boolean isFull() {
        return (size == capacity());
    }

    // Adds item x to the end of this ring buffer.
    public void enqueue(double x) {
        if (isFull()) throw new IllegalStateException("The Ring is full.");
        ring[last++] = x;
        if (last == capacity()) last = 0;
        size++;
    }

    // Deletes and returns the item at the front of this ring buffer.
    public double dequeue() {
        if (isEmpty()) throw new IllegalStateException("The Ring is empty.");
        double temp = ring[first];
        first++;
        if (first == capacity()) first = 0;
        //  ring[first] = Double.parseDouble(null);
        size--;
        return temp;
    }

    // Returns the item at the front of this ring buffer.
    public double peek() {
        if (isEmpty()) throw new IllegalStateException("The Ring is empty.");
        return ring[first];
    }

    // Tests this class by directly calling all instance methods.
    public static void main(String[] args) {

        RingBuffer ringTest = new RingBuffer(10);

        System.out.println("Capacity: " + ringTest.capacity());
        System.out.println("Empty: " + ringTest.isEmpty());
        StdOut.println();

        ringTest.enqueue(5);
        ringTest.enqueue(9);
        ringTest.enqueue(4);
        ringTest.enqueue(1);
        StdOut.println("Peek: " + ringTest.peek());
        StdOut.println("Size: " + ringTest.size());
        StdOut.println();

        StdOut.println("Dequeue: " + ringTest.dequeue() + " is out.");
        StdOut.println("Dequeue again: " + ringTest.dequeue() + " is out.");
        StdOut.println();

        ringTest.enqueue(7);
        ringTest.enqueue(4);
        ringTest.enqueue(13);
        ringTest.enqueue(6);
        StdOut.println("Size: " + ringTest.size());
        StdOut.println("Dequeue: " + ringTest.dequeue() + " is out.");
        StdOut.println();

        ringTest.enqueue(2);
        ringTest.enqueue(5);
        StdOut.println("Full: " + ringTest.isFull());

    }
}
