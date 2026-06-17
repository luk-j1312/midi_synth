public class GuitarString {

    //  instance variable for !@#$%^&*(!@#$%^&*()        ____________ edit this
    private RingBuffer rb;

    // Creates a guitar string of the specified frequency,
    // using a sampling rate of 44,100, where all samples are
    // initially set to 0.0.
    public GuitarString(double frequency) {
        int n = (int) (44100 / frequency) + 1;
        rb = new RingBuffer(n);
        for (int i = 0; i < n; i++) {
            rb.enqueue(0);
        }
    }

    // Creates a guitar string whose length and initial values
    // are given by the specified array.
    public GuitarString(double[] init) {
        int len = init.length;
        rb = new RingBuffer(len);
        for (int i = 0; i < len; i++) {
            rb.enqueue(init[i]);
        }
    }

    // Returns the number of samples in the ring buffer.
    public int length() {
        return rb.size();
    }

    // Returns the current sample.
    public double sample() {
        return rb.peek();
    }

    // Plucks this guitar string by replacing the ring buffer with white noise.
    public void pluck() {
        int stop = length();
        int cap = rb.capacity();
        for (int i = 0; i < stop; i++) {
            rb.dequeue();
        }
        for (int i = 0; i < cap; i++) {
            double rand = StdRandom.uniformDouble() - 0.5;
            rb.enqueue(rand);
        }
    }

    // Advances the Karplus-Strong simulation one time step.
    public void tic() {
        double average = 0.5 * (rb.dequeue() + sample());
        rb.enqueue(0.996 * average);
    }

    // Tests this class by directly calling both constructors
    // and all instance methods.
    public static void main(String[] args) {

        GuitarString gs1 = new GuitarString(392);

        System.out.println("Length: " + gs1.length());
        System.out.println("Initial sample: " + gs1.sample());

        gs1.pluck();
        System.out.println("Post pluck: " + gs1.sample());

        gs1.tic();
        System.out.println("Post tic: " + gs1.sample());

        //  arbitrary values for init
        double[] init = new double[10];
        for (int i = 0; i < 10; i++) {
            init[i] = StdRandom.uniformDouble() - 0.5;
        }

        GuitarString gs2 = new GuitarString(init);
        System.out.println("Array length: " + gs2.length());
        System.out.println("Array sample: " + gs2.sample());

    }
}
