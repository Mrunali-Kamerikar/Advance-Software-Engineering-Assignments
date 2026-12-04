# Project Structure

## Directory Layout

```
admission-library/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── admission/
│                   ├── core/              # Core domain classes
│                   │   ├── Student.java
│                   │   ├── Course.java
│                   │   ├── Application.java
│                   │   ├── EducationHistory.java
│                   │   ├── EducationRecord.java
│                   │   ├── EntranceExamScore.java
│                   │   └── Curriculum.java
│                   ├── criteria/          # Selection criteria system
│                   │   ├── SelectionCriteria.java (interface)
│                   │   ├── AcademicCriteria.java
│                   │   ├── EntranceExamCriteria.java
│                   │   └── CompositeCriteria.java
│                   ├── process/           # Admission process workflows
│                   │   ├── AdmissionProcess.java (abstract)
│                   │   ├── UndergraduateAdmissionProcess.java
│                   │   └── PostgraduateAdmissionProcess.java
│                   ├── payment/           # Payment processing
│                   │   ├── Payment.java
│                   │   └── PaymentManager.java
│                   ├── counselling/       # Counselling system
│                   │   ├── CounsellingSession.java
│                   │   ├── SeatAllocation.java
│                   │   └── AllocatedSeat.java
│                   ├── util/              # Utility classes
│                   │   ├── MeritListGenerator.java
│                   │   ├── MeritList.java
│                   │   └── MeritListItem.java
│                   └── dashboard/         # Console interface
│                       └── AdmissionDashboard.java
├── README.md                  # Project documentation
├── PROJECT_STRUCTURE.md       # This file
├── build.bat                  # Windows build script
└── run.bat                    # Windows run script
```

## Class Relationships

### Core Classes
- **Student** → uses → EducationHistory, List<EntranceExamScore>
- **EducationHistory** → contains → List<EducationRecord>
- **Course** → contains → Curriculum, List<String> prerequisites
- **Application** → references → Student, Course

### Criteria System
- **SelectionCriteria** ← implemented by → AcademicCriteria, EntranceExamCriteria, CompositeCriteria
- **CompositeCriteria** → contains → List<SelectionCriteria>

### Process Classes
- **AdmissionProcess** ← extended by → UndergraduateAdmissionProcess, PostgraduateAdmissionProcess
- **AdmissionProcess** → uses → SelectionCriteria, PaymentManager

### Payment System
- **PaymentManager** → manages → ConcurrentHashMap<String, Payment>
- **Payment** → references → applicationId

### Counselling System
- **CounsellingSession** → contains → List<String> registeredStudents
- **SeatAllocation** → contains → List<AllocatedSeat>
- **AllocatedSeat** → references → applicationId, studentId, courseId

### Utility Classes
- **MeritListGenerator** → uses → ExecutorService for parallel processing
- **MeritList** → contains → List<MeritListItem>
- **MeritListItem** → references → applicationId, studentId

## Design Patterns Used

1. **Template Method Pattern**: AdmissionProcess defines the skeleton of admission workflow
2. **Strategy Pattern**: Different SelectionCriteria implementations for different courses
3. **Composite Pattern**: CompositeCriteria combines multiple criteria
4. **Factory Pattern**: AdmissionProcessFactory (implicit in dashboard)
5. **Singleton Pattern**: PaymentManager instance per process

## Thread Safety Mechanisms

1. **ConcurrentHashMap**: Thread-safe maps for students, courses, applications
2. **ReentrantLock**: Fine-grained locking in Student and Payment classes
3. **AtomicBoolean**: Lock-free state management in Application class
4. **ExecutorService**: Managed thread pool for parallel merit list generation
5. **CompletableFuture**: Asynchronous processing of merit lists

## Data Flow

1. **Application Submission**:
   Student → Application → AdmissionProcess → SelectionCriteria → Payment → Counselling

2. **Merit List Generation**:
   Applications → MeritListGenerator → MeritList → MeritListItem

3. **Seat Allocation**:
   MeritList → CounsellingSession → SeatAllocation → AllocatedSeat

## Extension Points

1. **Custom Criteria**: Implement SelectionCriteria interface
2. **Custom Processes**: Extend AdmissionProcess class
3. **Custom Courses**: Extend Course class
4. **Custom Payment Methods**: Extend Payment class