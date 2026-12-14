package Assignment_1;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentMap {
    public static void main(String[] args) {
        ConcurrentHashMap<String, String> studentRegistrations = new ConcurrentHashMap<>();

        //Add at least 50 student-course records (Student ID -> Course Code)
        for (int i = 1; i <= 50; i++) {
            String studentId = "S" + String.format("%03d", i);
            String courseCode = "CS10" + ((i % 4) + 1); // Distributes across CS101, CS102, CS103, CS104
            studentRegistrations.put(studentId, courseCode);
        }

        //Retrieve the course registered by a specific student
        String studentCourse = studentRegistrations.get("S015");
        System.out.println("Course registered by S015: " + studentCourse);

        //Update the course of a student
        studentRegistrations.replace("S015", "CS105");
        System.out.println("Updated course for S015: " + studentRegistrations.get("S015"));

        //Check whether a student ID exists
        boolean hasStudent = studentRegistrations.containsKey("S020");
        System.out.println("Student S020 exists? " + hasStudent);

        //Remove a student registration
        studentRegistrations.remove("S050");
        System.out.println("Removed S050. Student S050 exists? " + studentRegistrations.containsKey("S050"));

        //Display all registrations
        System.out.println("\nAll Student-Course Registrations:");
        studentRegistrations.forEach((id, course) -> System.out.println(id + " => " + course));
    }
}
