package com.admission.counselling;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Represents a counselling session for seat allocation.
 */
public class CounsellingSession {
    private String sessionId;
    private String courseId;
    private LocalDate date;
    private String venue;
    private int capacity;
    private List<String> registeredStudents;
    private CounsellingStatus status;

    public enum CounsellingStatus {
        SCHEDULED, REGISTRATION_OPEN, REGISTRATION_CLOSED, 
        IN_PROGRESS, COMPLETED, CANCELLED
    }

    public CounsellingSession(String courseId, LocalDate date, String venue, int capacity) {
        this.sessionId = UUID.randomUUID().toString();
        this.courseId = courseId;
        this.date = date;
        this.venue = venue;
        this.capacity = capacity;
        this.registeredStudents = new ArrayList<>();
        this.status = CounsellingStatus.SCHEDULED;
    }

    public boolean registerStudent(String studentId) {
        if (status == CounsellingStatus.REGISTRATION_OPEN && 
            registeredStudents.size() < capacity) {
            registeredStudents.add(studentId);
            return true;
        }
        return false;
    }

    public boolean unregisterStudent(String studentId) {
        if (status == CounsellingStatus.REGISTRATION_OPEN) {
            return registeredStudents.remove(studentId);
        }
        return false;
    }

    public int getAvailableSlots() {
        return capacity - registeredStudents.size();
    }

    public void openRegistration() {
        this.status = CounsellingStatus.REGISTRATION_OPEN;
    }

    public void closeRegistration() {
        this.status = CounsellingStatus.REGISTRATION_CLOSED;
    }

    public void startSession() {
        this.status = CounsellingStatus.IN_PROGRESS;
    }

    public void completeSession() {
        this.status = CounsellingStatus.COMPLETED;
    }

    // Getters
    public String getSessionId() { return sessionId; }
    public String getCourseId() { return courseId; }
    public LocalDate getDate() { return date; }
    public String getVenue() { return venue; }
    public int getCapacity() { return capacity; }
    public List<String> getRegisteredStudents() { return new ArrayList<>(registeredStudents); }
    public CounsellingStatus getStatus() { return status; }

    @Override
    public String toString() {
        return "CounsellingSession{" +
                "sessionId='" + sessionId + '\'' +
                ", courseId='" + courseId + '\'' +
                ", date=" + date +
                ", venue='" + venue + '\'' +
                ", capacity=" + capacity +
                ", registered=" + registeredStudents.size() +
                ", status=" + status +
                '}';
    }
}