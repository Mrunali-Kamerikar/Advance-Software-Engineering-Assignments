package com.admission.counselling;

import java.time.LocalDateTime;

/**
 * Represents a single seat allocation.
 */
public class AllocatedSeat {
    private String applicationId;
    private String studentId;
    private String courseId;
    private int meritRank;
    private LocalDateTime allocationTime;
    private boolean confirmed;

    public AllocatedSeat(String applicationId, String studentId, String courseId, int meritRank) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.meritRank = meritRank;
        this.allocationTime = LocalDateTime.now();
        this.confirmed = false;
    }

    public void confirmSeat() {
        this.confirmed = true;
    }

    // Getters
    public String getApplicationId() { return applicationId; }
    public String getStudentId() { return studentId; }
    public String getCourseId() { return courseId; }
    public int getMeritRank() { return meritRank; }
    public LocalDateTime getAllocationTime() { return allocationTime; }
    public boolean isConfirmed() { return confirmed; }

    @Override
    public String toString() {
        return "AllocatedSeat{" +
                "applicationId='" + applicationId + '\'' +
                ", studentId='" + studentId + '\'' +
                ", courseId='" + courseId + '\'' +
                ", meritRank=" + meritRank +
                ", confirmed=" + confirmed +
                '}';
    }
}