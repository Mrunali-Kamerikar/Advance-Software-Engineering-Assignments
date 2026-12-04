package com.admission.dashboard;

import com.admission.core.*;
import com.admission.criteria.*;
import com.admission.process.*;
import com.admission.payment.*;
import com.admission.counselling.*;
import com.admission.util.*;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Console-based dashboard for the admission system.
 * Demonstrates the complete functionality of the admission library.
 */
public class AdmissionDashboard {
    private ConcurrentHashMap<String, Student> students;
    private ConcurrentHashMap<String, Course> courses;
    private ConcurrentHashMap<String, Application> applications;
    private ConcurrentHashMap<String, List<Application>> courseApplicationsMap;
    private ConcurrentHashMap<String, AdmissionProcess> admissionProcesses;
    private PaymentManager paymentManager;
    private MeritListGenerator meritListGenerator;
    private ConcurrentHashMap<String, CounsellingSession> counsellingSessions;
    private Scanner scanner;

    public AdmissionDashboard() {
        this.students = new ConcurrentHashMap<>();
        this.courses = new ConcurrentHashMap<>();
        this.applications = new ConcurrentHashMap<>();
        this.courseApplicationsMap = new ConcurrentHashMap<>();
        this.admissionProcesses = new ConcurrentHashMap<>();
        this.paymentManager = new PaymentManager();
        this.meritListGenerator = new MeritListGenerator();
        this.counsellingSessions = new ConcurrentHashMap<>();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     STUDENT ADMISSION SYSTEM - DASHBOARD                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();

        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    manageStudents();
                    break;
                case 2:
                    manageCourses();
                    break;
                case 3:
                    processApplications();
                    break;
                case 4:
                    generateMeritLists();
                    break;
                case 5:
                    manageCounselling();
                    break;
                case 6:
                    viewPayments();
                    break;
                case 7:
                    displayStatistics();
                    break;
                case 8:
                    loadSampleData();
                    break;
                case 0:
                    System.out.println("Thank you for using the Admission System. Goodbye!");
                    meritListGenerator.shutdown();
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        }
    }

    private void displayMainMenu() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("MAIN MENU");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Process Applications");
        System.out.println("4. Generate Merit Lists");
        System.out.println("5. Manage Counselling");
        System.out.println("6. View Payments");
        System.out.println("7. Display Statistics");
        System.out.println("8. Load Sample Data");
        System.out.println("0. Exit");
        System.out.println("═══════════════════════════════════════════════════════════");
    }

    private void manageStudents() {
        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Add Education Record");
            System.out.println("4. Add Entrance Exam Score");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter choice: ");
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    addEducationRecord();
                    break;
                case 4:
                    addEntranceScore();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void addStudent() {
        System.out.println("\n--- ADD NEW STUDENT ---");
        String studentId = getStringInput("Student ID: ");
        String name = getStringInput("Name: ");
        String dobStr = getStringInput("Date of Birth (YYYY-MM-DD): ");
        String email = getStringInput("Email: ");
        String phone = getStringInput("Phone: ");

        try {
            LocalDate dob = LocalDate.parse(dobStr);
            Student student = new Student(studentId, name, dob, email, phone);
            students.put(studentId, student);
            System.out.println("Student added successfully!");
        } catch (Exception e) {
            System.out.println("Invalid date format. Student not added.");
        }
    }

    private void viewAllStudents() {
        System.out.println("\n--- ALL STUDENTS ---");
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        
        System.out.printf("%-15s %-20s %-12s %-25s %-15s%n", 
            "Student ID", "Name", "Age", "Email", "Phone");
        System.out.println("─────────────────────────────────────────────────────────────────────────────");
        
        for (Student student : students.values()) {
            System.out.printf("%-15s %-20s %-12d %-25s %-15s%n",
                student.getStudentId(),
                student.getName(),
                student.getAge(),
                student.getEmail(),
                student.getPhone());
        }
    }

    private void addEducationRecord() {
        System.out.println("\n--- ADD EDUCATION RECORD ---");
        String studentId = getStringInput("Student ID: ");
        Student student = students.get(studentId);
        
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Education Levels: 1=High School, 2=Intermediate, 3=Bachelors, 4=Masters, 5=PhD");
        int level = getIntInput("Level: ");
        String institution = getStringInput("Institution: ");
        String degree = getStringInput("Degree: ");
        String field = getStringInput("Field of Study: ");
        double percentage = getDoubleInput("Percentage: ");
        int year = getIntInput("Year of Completion: ");
        String board = getStringInput("Board/University: ");

        EducationRecord record = new EducationRecord(institution, degree, field, level, percentage, year, board);
        student.getEducationHistory().addRecord(record);
        System.out.println("Education record added successfully!");
    }

    private void addEntranceScore() {
        System.out.println("\n--- ADD ENTRANCE EXAM SCORE ---");
        String studentId = getStringInput("Student ID: ");
        Student student = students.get(studentId);
        
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        String examName = getStringInput("Exam Name: ");
        double score = getDoubleInput("Score: ");
        double maxScore = getDoubleInput("Maximum Score: ");
        double percentile = getDoubleInput("Percentile: ");
        int rank = getIntInput("Rank: ");
        String dateStr = getStringInput("Exam Date (YYYY-MM-DD): ");
        String regNo = getStringInput("Registration Number: ");

        try {
            LocalDate examDate = LocalDate.parse(dateStr);
            EntranceExamScore examScore = new EntranceExamScore(examName, score, maxScore, percentile, rank, examDate, regNo);
            student.addEntranceScore(examScore);
            System.out.println("Entrance exam score added successfully!");
        } catch (Exception e) {
            System.out.println("Invalid date format. Score not added.");
        }
    }

    private void manageCourses() {
        while (true) {
            System.out.println("\n--- COURSE MANAGEMENT ---");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Add Course Prerequisite");
            System.out.println("4. Add Subject to Curriculum");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter choice: ");
            
            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    addPrerequisite();
                    break;
                case 4:
                    addSubject();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void addCourse() {
        System.out.println("\n--- ADD NEW COURSE ---");
        String courseId = getStringInput("Course ID: ");
        String courseName = getStringInput("Course Name: ");
        String department = getStringInput("Department: ");
        int duration = getIntInput("Duration (years): ");
        int seats = getIntInput("Total Seats: ");
        double fee = getDoubleInput("Course Fee: ");
        String degreeType = getStringInput("Degree Type (Bachelors/Masters/PhD): ");

        Course course = new Course(courseId, courseName, department, duration, seats, fee, degreeType);
        courses.put(courseId, course);
        courseApplicationsMap.put(courseId, new ArrayList<>());
        
        // Set up admission process based on degree type
        SelectionCriteria criteria = createDefaultCriteria(degreeType);
        AdmissionProcess process;
        if (degreeType.equalsIgnoreCase("Bachelors")) {
            process = new UndergraduateAdmissionProcess(criteria);
        } else {
            process = new PostgraduateAdmissionProcess(criteria);
        }
        admissionProcesses.put(courseId, process);
        
        System.out.println("Course added successfully!");
    }

    private SelectionCriteria createDefaultCriteria(String degreeType) {
        if (degreeType.equalsIgnoreCase("Bachelors")) {
            // For bachelors: require 12th grade with minimum percentage
            return new AcademicCriteria(
                EducationRecord.INTERMEDIATE, 
                null, 
                50.0, 
                2020, 
                0.6
            );
        } else {
            // For masters/PhD: require bachelor's degree + entrance exam
            CompositeCriteria composite = new CompositeCriteria(true);
            composite.addCriteria(new AcademicCriteria(
                EducationRecord.BACHELORS, 
                null, 
                55.0, 
                2020, 
                0.4
            ));
            composite.addCriteria(new EntranceExamCriteria(
                "GATE", 
                30.0, 
                85.0, 
                1000, 
                0.6
            ));
            return composite;
        }
    }

    private void viewAllCourses() {
        System.out.println("\n--- ALL COURSES ---");
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        
        System.out.printf("%-10s %-30s %-20s %-8s %-8s %-10s %-12s%n", 
            "ID", "Name", "Department", "Duration", "Seats", "Available", "Fee");
        System.out.println("─────────────────────────────────────────────────────────────────────────────────────────");
        
        for (Course course : courses.values()) {
            System.out.printf("%-10s %-30s %-20s %-8d %-8d %-10d %-12.2f%n",
                course.getCourseId(),
                course.getCourseName(),
                course.getDepartment(),
                course.getDurationYears(),
                course.getTotalSeats(),
                course.getAvailableSeats(),
                course.getCourseFee());
        }
    }

    private void addPrerequisite() {
        System.out.println("\n--- ADD PREREQUISITE ---");
        String courseId = getStringInput("Course ID: ");
        Course course = courses.get(courseId);
        
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        String prerequisite = getStringInput("Prerequisite: ");
        course.addPrerequisite(prerequisite);
        System.out.println("Prerequisite added successfully!");
    }

    private void addSubject() {
        System.out.println("\n--- ADD SUBJECT TO CURRICULUM ---");
        String courseId = getStringInput("Course ID: ");
        Course course = courses.get(courseId);
        
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        String subject = getStringInput("Subject Name: ");
        course.getCurriculum().addSubject(subject);
        System.out.println("Subject added to curriculum successfully!");
    }

    private void processApplications() {
        while (true) {
            System.out.println("\n--- APPLICATION PROCESSING ---");
            System.out.println("1. Submit New Application");
            System.out.println("2. View All Applications");
            System.out.println("3. View Applications by Course");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter choice: ");
            
            switch (choice) {
                case 1:
                    submitApplication();
                    break;
                case 2:
                    viewAllApplications();
                    break;
                case 3:
                    viewApplicationsByCourse();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void submitApplication() {
        System.out.println("\n--- SUBMIT APPLICATION ---");
        String studentId = getStringInput("Student ID: ");
        Student student = students.get(studentId);
        
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        String courseId = getStringInput("Course ID: ");
        Course course = courses.get(courseId);
        
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        int preference = getIntInput("Preference Order (1-5): ");
        
        AdmissionProcess process = admissionProcesses.get(courseId);
        if (process == null) {
            System.out.println("Admission process not configured for this course.");
            return;
        }

        System.out.println("Processing application...");
        Application application = process.processAdmission(student, course, preference);
        
        applications.put(application.getApplicationId(), application);
        courseApplicationsMap.get(courseId).add(application);
        
        System.out.println("Application submitted successfully!");
        System.out.println("Application ID: " + application.getApplicationId());
        System.out.println("Status: " + application.getStatus());
        System.out.println("Merit Score: " + application.getMeritScore());
    }

    private void viewAllApplications() {
        System.out.println("\n--- ALL APPLICATIONS ---");
        if (applications.isEmpty()) {
            System.out.println("No applications found.");
            return;
        }
        
        System.out.printf("%-36s %-20s %-20s %-10s %-10s %-10s%n", 
            "Application ID", "Student Name", "Course", "Preference", "Status", "Merit Score");
        System.out.println("─────────────────────────────────────────────────────────────────────────────────────────────────");
        
        for (Application app : applications.values()) {
            System.out.printf("%-36s %-20s %-20s %-10d %-10s %-10.2f%n",
                app.getApplicationId(),
                app.getStudent().getName(),
                app.getCourse().getCourseName(),
                app.getPreferenceOrder(),
                app.getStatus(),
                app.getMeritScore());
        }
    }

    private void viewApplicationsByCourse() {
        System.out.println("\n--- APPLICATIONS BY COURSE ---");
        String courseId = getStringInput("Course ID: ");
        
        List<Application> courseApps = courseApplicationsMap.get(courseId);
        if (courseApps == null || courseApps.isEmpty()) {
            System.out.println("No applications found for this course.");
            return;
        }
        
        System.out.printf("%-36s %-20s %-10s %-10s %-10s%n", 
            "Application ID", "Student Name", "Preference", "Status", "Merit Score");
        System.out.println("─────────────────────────────────────────────────────────────────────────────");
        
        for (Application app : courseApps) {
            System.out.printf("%-36s %-20s %-10d %-10s %-10.2f%n",
                app.getApplicationId(),
                app.getStudent().getName(),
                app.getPreferenceOrder(),
                app.getStatus(),
                app.getMeritScore());
        }
    }

    private void generateMeritLists() {
        System.out.println("\n--- GENERATE MERIT LISTS ---");
        System.out.println("1. Generate for Single Course");
        System.out.println("2. Generate for All Courses (Parallel)");
        
        int choice = getIntInput("Enter choice: ");
        
        if (choice == 1) {
            generateSingleMeritList();
        } else if (choice == 2) {
            generateAllMeritLists();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private void generateSingleMeritList() {
        String courseId = getStringInput("Course ID: ");
        Course course = courses.get(courseId);
        
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        List<Application> courseApps = courseApplicationsMap.get(courseId);
        if (courseApps.isEmpty()) {
            System.out.println("No applications for this course.");
            return;
        }

        System.out.println("Generating merit list...");
        MeritList meritList = meritListGenerator.generateMeritList(courseApps, course);
        meritList.setTotalSeats(course.getTotalSeats());
        
        displayMeritList(meritList);
    }

    private void generateAllMeritLists() {
        System.out.println("Generating merit lists for all courses in parallel...");
        
        List<MeritList> meritLists = meritListGenerator.generateMeritListsParallel(
            courseApplicationsMap, courses);
        
        for (MeritList meritList : meritLists) {
            Course course = courses.get(meritList.getCourseId());
            if (course != null) {
                meritList.setTotalSeats(course.getTotalSeats());
            }
            displayMeritList(meritList);
            System.out.println();
        }
    }

    private void displayMeritList(MeritList meritList) {
        System.out.println("\n=== MERIT LIST: " + meritList.getCourseId() + " ===");
        System.out.println("Generated: " + meritList.getGenerationDate());
        System.out.println("Total Candidates: " + meritList.getTotalCandidates());
        System.out.println("Total Seats: " + meritList.getTotalSeats());
        
        System.out.println("\n--- SELECTED CANDIDATES ---");
        System.out.printf("%-6s %-20s %-10s %-10s%n", "Rank", "Name", "Score", "Status");
        System.out.println("──────────────────────────────────────────────────");
        
        for (MeritListItem item : meritList.getSelectedCandidates()) {
            item.setSelected();
            System.out.printf("%-6d %-20s %-10.2f %-10s%n",
                item.getRank(), item.getStudentName(), item.getMeritScore(), item.getStatus());
        }
        
        if (!meritList.getWaitListCandidates().isEmpty()) {
            System.out.println("\n--- WAITLIST CANDIDATES ---");
            System.out.printf("%-6s %-20s %-10s %-10s%n", "Rank", "Name", "Score", "Status");
            System.out.println("──────────────────────────────────────────────────");
            
            for (MeritListItem item : meritList.getWaitListCandidates()) {
                item.setWaitList();
                System.out.printf("%-6d %-20s %-10.2f %-10s%n",
                    item.getRank(), item.getStudentName(), item.getMeritScore(), item.getStatus());
            }
        }
    }

    private void manageCounselling() {
        while (true) {
            System.out.println("\n--- COUNSELLING MANAGEMENT ---");
            System.out.println("1. Schedule Counselling Session");
            System.out.println("2. View All Sessions");
            System.out.println("3. Register Student for Counselling");
            System.out.println("4. Allocate Seats");
            System.out.println("0. Back to Main Menu");
            
            int choice = getIntInput("Enter choice: ");
            
            switch (choice) {
                case 1:
                    scheduleCounselling();
                    break;
                case 2:
                    viewCounsellingSessions();
                    break;
                case 3:
                    registerForCounselling();
                    break;
                case 4:
                    allocateSeats();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void scheduleCounselling() {
        System.out.println("\n--- SCHEDULE COUNSELLING SESSION ---");
        String courseId = getStringInput("Course ID: ");
        Course course = courses.get(courseId);
        
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        String dateStr = getStringInput("Date (YYYY-MM-DD): ");
        String venue = getStringInput("Venue: ");
        int capacity = getIntInput("Capacity: ");

        try {
            LocalDate date = LocalDate.parse(dateStr);
            CounsellingSession session = new CounsellingSession(courseId, date, venue, capacity);
            counsellingSessions.put(session.getSessionId(), session);
            System.out.println("Counselling session scheduled successfully!");
            System.out.println("Session ID: " + session.getSessionId());
        } catch (Exception e) {
            System.out.println("Invalid date format.");
        }
    }

    private void viewCounsellingSessions() {
        System.out.println("\n--- COUNSELLING SESSIONS ---");
        if (counsellingSessions.isEmpty()) {
            System.out.println("No counselling sessions found.");
            return;
        }
        
        for (CounsellingSession session : counsellingSessions.values()) {
            System.out.println(session);
        }
    }

    private void registerForCounselling() {
        System.out.println("\n--- REGISTER FOR COUNSELLING ---");
        String sessionId = getStringInput("Session ID: ");
        CounsellingSession session = counsellingSessions.get(sessionId);
        
        if (session == null) {
            System.out.println("Session not found.");
            return;
        }

        String studentId = getStringInput("Student ID: ");
        
        session.openRegistration();
        boolean registered = session.registerStudent(studentId);
        
        if (registered) {
            System.out.println("Student registered for counselling successfully!");
        } else {
            System.out.println("Registration failed. Session may be full or closed.");
        }
    }

    private void allocateSeats() {
        System.out.println("\n--- SEAT ALLOCATION ---");
        String sessionId = getStringInput("Session ID: ");
        CounsellingSession session = counsellingSessions.get(sessionId);
        
        if (session == null) {
            System.out.println("Session not found.");
            return;
        }

        SeatAllocation allocation = new SeatAllocation(sessionId);
        allocation.startAllocation();
        
        List<Application> courseApps = courseApplicationsMap.get(session.getCourseId());
        if (courseApps != null) {
            for (Application app : courseApps) {
                if (app.getMeritRank() > 0 && app.getMeritRank() <= session.getCapacity()) {
                    allocation.allocateSeat(app, app.getMeritRank());
                }
            }
        }
        
        allocation.completeAllocation();
        System.out.println("Seat allocation completed!");
        System.out.println("Total seats allocated: " + allocation.getAllocatedSeats().size());
    }

    private void viewPayments() {
        System.out.println("\n--- PAYMENT INFORMATION ---");
        String applicationId = getStringInput("Application ID (or press Enter for all): ");
        
        if (applicationId.isEmpty()) {
            List<Payment> allPayments = paymentManager.getAllPayments();
            displayPayments(allPayments);
        } else {
            List<Payment> appPayments = paymentManager.getPaymentsByApplication(applicationId);
            displayPayments(appPayments);
            
            double total = paymentManager.getTotalPaymentsByApplication(applicationId);
            System.out.println("Total Paid: " + total);
        }
    }

    private void displayPayments(List<Payment> payments) {
        if (payments.isEmpty()) {
            System.out.println("No payments found.");
            return;
        }
        
        System.out.printf("%-36s %-20s %-10s %-10s %-15s%n", 
            "Payment ID", "Type", "Amount", "Status", "Date");
        System.out.println("─────────────────────────────────────────────────────────────────────────────");
        
        for (Payment payment : payments) {
            System.out.printf("%-36s %-20s %-10.2f %-10s %-15s%n",
                payment.getPaymentId(),
                payment.getPaymentType(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getPaymentDate());
        }
    }

    private void displayStatistics() {
        System.out.println("\n=== SYSTEM STATISTICS ===");
        System.out.println("Total Students: " + students.size());
        System.out.println("Total Courses: " + courses.size());
        System.out.println("Total Applications: " + applications.size());
        
        int pending = 0, submitted = 0, admitted = 0, rejected = 0;
        for (Application app : applications.values()) {
            switch (app.getStatus()) {
                case DRAFT: pending++; break;
                case SUBMITTED: submitted++; break;
                case ADMITTED: admitted++; break;
                case REJECTED: rejected++; break;
                default: break;
            }
        }
        
        System.out.println("\nApplication Status:");
        System.out.println("  Draft: " + pending);
        System.out.println("  Submitted: " + submitted);
        System.out.println("  Admitted: " + admitted);
        System.out.println("  Rejected: " + rejected);
        
        System.out.println("\nCourse Availability:");
        for (Course course : courses.values()) {
            System.out.println("  " + course.getCourseName() + ": " + 
                course.getAvailableSeats() + "/" + course.getTotalSeats() + " seats available");
        }
    }

    private void loadSampleData() {
        System.out.println("\nLoading sample data...");
        
        // Create sample students
        LocalDate dob1 = LocalDate.of(2002, 5, 15);
        Student student1 = new Student("STU001", "Rahul Sharma", dob1, "rahul@email.com", "9876543210");
        EducationRecord record1 = new EducationRecord("Delhi Public School", "Class XII", "Science", 
            EducationRecord.INTERMEDIATE, 85.5, 2020, "CBSE");
        student1.getEducationHistory().addRecord(record1);
        EntranceExamScore score1 = new EntranceExamScore("JEE Main", 250, 300, 95.5, 1500, 
            LocalDate.of(2023, 4, 10), "JEE2023001");
        student1.addEntranceScore(score1);
        students.put("STU001", student1);

        LocalDate dob2 = LocalDate.of(2001, 8, 22);
        Student student2 = new Student("STU002", "Priya Patel", dob2, "priya@email.com", "9876543211");
        EducationRecord record2 = new EducationRecord("Mumbai University", "B.Tech", "Computer Science", 
            EducationRecord.BACHELORS, 78.0, 2023, "Mumbai University");
        student2.getEducationHistory().addRecord(record2);
        EntranceExamScore score2 = new EntranceExamScore("GATE", 65, 100, 92.0, 500, 
            LocalDate.of(2024, 2, 15), "GATE2024001");
        student2.addEntranceScore(score2);
        students.put("STU002", student2);

        LocalDate dob3 = LocalDate.of(2002, 11, 30);
        Student student3 = new Student("STU003", "Amit Kumar", dob3, "amit@email.com", "9876543212");
        EducationRecord record3 = new EducationRecord("Kendriya Vidyalaya", "Class XII", "Science", 
            EducationRecord.INTERMEDIATE, 92.0, 2020, "CBSE");
        student3.getEducationHistory().addRecord(record3);
        EntranceExamScore score3 = new EntranceExamScore("JEE Main", 280, 300, 98.0, 500, 
            LocalDate.of(2023, 4, 10), "JEE2023002");
        student3.addEntranceScore(score3);
        students.put("STU003", student3);

        // Create sample courses
        Course course1 = new Course("CS101", "B.Tech Computer Science", "Computer Science", 
            4, 60, 500000.0, "Bachelors");
        course1.getCurriculum().addSubject("Data Structures");
        course1.getCurriculum().addSubject("Algorithms");
        course1.getCurriculum().addSubject("Database Systems");
        courses.put("CS101", course1);
        courseApplicationsMap.put("CS101", new ArrayList<>());

        Course course2 = new Course("CS501", "M.Tech Computer Science", "Computer Science", 
            2, 30, 300000.0, "Masters");
        course2.getCurriculum().addSubject("Advanced Algorithms");
        course2.getCurriculum().addSubject("Machine Learning");
        course2.getCurriculum().addSubject("Research Methodology");
        courses.put("CS501", course2);
        courseApplicationsMap.put("CS501", new ArrayList<>());

        // Set up admission processes
        CompositeCriteria ugCriteria = new CompositeCriteria(true);
        ugCriteria.addCriteria(new AcademicCriteria(EducationRecord.INTERMEDIATE, null, 50.0, 2020, 0.6));
        ugCriteria.addCriteria(new EntranceExamCriteria("JEE Main", 100, 75.0, 10000, 0.4));
        admissionProcesses.put("CS101", new UndergraduateAdmissionProcess(ugCriteria));

        CompositeCriteria pgCriteria = new CompositeCriteria(true);
        pgCriteria.addCriteria(new AcademicCriteria(EducationRecord.BACHELORS, null, 60.0, 2020, 0.4));
        pgCriteria.addCriteria(new EntranceExamCriteria("GATE", 30, 85.0, 1000, 0.6));
        admissionProcesses.put("CS501", new PostgraduateAdmissionProcess(pgCriteria));

        System.out.println("Sample data loaded successfully!");
        System.out.println("Students: " + students.size());
        System.out.println("Courses: " + courses.size());
    }

    // Input helper methods
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {
        AdmissionDashboard dashboard = new AdmissionDashboard();
        dashboard.start();
    }
}