package com.admission.criteria;

import com.admission.core.Student;
import com.admission.core.Course;

/**
 * Interface for selection criteria - demonstrates interface and strategy pattern.
 * Different courses can have different selection criteria implementations.
 */
public interface SelectionCriteria {
    /**
     * Check if student meets the eligibility criteria for the course
     */
    boolean isEligible(Student student, Course course);
    
    /**
     * Calculate merit score for the student for this course
     */
    double calculateMeritScore(Student student, Course course);
    
    /**
     * Get description of the criteria
     */
    String getCriteriaDescription();
}