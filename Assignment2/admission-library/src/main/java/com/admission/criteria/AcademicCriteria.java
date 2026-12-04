package com.admission.criteria;

import com.admission.core.Student;
import com.admission.core.Course;
import com.admission.core.EducationRecord;

/**
 * Selection criteria based on academic performance.
 */
public class AcademicCriteria implements SelectionCriteria {
    private int requiredEducationLevel;
    private String requiredDegree;
    private double minimumPercentage;
    private int minimumYearOfCompletion;
    private double academicWeight;

    public AcademicCriteria(int requiredEducationLevel, String requiredDegree, 
                           double minimumPercentage, int minimumYearOfCompletion, 
                           double academicWeight) {
        this.requiredEducationLevel = requiredEducationLevel;
        this.requiredDegree = requiredDegree;
        this.minimumPercentage = minimumPercentage;
        this.minimumYearOfCompletion = minimumYearOfCompletion;
        this.academicWeight = academicWeight;
    }

    @Override
    public boolean isEligible(Student student, Course course) {
        EducationRecord record = student.getEducationHistory().getRecordByLevel(requiredEducationLevel);
        if (record == null) {
            return false;
        }

        boolean meetsPercentage = record.getPercentage() >= minimumPercentage;
        boolean meetsYear = record.getYearOfCompletion() >= minimumYearOfCompletion;
        boolean meetsDegree = requiredDegree == null || 
            record.getDegree().equalsIgnoreCase(requiredDegree);

        return meetsPercentage && meetsYear && meetsDegree;
    }

    @Override
    public double calculateMeritScore(Student student, Course course) {
        EducationRecord record = student.getEducationHistory().getRecordByLevel(requiredEducationLevel);
        if (record == null) {
            return 0.0;
        }

        return record.getPercentage() * academicWeight;
    }

    @Override
    public String getCriteriaDescription() {
        return String.format("Academic Criteria: %s (Level: %d, Min Percentage: %.2f, Min Year: %d, Weight: %.2f)",
                requiredDegree, requiredEducationLevel, minimumPercentage, minimumYearOfCompletion, academicWeight);
    }

    // Getters
    public int getRequiredEducationLevel() { return requiredEducationLevel; }
    public String getRequiredDegree() { return requiredDegree; }
    public double getMinimumPercentage() { return minimumPercentage; }
    public int getMinimumYearOfCompletion() { return minimumYearOfCompletion; }
    public double getAcademicWeight() { return academicWeight; }
}