package com.admission.core;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Base class representing a student in the admission system.
 * Demonstrates encapsulation and thread-safe operations.
 */
public class Student {
    private String studentId;
    private String name;
    private LocalDate dateOfBirth;
    private String email;
    private String phone;
    private String address;
    private EducationHistory educationHistory;
    private List<EntranceExamScore> entranceScores;
    private final ReentrantLock lock = new ReentrantLock();

    public Student(String studentId, String name, LocalDate dateOfBirth, String email, String phone) {
        this.studentId = studentId;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phone = phone;
        this.educationHistory = new EducationHistory();
        this.entranceScores = new ArrayList<>();
    }

    // Thread-safe method to add entrance score
    public void addEntranceScore(EntranceExamScore score) {
        lock.lock();
        try {
            entranceScores.add(score);
        } finally {
            lock.unlock();
        }
    }

    // Thread-safe method to get entrance score
    public EntranceExamScore getEntranceScore(String examName) {
        lock.lock();
        try {
            return entranceScores.stream()
                    .filter(score -> score.getExamName().equals(examName))
                    .findFirst()
                    .orElse(null);
        } finally {
            lock.unlock();
        }
    }

    // Getters and Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public EducationHistory getEducationHistory() { return educationHistory; }
    public void setEducationHistory(EducationHistory educationHistory) { this.educationHistory = educationHistory; }
    
    public List<EntranceExamScore> getEntranceScores() { return new ArrayList<>(entranceScores); }
    
    public int getAge() {
        return LocalDate.now().getYear() - dateOfBirth.getYear();
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", age=" + getAge() +
                '}';
    }
}