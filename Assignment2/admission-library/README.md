# Student Admission System Library

A comprehensive, reusable Java library for managing student admission processes with support for courses, selection criteria, merit lists, counselling, and payments.

## Features

### Core Functionality
- **Student Management**: Handle student profiles, education history, and entrance exam scores
- **Course Management**: Manage courses with curriculum, prerequisites, duration, and fees
- **Application Processing**: Complete workflow from application submission to admission
- **Selection Criteria**: Flexible, composable criteria system for eligibility checking
- **Merit List Generation**: Automated ranking based on configurable criteria
- **Counselling System**: Schedule sessions and manage seat allocation
- **Payment Processing**: Handle application fees, admission fees, and other payments

### Java Features Demonstrated
- **Inheritance**: Base classes (Student, Course, Application) with specialized implementations
- **Interfaces**: SelectionCriteria interface for pluggable eligibility checking
- **Template Method Pattern**: AdmissionProcess defines workflow skeleton
- **Composite Pattern**: CompositeCriteria for combining multiple selection criteria
- **Strategy Pattern**: Different admission processes for undergraduate/postgraduate
- **Multi-threading**: Parallel merit list generation using ExecutorService
- **Thread Safety**: Concurrent collections, atomic operations, and locks
- **Encapsulation**: Private fields with controlled access through methods
- **Collections**: Lists, Maps, ConcurrentCollections for data management

## Architecture

### Package Structure
```
com.admission.core          - Core domain classes (Student, Course, Application)
com.admission.criteria      - Selection criteria and eligibility checking
com.admission.process       - Admission process workflows (Template Pattern)
com.admission.payment       - Payment processing and management
com.admission.counselling   - Counselling sessions and seat allocation
com.admission.util          - Utility classes (MeritListGenerator)
com.admission.dashboard     - Console-based dashboard interface
```

### Key Classes

#### Core Classes
- **Student**: Student profile with education history and entrance scores
- **Course**: Course information with curriculum and seat management
- **Application**: Application status tracking and workflow
- **EducationRecord**: Academic qualification details
- **EntranceExamScore**: Entrance exam performance data
- **Curriculum**: Course subjects and credits

#### Criteria System
- **SelectionCriteria**: Interface for eligibility checking
- **AcademicCriteria**: Academic performance-based selection
- **EntranceExamCriteria**: Entrance exam-based selection
- **CompositeCriteria**: Combine multiple criteria (AND/OR logic)

#### Process Classes
- **AdmissionProcess**: Abstract template for admission workflow
- **UndergraduateAdmissionProcess**: Specialized for bachelor's programs
- **PostgraduateAdmissionProcess**: Specialized for master's/PhD programs

#### Payment System
- **Payment**: Individual payment with thread-safe processing
- **PaymentManager**: Centralized payment management

#### Counselling System
- **CounsellingSession**: Session scheduling and registration
- **SeatAllocation**: Seat allocation during counselling
- **AllocatedSeat**: Individual seat allocation record

#### Utility Classes
- **MeritListGenerator**: Parallel merit list generation
- **MeritList**: Ranked list of candidates
- **MeritListItem**: Individual merit list entry

## Usage

### Basic Example

```java
// Create a student
Student student = new Student("STU001", "John Doe", 
    LocalDate.of(2002, 5, 15), "john@email.com", "9876543210");

// Add education history
EducationRecord record = new EducationRecord("High School", "Class XII", 
    "Science", EducationRecord.INTERMEDIATE, 85.5, 2020, "CBSE");
student.getEducationHistory().addRecord(record);

// Add entrance exam score
EntranceExamScore score = new EntranceExamScore("JEE Main", 250, 300, 
    95.5, 1500, LocalDate.of(2023, 4, 10), "JEE2023001");
student.addEntranceScore(score);

// Create a course
Course course = new Course("CS101", "B.Tech Computer Science", 
    "Computer Science", 4, 60, 500000.0, "Bachelors");

// Set up selection criteria
CompositeCriteria criteria = new CompositeCriteria(true);
criteria.addCriteria(new AcademicCriteria(EducationRecord.INTERMEDIATE, 
    null, 50.0, 2020, 0.6));
criteria.addCriteria(new EntranceExamCriteria("JEE Main", 100, 
    75.0, 10000, 0.4));

// Process admission
AdmissionProcess process = new UndergraduateAdmissionProcess(criteria);
Application application = process.processAdmission(student, course, 1);
```

### Running the Dashboard

Compile and run the dashboard:

```bash
cd admission-library/src/main/java
javac com/admission/dashboard/AdmissionDashboard.java
java com.admission.dashboard.AdmissionDashboard
```

The dashboard provides:
- Student management (add, view, education records, exam scores)
- Course management (add, view, prerequisites, curriculum)
- Application processing (submit, view applications)
- Merit list generation (single course or parallel processing)
- Counselling management (schedule sessions, register students, allocate seats)
- Payment viewing
- System statistics
- Sample data loading

## Thread Safety

The library implements thread-safe operations:
- **ConcurrentHashMap**: Thread-safe collections for shared data
- **ReentrantLock**: Fine-grained locking for critical sections
- **AtomicBoolean**: Lock-free atomic operations for state management
- **ExecutorService**: Parallel processing with managed thread pools

## Extensibility

The library is designed for easy extension:

1. **Custom Selection Criteria**: Implement SelectionCriteria interface
2. **Custom Admission Processes**: Extend AdmissionProcess class
3. **Specialized Courses**: Extend Course class for specific course types
4. **Custom Payment Methods**: Extend Payment class for new payment types

## Compilation

The library can be compiled using standard Java tools:

```bash
# Compile all classes
javac -d build src/main/java/com/admission/**/*.java

# Run the dashboard
java -cp build com.admission.dashboard.AdmissionDashboard
```

## Requirements

- Java 8 or higher
- No external dependencies (pure Java SE)

## License

This is a demonstration project for academic purposes.