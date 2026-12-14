package Assignment_1;

import java.util.concurrent.ConcurrentLinkedQueue;

public class ConcurrentQueue {
    public static void main(String[] args) {
        ConcurrentLinkedQueue<String> registrationQueue = new ConcurrentLinkedQueue<>();

        // Add registration requests into the queue
        registrationQueue.offer("Request-S001");
        registrationQueue.offer("Request-S002");
        registrationQueue.offer("Request-S003");
        registrationQueue.offer("Request-S004");
        registrationQueue.offer("Request-S005");

        // Display the first request waiting to be processed (without removing)
        String nextInLine = registrationQueue.peek();
        System.out.println("First request in queue (peek): " + nextInLine);

        // Process and remove requests one by one until empty
        System.out.println("\nProcessing requests:");
        while (!registrationQueue.isEmpty()) {
            String processed = registrationQueue.poll();
            System.out.println("Processed: " + processed);
        }

        System.out.println("\nIs queue empty? " + registrationQueue.isEmpty());
    }
}
