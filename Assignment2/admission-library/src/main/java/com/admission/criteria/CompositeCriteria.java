package com.admission.criteria;

import com.admission.core.Student;
import com.admission.core.Course;
import java.util.ArrayList;
import java.util.List;

/**
 * Composite selection criteria that combines multiple criteria.
 * Demonstrates composite pattern.
 */
public class CompositeCriteria implements SelectionCriteria {
    private List<SelectionCriteria> criteriaList;
    private boolean requireAll; // true = AND logic, false = OR logic

    public CompositeCriteria(boolean requireAll) {
        this.criteriaList = new ArrayList<>();
        this.requireAll = requireAll;
    }

    public void addCriteria(SelectionCriteria criteria) {
        criteriaList.add(criteria);
    }

    @Override
    public boolean isEligible(Student student, Course course) {
        if (criteriaList.isEmpty()) {
            return true;
        }

        if (requireAll) {
            // All criteria must be met
            return criteriaList.stream()
                    .allMatch(criteria -> criteria.isEligible(student, course));
        } else {
            // At least one criteria must be met
            return criteriaList.stream()
                    .anyMatch(criteria -> criteria.isEligible(student, course));
        }
    }

    @Override
    public double calculateMeritScore(Student student, Course course) {
        double totalScore = 0.0;
        for (SelectionCriteria criteria : criteriaList) {
            if (criteria.isEligible(student, course)) {
                totalScore += criteria.calculateMeritScore(student, course);
            }
        }
        return totalScore;
    }

    @Override
    public String getCriteriaDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append("Composite Criteria (").append(requireAll ? "AND" : "OR").append("):\n");
        for (SelectionCriteria criteria : criteriaList) {
            sb.append("  - ").append(criteria.getCriteriaDescription()).append("\n");
        }
        return sb.toString();
    }

    public List<SelectionCriteria> getCriteriaList() {
        return new ArrayList<>(criteriaList);
    }
}