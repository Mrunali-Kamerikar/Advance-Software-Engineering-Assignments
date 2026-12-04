# Java Features Demonstrated in Admission Library

## 1. Inheritance

### Example: Course Hierarchy
```java
// Base class
public class Course {
    protected String courseId;
    protected String courseName;
    // ... common properties
}

// Specialized courses can extend Course
public class EngineeringCourse extends Course {
    private String specialization;
    // ... engineering-specific properties
}
```

### Example: Admission Process Hierarchy
```java
// Abstract base class
public abstract class AdmissionProcess {
    public final Application processAdmission(Student student, Course course, int preferenceOrder) {
        // Template method defining workflow
    }
}

// Specialized implementations
public class UndergraduateAdmissionProcess extends AdmissionProcess {
    @Override
    protected void completeProcessing(Application application) {
        // UG-specific processing
    }
}

public class PostgraduateAdmissionProcess extends AdmissionProcess {
    @Override
    protected void completeProcessing(Application application) {
        // PG-specific processing
    }
}
```

## 2. Interfaces

### Example: SelectionCriteria Interface
```java
public interface SelectionCriteria {
    boolean isEligible(Student student, Course course);
    double calculateMeritScore(Student student, Course course);
    String getCriteriaDescription();
}
```

Multiple implementations provide different selection strategies:
- `AcademicCriteria`: Based on academic performance
- `EntranceExamCriteria`: Based on entrance exam scores
- `CompositeCriteria`: Combines multiple criteria

## 3. Abstract Classes

### Example: AdmissionProcess
```java
public abstract class AdmissionProcess {
    // Template method - final so subclasses can't override
    public final Application processAdmission(Student student, Course course, int preferenceOrder) {
        if (!validateEligibility(student, course)) {
            return createRejectedApplication(...);
        }
        Application application = createApplication(student, course, preferenceOrder);
        submitApplication(application);
        // ... more steps
        completeProcessing(application); // Abstract method
        return application;
    }

    // Abstract method - must be implemented by subclasses
    protected abstract void completeProcessing(Application application);

    // Hook methods - can be overridden
    protected boolean verifyDocuments(Application application) {
        return true; // Default implementation
    }
}
```

## 4. Template Method Pattern

The `AdmissionProcess` class demonstrates the Template Method pattern:
- Defines the skeleton of the admission algorithm
- Allows subclasses to override specific steps
- Ensures consistent workflow across different admission types

## 5. Composite Pattern

### Example: CompositeCriteria
```java
public class CompositeCriteria implements SelectionCriteria {
    private List<SelectionCriteria> criteriaList;
    private boolean requireAll; // AND or OR logic

    public void addCriteria(SelectionCriteria criteria) {
        criteriaList.add(criteria);
    }

    @Override
    public boolean isEligible(Student student, Course course) {
        if (requireAll) {
            return criteriaList.stream()
                    .allMatch(criteria -> criteria.isEligible(student, course));
        } else {
            return criteriaList.stream()
                    .anyMatch(criteria -> criteria.isEligible(student, course));
        }
    }
}
```

## 6. Strategy Pattern

Different selection strategies can be plugged in:
```java
// Use academic criteria
SelectionCriteria criteria = new AcademicCriteria(level, degree, percentage, year, weight);

// Use entrance exam criteria
SelectionCriteria criteria = new EntranceExamCriteria(exam, minScore, percentile, rank, weight);

// Use composite criteria
CompositeCriteria composite = new CompositeCriteria(true);
composite.addCriteria(new AcademicCriteria(...));
composite.addCriteria(new EntranceExamCriteria(...));
```

## 7. Multi-threading

### Example: Parallel Merit List Generation
```java
public class MeritListGenerator {
    private ExecutorService executorService;

    public MeritListGenerator() {
        this.executorService = Executors.newFixedThreadPool(4);
    }

    public MeritList generateMeritList(List<Application> applications, Course course) {
        // Sort by merit score in parallel
        CompletableFuture<List<Application>> sortedFuture = CompletableFuture.supplyAsync(() -> {
            return applications.stream()
                    .sorted(Comparator.comparingDouble(Application::getMeritScore).reversed())
                    .toList();
        }, executorService);

        try {
            List<Application> sortedApplications = sortedFuture.get();
            // ... process sorted applications
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
        }
    }

    public List<MeritList> generateMeritListsParallel(
            ConcurrentHashMap<String, List<Application>> courseApplicationsMap,
            ConcurrentHashMap<String, Course> courseMap) {
        
        List<CompletableFuture<MeritList>> futures = new ArrayList<>();

        for (String courseId : courseApplicationsMap.keySet()) {
            CompletableFuture<MeritList> future = CompletableFuture.supplyAsync(() -> {
                // Generate merit list for each course in parallel
            }, executorService);
            futures.add(future);
        }

        // Wait for all to complete
        CompletableFuture<Void> allFutures = CompletableFuture.allOf(
                futures.toArray(new CompletableFuture[0]));
    }
}
```

## 8. Thread Safety

### Example: ConcurrentHashMap
```java
private ConcurrentHashMap<String, Student> students;
private ConcurrentHashMap<String, Course> courses;
private ConcurrentHashMap<String, Application> applications;
```

### Example: ReentrantLock
```java
public class Student {
    private final ReentrantLock lock = new ReentrantLock();

    public void addEntranceScore(EntranceExamScore score) {
        lock.lock();
        try {
            entranceScores.add(score);
        } finally {
            lock.unlock();
        }
    }
}
```

### Example: AtomicBoolean
```java
public class Application {
    private final AtomicBoolean locked = new AtomicBoolean(false);

    public boolean updateStatus(ApplicationStatus newStatus) {
        if (locked.compareAndSet(false, true)) {
            try {
                this.status = newStatus;
                return true;
            } finally {
                locked.set(false);
            }
        }
        return false;
    }
}
```

## 9. Encapsulation

### Example: Private Fields with Controlled Access
```java
public class Student {
    private String studentId;
    private String name;
    private LocalDate dateOfBirth;

    // Public getters
    public String getStudentId() { return studentId; }
    public String getName() { return name; }

    // Public setters with validation could be added
    public void setName(String name) { 
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }
}
```

## 10. Collections Framework

### Example: Various Collection Types
```java
// ArrayList for ordered collections
private List<EntranceExamScore> entranceScores = new ArrayList<>();
private List<String> prerequisites = new ArrayList<>();

// HashMap for key-value pairs
private Map<String, Course> courses = new HashMap<>();

// ConcurrentHashMap for thread-safe maps
private ConcurrentHashMap<String, Student> students = new ConcurrentHashMap<>();

// Stream API for functional operations
students.values().stream()
    .filter(student -> student.getAge() >= 18)
    .sorted(Comparator.comparing(Student::getName))
    .collect(Collectors.toList());
```

## 11. Enums

### Example: Application Status
```java
public enum ApplicationStatus {
    DRAFT, SUBMITTED, UNDER_REVIEW, DOCUMENT_VERIFICATION, 
    MERIT_LIST_GENERATED, COUNSELLING_SCHEDULED, 
    SEAT_ALLOCATED, PAYMENT_PENDING, PAYMENT_COMPLETED, 
    ADMITTED, REJECTED, WITHDRAWN, ADMISSION_CONFIRMED
}
```

### Example: Payment Status and Type
```java
public enum PaymentStatus {
    PENDING, PROCESSING, COMPLETED, FAILED, REFUNDED
}

public enum PaymentType {
    APPLICATION_FEE, ADMISSION_FEE, TUITION_FEE, OTHER
}
```

## 12. Exception Handling

### Example: Try-Catch with Resource Management
```java
public boolean processPayment(String paymentMethod) {
    if (processing.compareAndSet(false, true)) {
        try {
            this.paymentMethod = paymentMethod;
            this.status = PaymentStatus.PROCESSING;
            Thread.sleep(100); // Simulate processing
            this.status = PaymentStatus.COMPLETED;
            return true;
        } catch (InterruptedException e) {
            this.status = PaymentStatus.FAILED;
            Thread.currentThread().interrupt();
            return false;
        } finally {
            processing.set(false);
        }
    }
    return false;
}
```

## 13. Lambda Expressions and Streams

### Example: Stream Operations
```java
// Filter and sort applications
List<Application> eligibleApplications = applications.stream()
    .filter(app -> app.getStatus() == Application.ApplicationStatus.MERIT_LIST_GENERATED)
    .sorted(Comparator.comparingDouble(Application::getMeritScore).reversed())
    .toList();

// Calculate total payments
double total = payments.stream()
    .filter(p -> p.getStatus() == Payment.PaymentStatus.COMPLETED)
    .mapToDouble(Payment::getAmount)
    .sum();

// Find student by criteria
Student found = students.values().stream()
    .filter(student -> student.getAge() >= 18)
    .findFirst()
    .orElse(null);
```

## 14. Generics

### Example: Generic Method
```java
public <T> List<T> filterList(List<T> list, Predicate<T> predicate) {
    return list.stream()
            .filter(predicate)
            .collect(Collectors.toList());
}
```

## 15. Date and Time API

### Example: LocalDate Usage
```java
import java.time.LocalDate;

LocalDate dob = LocalDate.of(2002, 5, 15);
LocalDate examDate = LocalDate.parse("2023-04-10");
int age = LocalDate.now().getYear() - dob.getYear();
```

## 16. Builder Pattern (Implicit)

### Example: Object Construction
```java
Student student = new Student("STU001", "John Doe", 
    LocalDate.of(2002, 5, 15), "john@email.com", "9876543210");

EducationRecord record = new EducationRecord("High School", "Class XII", 
    "Science", EducationRecord.INTERMEDIATE, 85.5, 2020, "CBSE");
```

## Summary

This library demonstrates advanced Java features including:
- **OOP Principles**: Inheritance, encapsulation, polymorphism
- **Design Patterns**: Template Method, Strategy, Composite
- **Concurrency**: Multi-threading, thread safety, parallel processing
- **Functional Programming**: Lambdas, streams, predicates
- **Modern Java**: Date/Time API, enums, generics
- **Collections**: Various collection types and stream operations

The library is designed to be reusable, extensible, and thread-safe, making it suitable for real-world admission system implementations.