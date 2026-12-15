# JAVA CONCEPT MAPPING: CE3 SYLLABUS TO SOURCE CODE
## Chitkara University | Department of Computer Science & Engineering
### Course Code: 25CSE0202 | Course Title: Programming in Java (CE3 Milestone)

This document provides an exhaustive, verifiable mapping between each theoretical topic prescribed in the **CE3 Official Syllabus Notification** and its practical implementation in the **Student Performance Tracker** codebase.

---

| # | Official CE3 Syllabus Concept | Implementation Class(es) & Package | Practical Usage in Student Tracker Project |
|---|---|---|---|
| **1** | **Classes & Objects, Constructors** | `com.studenttracker.model.Student`, `Subject`, `Marks` | Encapsulates student credentials, subject attributes, parameterized constructors with constructor chaining. |
| **2** | **`this` and `static` keywords** | `com.studenttracker.model.Person`, `Student` | `this(...)` for constructor delegation; `static int studentInstanceCounter` tracks live objects across sessions. |
| **3** | **Inheritance & Polymorphism** | `Person` (abstract), `Student` (subclass), `User` (subclass) | `Student` extends `Person`; polymorphic method overriding of `getRoleDescription()` and `toString()`. |
| **4** | **Abstraction & Interfaces** | `Person.java`, `Comparable<Student>`, `Runnable` | Abstract contract enforcement; natural ordering interface; concurrency interface. |
| **5** | **Multi-Dimensional Arrays** | `com.studenttracker.util.ConceptDemoRunner#demoMultiDimArrays` | Multi-dimensional matrix (`double[][] marksMatrix`) calculating student-subject average matrices. |
| **6** | **String Immutability & Pool** | `ConceptDemoRunner#demoStringConcepts` | Demonstrates literal allocation vs `new String()`, heap vs constant pool, `intern()`, `==` vs `.equals()`. |
| **7** | **StringBuilder & StringBuffer** | `ConceptDemoRunner#demoStringConcepts`, `ConsoleTable` | Dynamic report string generation; non-synchronized vs synchronized thread-safe string mutation. |
| **8** | **Wrapper Classes & Autoboxing** | `ConceptDemoRunner#demoOopAndWrappers` *(CE3 Sheet Q1)* | Conversion between primitive `int` and `Integer` wrapper for collection compatibility. |
| **9** | **Exception Handling (`try`, `catch`, `finally`, `multi-catch`)** | `InputValidator`, `ConceptDemoRunner#demoExceptionHandling` *(CE3 Sheet Q4, Q10)* | Graceful error recovery from invalid inputs and division by zero with guaranteed `finally` execution. |
| **10** | **Custom Exceptions** | `StudentNotFoundException`, `InvalidMarksException`, `DuplicateStudentException`, `DatabaseOperationException` | Domain-specific error handling; prevents out-of-range marks and duplicate roll numbers. |
| **11** | **Exception Propagation (`throw`, `throws`)** | `StudentDAO`, `MarksService`, `StudentService` | Low-level `SQLException` caught and re-thrown as typed `DatabaseOperationException`. |
| **12** | **`ArrayList` (Dynamic Collections)** | `StudentDAO#findAll`, `ConceptDemoRunner` *(CE3 Sheet Q2, Q8, Q13)* | Dynamic storage of student lists and calculation of average marks. |
| **13** | **`LinkedList` (Deque & Queue)** | `ConceptDemoRunner` *(CE3 Sheet Q11)*, `ProducerConsumerBuffer` | Double-ended list demonstrating `removeFirst()` and `removeLast()` operations. |
| **14** | **`HashSet` & `LinkedHashSet`** | `ConceptDemoRunner` *(CE3 Sheet Q5, Q14)* | Unique attendee / product ID deduplication; preserving insertion order. |
| **15** | **`TreeSet` (Sorted Unique)** | `ConceptDemoRunner` *(CE3 Sheet Q6, Q9)* | Ascending sorted uniqueness and reporting skipped duplicates. |
| **16** | **`HashMap`, `LinkedHashMap`, `TreeMap`** | `AttendanceDAO`, `PerformanceService#getClassStatistics`, `ConceptDemoRunner` | Key-value indexing by ID; preserving order; sorting subjects by alphabetical codes. |
| **17** | **`PriorityQueue`** | `ConceptDemoRunner#demoCollectionsFramework` | Prioritizing academic scholarship candidates based on reverse-order natural rank. |
| **18** | **`Iterator` & `ListIterator`** | `ConceptDemoRunner#demoCollectionsFramework` | Forward iteration and bidirectional list traversal with previous/next navigation. |
| **19** | **`Comparable` & `Comparator`** | `Student#compareTo`, `PerformanceReport#compareTo`, `PerformanceService` | Natural ranking by Roll Number; custom multi-criteria sorting by Percentage and Attendance. |
| **20** | **Collections Utility Methods** | `PerformanceService`, `ConceptDemoRunner` | `Collections.sort()`, `Collections.max()`, `Collections.unmodifiableList()`. |
| **21** | **Thread & Runnable (`start`, `run`, `sleep`, `join`, `interrupt`)** | `com.studenttracker.concurrency.ConcurrentReportGenerator` | Background worker thread generating academic performance documents asynchronously. |
| **22** | **Thread Lifecycle States** | `ConcurrentReportGenerator#getWorkerState` | Tracing `NEW`, `RUNNABLE`, `TIMED_WAITING`, `TERMINATED` states during execution. |
| **23** | **Synchronization & Intrinsic Locks** | `com.studenttracker.concurrency.ProducerConsumerBuffer` | `synchronized` methods, critical section locking, race condition mitigation. |
| **24** | **Inter-Thread Communication (`wait`, `notify`, `notifyAll`)** | `ProducerConsumerBuffer#produce`, `consume` | Guarded blocks coordinating producer and consumer thread synchronization. |
| **25** | **JDBC Architecture & DriverManager** | `com.studenttracker.database.DatabaseConnection` | Driver loading via `Class.forName()`, `DriverManager.getConnection()`, URL parameterization. |
| **26** | **`PreparedStatement` & Safe SQL** | `StudentDAO`, `SubjectDAO`, `MarksDAO`, `AttendanceDAO` | Parameter binding (`?`), preventing SQL injection attacks, transactional updates. |
| **27** | **`ResultSet` Processing & Object Mapping** | All DAO classes | Cursor traversal (`rs.next()`), typed getters (`getInt()`, `getString()`, `getDouble()`), entity hydration. |
| **28** | **Lambda Expressions & Stream API** | `PerformanceService#getTopPerformers`, `getClassStatistics` | Stream pipelines using `filter()`, `map()`, `sorted()`, `distinct()`, `limit()`, `skip()`. |
| **29** | **Generics & Wildcards** | `com.studenttracker.util.RecordContainer<T>` | Type-safe container with bounded types (`<T extends Comparable<T>>`) and wildcards (`? extends Person`). |
| **30** | **Byte Streams (`FileInputStream`, `FileOutputStream`)** | `com.studenttracker.util.FileHandler#copyFileByteStreams` | Raw binary copying and byte-level backup creation of student data files. |
| **31** | **Character Streams (`FileReader`, `FileWriter`, `PrintWriter`)** | `FileHandler#exportPerformanceToCSV`, `ReportService` | High-level buffered text file generation and CSV export/import parsing. |
| **32** | **`StreamTokenizer`** | `FileHandler#parseScoresUsingStreamTokenizer` | Tokenizing whitespace and comma-delimited numeric scores from raw academic files. |
