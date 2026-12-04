package com.admission.core;

import java.time.LocalDate;

/**
 * Represents entrance exam scores for a student.
 */
public class EntranceExamScore {
    private String examName;
    private double score;
    private double maxScore;
    private double percentile;
    private int rank;
    private LocalDate examDate;
    private String registrationNumber;

    public EntranceExamScore(String examName, double score, double maxScore, 
                            double percentile, int rank, LocalDate examDate, String registrationNumber) {
        this.examName = examName;
        this.score = score;
        this.maxScore = maxScore;
        this.percentile = percentile;
        this.rank = rank;
        this.examDate = examDate;
        this.registrationNumber = registrationNumber;
    }

    public double getPercentage() {
        return (score / maxScore) * 100;
    }

    // Getters and Setters
    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }
    
    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }
    
    public double getMaxScore() { return maxScore; }
    public void setMaxScore(double maxScore) { this.maxScore = maxScore; }
    
    public double getPercentile() { return percentile; }
    public void setPercentile(double percentile) { this.percentile = percentile; }
    
    public int getRank() { return rank; }
    public void setRank(int rank) { this.rank = rank; }
    
    public LocalDate getExamDate() { return examDate; }
    public void setExamDate(LocalDate examDate) { this.examDate = examDate; }
    
    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    @Override
    public String toString() {
        return "EntranceExamScore{" +
                "examName='" + examName + '\'' +
                ", score=" + score +
                ", maxScore=" + maxScore +
                ", percentile=" + percentile +
                ", rank=" + rank +
                ", examDate=" + examDate +
                ", registrationNumber='" + registrationNumber + '\'' +
                '}';
    }
}