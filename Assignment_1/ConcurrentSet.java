package Assignment_1;

import java.util.concurrent.CopyOnWriteArraySet;

public class ConcurrentSet {
    public static void main(String[] args) {
        CopyOnWriteArraySet<String> courseCodes = new CopyOnWriteArraySet<>();

        // Add course codes into the Set
        courseCodes.add("CS101");
        courseCodes.add("CS102");
        courseCodes.add("CS103");
        courseCodes.add("CS104");
        courseCodes.add("CS105");

        // Attempt to add duplicate course codes
        boolean addedDuplicate = courseCodes.add("CS101");
        System.out.println("Attempted to re-add 'CS101': " + addedDuplicate);

        // Display all unique course codes
        System.out.println("\nUnique Course Codes in Set:");
        System.out.println(courseCodes);
        System.out.println("Total Unique Courses: " + courseCodes.size());

        // Check whether a course code exists
        boolean containsCS102 = courseCodes.contains("CS102");
        System.out.println("Contains 'CS102'? " + containsCS102);

        // Remove one course code
        courseCodes.remove("CS105");
        System.out.println("\nSet after removing 'CS105':");
        System.out.println(courseCodes);
    }
}
