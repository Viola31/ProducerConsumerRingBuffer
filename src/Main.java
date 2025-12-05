import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        final int BUFFER_SIZE = 10;
        final int NUM_PRODUCERS = 5;
        final int NUM_TRANSLATORS = 2;
        final int MESSAGES_TO_CONSUME = 100;

        CircularBuffer buffer1 = new CircularBuffer(BUFFER_SIZE);
        CircularBuffer buffer2 = new CircularBuffer(BUFFER_SIZE);

        System.out.println("Запуск Producer-Consumer системи");

        IntStream.rangeClosed(1, NUM_PRODUCERS)
                .forEach(i -> new Producer(i, buffer1).start());

        IntStream.rangeClosed(1, NUM_TRANSLATORS)
                .forEach(i -> new Translator(i, buffer1, buffer2).start());

        System.out.println("\nОсновний потік (Споживач) починає читати " + MESSAGES_TO_CONSUME + " повідомлень із буфера 2...");

        for (int i = 1; i <= MESSAGES_TO_CONSUME; i++) {
            String message = buffer2.get();
            System.out.printf("Читання (%d/%d): %s\n", i, MESSAGES_TO_CONSUME, message);
        }

        System.out.println("\nУсі " + MESSAGES_TO_CONSUME + " повідомлень прочитано.");
        System.out.println("Завершення програми. Потоки-демони автоматично зупиняються.");
    }
}
