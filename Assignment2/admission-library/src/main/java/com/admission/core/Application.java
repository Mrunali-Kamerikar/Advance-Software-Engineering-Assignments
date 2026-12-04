package com.admission.core;

import java.time.LocalDate;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Represents a student's application for a course.
 * Demonstrates thread-safe state management.
 */
public class Application {
    public enum ApplicationStatus {
        DRAFT, SUBMITTED, UNDER_REVIEW, DOCUMENT_VERIFICATION, 
        MERIT_LIST_GENERATED, COUNSELLING_SCHEDULED, 
        SEAT_ALLOCATED, PAYMENT_PENDING, PAYMENT_COMPLETED, 
        ADMITTED, REJECTED, WITHDRAWN, ADMISSION_CONFIRMED
    }

    private String applicationId;
    private Student student;
    private Course course;
    private int preferenceOrder;
    private ApplicationStatus status;
    private LocalDate applicationDate;
    private LocalDate submissionDate;
    private double meritScore;
    private int meritRank;
    private String remarks;
    private final AtomicBoolean locked = new AtomicBoolean(false);

    public Application(Student student, Course course, int preferenceOrder) {
        this.applicationId = UUID.randomUUID().toString();
        this.student = student;
        this.course = course;
        this.preferenceOrder = preferenceOrder;
        this.status = ApplicationStatus.DRAFT;
        this.applicationDate = LocalDate.now();
        this.meritScore = 0.0;
        this.meritRank = -1;
    }

    // Thread-safe status update
    public boolean updateStatus(ApplicationStatus newStatus) {
        if (locked.compareAndSet(false, true)) {
            try {
                this.status = newStatus;
                if (newStatus == ApplicationStatus.SUBMITTED && submissionDate == null) {
                    this.submissionDate = LocalDate.now();
                }
                return true;
            } finally {
                locked.set(false);
            }
        }
        return false;
    }

    // Thread-safe merit score update
    public boolean updateMeritScore(double score, int rank) {
        if (locked.compareAndSet(false, true)) {
            try {
                this.meritScore = score;
                this.meritRank = rank;
                return true;
            } finally {
                locked.set(false);
            }
        }
        return false;
    }

    public boolean isEditable() {
        return status == ApplicationStatus.DRAFT;
    }

    public boolean isSubmitted() {
        return status != ApplicationStatus.DRAFT;
    }

    // Getters and Setters
    public String getApplicationId() { return applicationId; }
    
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    
    public int getPreferenceOrder() { return preferenceOrder; }
    public void setPreferenceOrder(int preferenceOrder) { this.preferenceOrder = preferenceOrder; }
    
    public ApplicationStatus getStatus() { return status; }
    
    public LocalDate getApplicationDate() { return applicationDate; }
    public LocalDate getSubmissionDate() { return submissionDate; }
    
    public double getMeritScore() { return meritScore; }
    public int getMeritRank() { return meritRank; }
    
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    @Override
    public String toString() {
        return "Application{" +
                "applicationId='" + applicationId + '\'' +
                ", student=" + (student != null ? student.getName() : "null") +
                ", course=" + (course != null ? course.getCourseName() : "null") +
                ", preferenceOrder=" + preferenceOrder +
                ", status=" + status +
                ", meritScore=" + meritScore +
                ", meritRank=" + meritRank +
                '}';
    }
}