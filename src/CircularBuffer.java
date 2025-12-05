public class CircularBuffer {
    private final String[] buffer;
    private int head;
    private int tail;
    private int count;

    public CircularBuffer(int size) {
        this.buffer = new String[size];
        this.head = 0;
        this.tail = 0;
        this.count = 0;
    }


    public synchronized void put(String element) throws InterruptedException {
        while (count == buffer.length) {
            wait();
        }

        buffer[tail] = element;
        tail = (tail + 1) % buffer.length;
        count++;

        notifyAll();
    }


    public synchronized String get() throws InterruptedException {
        while (count == 0) {
            wait();
        }

        String element = buffer[head];
        buffer[head] = null;
        head = (head + 1) % buffer.length;
        count--;

        notifyAll();
        return element;
    }
}
