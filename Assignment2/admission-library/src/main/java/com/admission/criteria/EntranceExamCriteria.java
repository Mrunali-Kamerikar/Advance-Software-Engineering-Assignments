package com.admission.criteria;

import com.admission.core.Student;
import com.admission.core.Course;
import com.admission.core.EntranceExamScore;

/**
 * Selection criteria based on entrance exam scores.
 * Demonstrates concrete implementation of SelectionCriteria interface.
 */
public class EntranceExamCriteria implements SelectionCriteria {
    private String requiredExam;
    private double minimumScore;
    private double minimumPercentile;
    private int maximumRank;
    private double examWeight; // Weight of exam score in merit calculation

    public EntranceExamCriteria(String requiredExam, double minimumScore, 
                               double minimumPercentile, int maximumRank, double examWeight) {
        this.requiredExam = requiredExam;
        this.minimumScore = minimumScore;
        this.minimumPercentile = minimumPercentile;
        this.maximumRank = maximumRank;
        this.examWeight = examWeight;
    }

    @Override
    public boolean isEligible(Student student, Course course) {
        EntranceExamScore score = student.getEntranceScore(requiredExam);
        if (score == null) {
            return false;
        }

        boolean meetsScore = score.getScore() >= minimumScore;
        boolean meetsPercentile = score.getPercentile() >= minimumPercentile;
        boolean meetsRank = maximumRank <= 0 || score.getRank() <= maximumRank;

        return meetsScore && meetsPercentile && meetsRank;
    }

    @Override
    public double calculateMeritScore(Student student, Course course) {
        EntranceExamScore score = student.getEntranceScore(requiredExam);
        if (score == null) {
            return 0.0;
        }

        // Calculate merit based on percentile and rank
        double percentileScore = score.getPercentile();
        double rankScore = maximumRank > 0 ? 
            (1.0 - (double) score.getRank() / maximumRank) * 100 : 0.0;
        
        return (percentileScore * 0.7 + rankScore * 0.3) * examWeight;
    }

    @Override
    public String getCriteriaDescription() {
        return String.format("Entrance Exam Criteria: %s (Min Score: %.2f, Min Percentile: %.2f, Max Rank: %d, Weight: %.2f)",
                requiredExam, minimumScore, minimumPercentile, maximumRank, examWeight);
    }

    // Getters
    public String getRequiredExam() { return requiredExam; }
    public double getMinimumScore() { return minimumScore; }
    public double getMinimumPercentile() { return minimumPercentile; }
    public int getMaximumRank() { return maximumRank; }
    public double getExamWeight() { return examWeight; }
}