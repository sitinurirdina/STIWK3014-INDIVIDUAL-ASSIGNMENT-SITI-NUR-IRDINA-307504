package Assignment_1;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ParallelStreamAnalysis {
    public static void main(String[] args) {
        // Data setup from Task 3 (50 student-course records)
        ConcurrentHashMap<String, String> records = new ConcurrentHashMap<>();
        for (int i = 1; i <= 50; i++) {
            String studentId = "S" + String.format("%03d", i);
            String courseCode = "CS10" + ((i % 4) + 1);
            records.put(studentId, courseCode);
        }

        // Display thread names during processing & 1. Count registrations per course
        System.out.println("\nThread Names During Processing");
        Map<String, Long> courseCounts = records.values().parallelStream()
                .peek(course -> System.out.println(
                        "Processing record [" + course + "] on thread: " + Thread.currentThread().getName()
                ))
                .collect(Collectors.groupingByConcurrent(
                        course -> course,
                        Collectors.counting()
                ));

        System.out.println("\nRegistration Count Per Course");
        courseCounts.forEach((course, count) -> System.out.println(course + " : " + count));

        // Identify the most popular course
        System.out.println("\nMost Popular Course");
        courseCounts.entrySet().stream()
                .max(Map.Entry.<String, Long>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .ifPresent(e -> System.out.println("Most Popular: " + e.getKey() + " with " + e.getValue() + " registrations"));
    }
}