package Assignment_1;

import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentList {
    public static void main(String[] args) {
        CopyOnWriteArrayList<String> registrations = new CopyOnWriteArrayList<>();

        // Add 50 course registration records
        for (int i = 1; i < 50; i++) {
            registrations.add("S" + String.format("%03d", i) + "-CS101");
        }
        // Add a duplicate entry
        registrations.add("S001-CS101");

        // Display all registration records
        System.out.println("All Registration Records:");
        System.out.println(registrations);

        // Display the total number of registration requests
        System.out.println("\nTotal registration requests: " + registrations.size());

        // Check whether a specific course exists in the list
        boolean exists = registrations.contains("S010-CS101");
        System.out.println("Does 'S010-CS101' exist? " + exists);

        // 5. Retrieve and display the registration record at index position 10
        String recordAtIndex10 = registrations.get(10);
        System.out.println("Record at index position 10: " + recordAtIndex10);
    }
}