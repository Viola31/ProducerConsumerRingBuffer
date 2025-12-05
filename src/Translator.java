public class Translator extends Thread {
    private final CircularBuffer sourceBuffer;
    private final CircularBuffer destBuffer;

    public Translator(int id, CircularBuffer sourceBuffer, CircularBuffer destBuffer) {
        super("Транслятор No " + id);
        this.sourceBuffer = sourceBuffer;
        this.destBuffer = destBuffer;
        setDaemon(true);
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                String originalMessage = sourceBuffer.get();

                String translatedMessage = String.format("Потік No %d переклав повідомлення: %s",
                        Integer.parseInt(getName().split(" ")[2]), originalMessage);

                destBuffer.put(translatedMessage);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
