package com.studenttracker.util;

import com.studenttracker.concurrency.ProducerConsumerBuffer;
import com.studenttracker.exception.InvalidMarksException;
import com.studenttracker.model.Person;
import com.studenttracker.model.Student;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Interactive Concept Demonstration Runner.
 * Directly demonstrates every concept prescribed in the Chitkara University CE3 Syllabus:
 * 1. OOP (Polymorphism, Abstraction, Inheritance, this, static variables & methods)
 * 2. Multi-dimensional Arrays (Grade Grid Matrix calculation)
 * 3. String Immutability, String Pool (== vs equals(), intern()), StringBuilder vs StringBuffer
 * 4. Wrapper Classes & Autoboxing/Unboxing (demonstrating CE3 Practice Sheet Q1)
 * 5. Exception Handling (try-catch-finally, multi-catch, throw, throws, custom exceptions)
 * 6. Collections Framework:
 *    - ArrayList, LinkedList (CE3 Practice Sheet Q2, Q8, Q11)
 *    - HashSet, LinkedHashSet, TreeSet (CE3 Practice Sheet Q5, Q6, Q9, Q14)
 *    - HashMap, LinkedHashMap, TreeMap
 *    - PriorityQueue, Iterator, ListIterator
 *    - Comparable and Comparator implementations
 * 7. Multithreading & Concurrency (Thread, Runnable, lifecycle states, producer-consumer with wait/notify/notifyAll)
 * 8. Lambda Expressions & Stream API (filter, map, sorted, distinct, limit, skip, lazy evaluation)
 * 9. Generics (classes, methods, bounded types, wildcards)
 * 10. File Handling (Byte streams, character streams, StreamTokenizer)
 */
public class ConceptDemoRunner {

    public static void main(String[] args) {
        runAllDemos();
    }

    public static void runAllDemos() {
        System.out.println("\n==========================================================================");
        System.out.println("          CE3 OFFICIAL JAVA SYLLABUS CONCEPTS DEMONSTRATION               ");
        System.out.println("==========================================================================");

        demoOopAndWrappers();
        demoMultiDimArrays();
        demoStringConcepts();
        demoExceptionHandling();
        demoCollectionsFramework();
        demoLambdaAndStreams();
        demoGenericsAndWildcards();
        demoConcurrencyAndProducerConsumer();
        demoFileStreamsAndTokenizer();

        System.out.println("\n==========================================================================");
        System.out.println("       ALL JAVA SYLLABUS DEMONSTRATIONS EXECUTED SUCCESSFULLY!            ");
        System.out.println("==========================================================================\n");
    }

    public static void demoOopAndWrappers() {
        System.out.println("\n--- [DEMO 1] OOP & Wrapper Classes (Autoboxing / Unboxing) ---");
        // Polymorphism & Abstraction
        Person personRef = new Student("2310990999", "Aarav Demo", "aarav@demo.com", "9998887776", "B.E. CSE", 3, "A");
        System.out.println("Polymorphic invocation: " + personRef.getRoleDescription());
        System.out.println("Static Instance Counter: " + Student.getStudentInstanceCounter());

        // Autoboxing & Unboxing (CE3 Practice Sheet Q1)
        int primitiveScore = 95;
        Integer boxedScore = primitiveScore; // Autoboxing
        int unboxedScore = boxedScore;       // Unboxing
        System.out.println("Autoboxed Integer object: " + boxedScore);
        System.out.println("Unboxed primitive value: " + unboxedScore);
    }

    public static void demoMultiDimArrays() {
        System.out.println("\n--- [DEMO 2] Multi-Dimensional Arrays (Marks Matrix) ---");
        // 3 Students x 3 Subjects matrix
        double[][] marksMatrix = {
                {85.5, 90.0, 78.5},
                {92.0, 88.0, 95.0},
                {70.0, 65.5, 80.0}
        };

        String[] students = {"Student 1", "Student 2", "Student 3"};
        for (int i = 0; i < marksMatrix.length; i++) {
            double total = 0;
            for (int j = 0; j < marksMatrix[i].length; j++) {
                total += marksMatrix[i][j];
            }
            double avg = total / marksMatrix[i].length;
            System.out.printf("%s -> Marks: %s | Average: %.2f%n", 
                    students[i], Arrays.toString(marksMatrix[i]), avg);
        }
    }

    public static void demoStringConcepts() {
        System.out.println("\n--- [DEMO 3] String Immutability, String Pool, & StringBuilder/Buffer ---");
        String s1 = "JavaCE3";
        String s2 = "JavaCE3";
        String s3 = new String("JavaCE3");
        String s4 = s3.intern(); // Retreives from String constant pool

        System.out.println("s1 == s2 (Literal in Pool): " + (s1 == s2));         // true
        System.out.println("s1 == s3 (Heap Object): " + (s1 == s3));             // false
        System.out.println("s1.equals(s3) (Content Match): " + s1.equals(s3));   // true
        System.out.println("s1 == s3.intern() (Pool Reference): " + (s1 == s4)); // true

        // StringBuilder (fast, single-threaded) vs StringBuffer (thread-safe, synchronized)
        StringBuilder sb = new StringBuilder("Student: ");
        sb.append("Aarav").append(" | Grade: ").append("A+");
        System.out.println("StringBuilder result: " + sb.toString());

        StringBuffer sbuf = new StringBuffer("Synchronized: ");
        sbuf.append("Attendance verified");
        System.out.println("StringBuffer result: " + sbuf.toString());
    }

    public static void demoExceptionHandling() {
        System.out.println("\n--- [DEMO 4] Exception Handling (try, catch, finally, multi-catch, custom) ---");
        // 1. Division by zero (CE3 Practice Sheet Q4 / Q10)
        try {
            int a = 10;
            int b = 0;
            int res = a / b;
        } catch (ArithmeticException e) {
            System.out.println("Caught expected ArithmeticException: Cannot divide by zero.");
        } finally {
            System.out.println("Finally block executed (CE3 Practice Sheet Q4: 'Operation completed').");
        }

        // 2. Custom Exception: InvalidMarksException
        try {
            double invalidScore = 125.0;
            if (invalidScore > 100.0) {
                throw new InvalidMarksException("Marks cannot exceed 100.0!", invalidScore, 100.0);
            }
        } catch (InvalidMarksException e) {
            System.out.printf("Caught Custom Exception: %s (Attempted: %.1f, Max: %.1f)%n",
                    e.getMessage(), e.getAttemptedMarks(), e.getMaxAllowed());
        }

        // 3. Multi-catch block
        try {
            String str = null;
            if (str == null) throw new NullPointerException("Null reference demonstration");
        } catch (NullPointerException | IllegalArgumentException e) {
            System.out.println("Handled via multi-catch block: " + e.getClass().getSimpleName());
        }
    }

    public static void demoCollectionsFramework() {
        System.out.println("\n--- [DEMO 5] Collections Framework (List, Set, Map, Queue, Iterators) ---");

        // 1. ArrayList (Dynamic Marks List - Practice Sheet Q2)
        List<Integer> arrayList = new ArrayList<>(Arrays.asList(78, 92, 65, 88, 95));
        int maxMark = Collections.max(arrayList);
        System.out.println("ArrayList: " + arrayList + " | Max mark: " + maxMark);

        // 2. LinkedList (Double-ended list / Deque - Practice Sheet Q11)
        LinkedList<Integer> linkedList = new LinkedList<>(Arrays.asList(11, 22, 33, 44, 55));
        System.out.println("LinkedList original: " + linkedList);
        linkedList.removeFirst();
        linkedList.removeLast();
        System.out.println("LinkedList after removing first & last: " + linkedList);

        // 3. HashSet (Unique Elements - Practice Sheet Q5 & Q14)
        Set<Integer> hashSet = new HashSet<>(Arrays.asList(101, 102, 101, 103, 102, 104, 101));
        System.out.println("HashSet unique elements count: " + hashSet.size() + " " + hashSet);

        // 4. LinkedHashSet (Preserves insertion order)
        Set<String> linkedHashSet = new LinkedHashSet<>(Arrays.asList("CSE-A", "CSE-B", "CSE-A", "CSE-C"));
        System.out.println("LinkedHashSet (Insertion order): " + linkedHashSet);

        // 5. TreeSet (Sorted Unique Elements - Practice Sheet Q6 & Q9)
        List<Integer> withDups = Arrays.asList(40, 10, 30, 20, 40, 10, 50);
        TreeSet<Integer> treeSet = new TreeSet<>(withDups);
        int skippedDups = withDups.size() - treeSet.size();
        System.out.println("TreeSet (Sorted unique): " + treeSet + " | Duplicates skipped: " + skippedDups);

        // 6. Map implementations: HashMap, LinkedHashMap, TreeMap
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Java", 95);
        hashMap.put("DBMS", 88);
        hashMap.put("OS", 91);
        System.out.println("HashMap: " + hashMap);

        Map<String, Integer> treeMap = new TreeMap<>(hashMap);
        System.out.println("TreeMap (Sorted by subject code): " + treeMap);

        // 7. Queue & PriorityQueue
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        pq.addAll(Arrays.asList(45, 98, 72, 83));
        System.out.println("PriorityQueue poll (Highest priority): " + pq.poll());

        // 8. Iterator & ListIterator
        List<String> codes = new ArrayList<>(Arrays.asList("25CSE0201", "25CSE0202", "25CSE0203"));
        System.out.print("Iterator forward traversal: ");
        Iterator<String> it = codes.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        System.out.print("ListIterator backward traversal: ");
        ListIterator<String> lit = codes.listIterator(codes.size());
        while (lit.hasPrevious()) {
            System.out.print(lit.previous() + " ");
        }
        System.out.println();
    }

    public static void demoLambdaAndStreams() {
        System.out.println("\n--- [DEMO 6] Lambda Expressions & Stream API Pipelines ---");
        List<Student> sampleList = Arrays.asList(
                new Student("101", "Aarav", "a@c.com", "999", "B.E. CSE", 3, "A"),
                new Student("102", "Diya", "d@c.com", "998", "B.E. CSE", 3, "A"),
                new Student("103", "Rohan", "r@c.com", "997", "B.E. CSE", 3, "B"),
                new Student("104", "Ananya", "an@c.com", "996", "B.E. CSE", 3, "B"),
                new Student("105", "Kabir", "k@c.com", "995", "B.E. CSE", 3, "A")
        );

        // Filter, Map, Sorted, Distinct, Limit, Skip
        List<String> names = sampleList.stream()
                .filter(s -> s.getSection().equals("A"))                 // Filter section A
                .map(Student::getFullName)                              // Method reference
                .map(String::toUpperCase)                               // Transform
                .sorted()                                               // Sorted
                .limit(3)                                               // Limit
                .collect(Collectors.toList());

        System.out.println("Stream Pipeline [Filter Sec A -> UpperCase -> Sorted -> Limit 3]: " + names);

        // Functional interface & custom lambda
        List<Integer> marks = Arrays.asList(85, 92, 40, 55, 78, 90, 88);
        long passedCount = marks.stream().filter(m -> m >= 50).count();
        double averageScore = marks.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.printf("Marks count >= 50: %d | Stream average: %.2f%n", passedCount, averageScore);
    }

    public static void demoGenericsAndWildcards() {
        System.out.println("\n--- [DEMO 7] Generics, Type Safety, Bounded Types & Wildcards ---");
        RecordContainer<Student> studentContainer = new RecordContainer<>("CSE Students");
        Student s1 = new Student("102", "Diya", "d@c.com", "998", "B.E. CSE", 3, "A");
        Student s2 = new Student("101", "Aarav", "a@c.com", "999", "B.E. CSE", 3, "A");

        studentContainer.add(s1);
        studentContainer.add(s2);
        studentContainer.sortNatural(); // Comparable sorting by Roll Number

        System.out.println("RecordContainer after natural sort: " + studentContainer.getRecords());

        // Bounded Wildcards: ? extends Person
        List<Student> students = new ArrayList<>(studentContainer.getRecords());
        RecordContainer.displayPersonDirectory(students);
    }

    public static void demoConcurrencyAndProducerConsumer() {
        System.out.println("\n--- [DEMO 8] Concurrency, Producer-Consumer (wait/notify), Lifecycle ---");
        ProducerConsumerBuffer<String> buffer = new ProducerConsumerBuffer<>(2);

        // Producer Thread
        Thread producer = new Thread(() -> {
            try {
                String[] records = {"Batch-Record-A", "Batch-Record-B", "Batch-Record-C"};
                for (String rec : records) {
                    buffer.produce(rec);
                    System.out.println("  [Producer Thread] Produced: " + rec);
                    Thread.sleep(40);
                }
                buffer.finishProduction();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "DemoProducer-Thread");

        // Consumer Thread
        Thread consumer = new Thread(() -> {
            try {
                while (!buffer.isDone()) {
                    String item = buffer.consume();
                    if (item != null) {
                        System.out.println("  [Consumer Thread] Consumed: " + item);
                    }
                    Thread.sleep(60);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "DemoConsumer-Thread");

        System.out.println("Producer State before start: " + producer.getState());
        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Producer State after completion: " + producer.getState());
        System.out.println("Concurrency Producer-Consumer coordination finished successfully.");
    }

    public static void demoFileStreamsAndTokenizer() {
        System.out.println("\n--- [DEMO 9] File Handling: Byte Streams, Character Streams & StreamTokenizer ---");
        try {
            File tempText = new File("exports", "demo_tokenizer.txt");
            if (!tempText.getParentFile().exists()) tempText.getParentFile().mkdirs();

            // Character stream writing (PrintWriter / FileWriter)
            try (PrintWriter pw = new PrintWriter(new FileWriter(tempText))) {
                pw.println("85.5 92.0 78.0 99.5 64.0");
            }
            System.out.println("Wrote numbers via Character stream to " + tempText.getName());

            // StreamTokenizer demonstration
            List<Double> parsed = FileHandler.parseScoresUsingStreamTokenizer(tempText);
            System.out.println("StreamTokenizer successfully extracted numbers: " + parsed);

            // Byte stream demonstration (FileInputStream & FileOutputStream)
            File tempBackup = new File("exports", "demo_tokenizer_backup.bin");
            FileHandler.copyFileByteStreams(tempText, tempBackup);
            System.out.printf("Byte stream copy verified: Source (%d bytes) -> Destination (%d bytes)%n",
                    tempText.length(), tempBackup.length());

        } catch (Exception e) {
            System.err.println("File demo error: " + e.getMessage());
        }
    }
}
