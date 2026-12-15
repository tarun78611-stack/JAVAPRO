package com.studenttracker.util;

import com.studenttracker.model.Person;
import com.studenttracker.model.Student;

import java.util.*;

/**
 * Generic Utility Class demonstrating Java Generics concepts from the CE3 syllabus:
 * 1. Generic class type parameter: RecordContainer<T>
 * 2. Bounded type parameter: <T extends Comparable<T>>
 * 3. Generic methods: <E> void displayList(List<E> items)
 * 4. Wildcards with upper bound (? extends Person)
 * 5. Wildcards with lower bound (? super Student)
 * 6. Type safety and diamond operator '<>'
 */
public class RecordContainer<T extends Comparable<T>> {

    private final List<T> records;
    private final String containerLabel;

    public RecordContainer(String containerLabel) {
        this.containerLabel = containerLabel;
        this.records = new ArrayList<>(); // Diamond operator
    }

    public void add(T item) {
        if (item != null) {
            records.add(item);
        }
    }

    public List<T> getRecords() {
        return Collections.unmodifiableList(records);
    }

    public int size() {
        return records.size();
    }

    /**
     * Sorts the records using their natural Comparable ordering.
     */
    public void sortNatural() {
        Collections.sort(records);
    }

    /**
     * Sorts records using an external Comparator.
     */
    public void sortWith(Comparator<? super T> comparator) {
        records.sort(comparator);
    }

    /**
     * Generic method to display any collection of items with indexed numbering.
     */
    public static <E> void displayElements(String title, Collection<E> collection) {
        System.out.println("=== " + title + " (Count: " + collection.size() + ") ===");
        int index = 1;
        for (E element : collection) {
            System.out.printf("%2d. %s%n", index++, element);
        }
    }

    /**
     * Wildcard with upper bound: processes any list containing Person or its subclasses (Student, Faculty, etc.).
     */
    public static void displayPersonDirectory(List<? extends Person> people) {
        System.out.println("--- Person Directory (Bounded Wildcard ? extends Person) ---");
        for (Person p : people) {
            System.out.printf("Name: %-20s | Role: %s%n", p.getFullName(), p.getRoleDescription());
        }
    }

    /**
     * Wildcard with lower bound: populates student entries into any superclass collection.
     */
    public static void transferStudents(List<Student> source, List<? super Student> destination) {
        destination.addAll(source);
    }

    @Override
    public String toString() {
        return String.format("RecordContainer['%s', items=%d]", containerLabel, records.size());
    }
}
