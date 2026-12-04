package com.admission.util;

/**
 * Represents a single item in the merit list.
 */
public class MeritListItem {
    private String applicationId;
    private String studentId;
    private String studentName;
    private int rank;
    private double meritScore;
    private String status; // SELECTED, WAITLIST, REJECTED

    public MeritListItem(String applicationId, String studentId, String studentName, 
                        int rank, double meritScore) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.rank = rank;
        this.meritScore = meritScore;
        this.status = "PENDING";
    }

    public void setSelected() {
        this.status = "SELECTED";
    }

    public void setWaitList() {
        this.status = "WAITLIST";
    }

    public void setRejected() {
        this.status = "REJECTED";
    }

    // Getters
    public String getApplicationId() { return applicationId; }
    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public int getRank() { return rank; }
    public double getMeritScore() { return meritScore; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "MeritListItem{" +
                "rank=" + rank +
                ", studentName='" + studentName + '\'' +
                ", meritScore=" + meritScore +
                ", status='" + status + '\'' +
                '}';
    }
}