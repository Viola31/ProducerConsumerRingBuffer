public class Producer extends Thread {
    private static int messageCounter = 1;
    private final CircularBuffer buffer;

    public Producer(int id, CircularBuffer buffer) {
        super("Потік No " + id);
        this.buffer = buffer;
        setDaemon(true);
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                String message = String.format("Потік No %d згенерував повідомлення %d",
                        Integer.parseInt(getName().split(" ")[2]), messageCounter++);

                buffer.put(message);

                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}