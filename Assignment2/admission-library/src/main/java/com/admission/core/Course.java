package com.admission.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing a course in the admission system.
 * Demonstrates inheritance - specialized courses can extend this.
 */
public class Course {
    private String courseId;
    private String courseName;
    private String department;
    private int durationYears;
    private int totalSeats;
    private int reservedSeats;
    private double courseFee;
    private String degreeType; // Bachelors, Masters, PhD
    private Curriculum curriculum;
    private List<String> prerequisites;
    private String description;

    public Course(String courseId, String courseName, String department, 
                 int durationYears, int totalSeats, double courseFee, String degreeType) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.department = department;
        this.durationYears = durationYears;
        this.totalSeats = totalSeats;
        this.reservedSeats = 0;
        this.courseFee = courseFee;
        this.degreeType = degreeType;
        this.curriculum = new Curriculum();
        this.prerequisites = new ArrayList<>();
    }

    public void addPrerequisite(String prerequisite) {
        prerequisites.add(prerequisite);
    }

    public boolean hasPrerequisite(String prerequisite) {
        return prerequisites.contains(prerequisite);
    }

    public int getAvailableSeats() {
        return totalSeats - reservedSeats;
    }

    public boolean reserveSeat() {
        if (getAvailableSeats() > 0) {
            reservedSeats++;
            return true;
        }
        return false;
    }

    public void releaseSeat() {
        if (reservedSeats > 0) {
            reservedSeats--;
        }
    }

    // Getters and Setters
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public int getDurationYears() { return durationYears; }
    public void setDurationYears(int durationYears) { this.durationYears = durationYears; }
    
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    
    public int getReservedSeats() { return reservedSeats; }
    public void setReservedSeats(int reservedSeats) { this.reservedSeats = reservedSeats; }
    
    public double getCourseFee() { return courseFee; }
    public void setCourseFee(double courseFee) { this.courseFee = courseFee; }
    
    public String getDegreeType() { return degreeType; }
    public void setDegreeType(String degreeType) { this.degreeType = degreeType; }
    
    public Curriculum getCurriculum() { return curriculum; }
    public void setCurriculum(Curriculum curriculum) { this.curriculum = curriculum; }
    
    public List<String> getPrerequisites() { return new ArrayList<>(prerequisites); }
    public void setPrerequisites(List<String> prerequisites) { this.prerequisites = prerequisites; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", department='" + department + '\'' +
                ", durationYears=" + durationYears +
                ", totalSeats=" + totalSeats +
                ", availableSeats=" + getAvailableSeats() +
                ", courseFee=" + courseFee +
                ", degreeType='" + degreeType + '\'' +
                '}';
    }
}