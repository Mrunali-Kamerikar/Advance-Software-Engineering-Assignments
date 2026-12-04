package com.admission.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the curriculum/subjects for a course.
 */
public class Curriculum {
    private List<String> subjects;
    private List<String> electiveSubjects;
    private int totalCredits;
    private String curriculumCode;

    public Curriculum() {
        this.subjects = new ArrayList<>();
        this.electiveSubjects = new ArrayList<>();
        this.totalCredits = 0;
    }

    public void addSubject(String subject) {
        subjects.add(subject);
    }

    public void addElectiveSubject(String subject) {
        electiveSubjects.add(subject);
    }

    public void setTotalCredits(int credits) {
        this.totalCredits = credits;
    }

    public List<String> getAllSubjects() {
        List<String> allSubjects = new ArrayList<>(subjects);
        allSubjects.addAll(electiveSubjects);
        return allSubjects;
    }

    // Getters and Setters
    public List<String> getSubjects() { return new ArrayList<>(subjects); }
    public List<String> getElectiveSubjects() { return new ArrayList<>(electiveSubjects); }
    public int getTotalCredits() { return totalCredits; }
    public String getCurriculumCode() { return curriculumCode; }
    public void setCurriculumCode(String curriculumCode) { this.curriculumCode = curriculumCode; }

    @Override
    public String toString() {
        return "Curriculum{" +
                "subjects=" + subjects +
                ", electiveSubjects=" + electiveSubjects +
                ", totalCredits=" + totalCredits +
                ", curriculumCode='" + curriculumCode + '\'' +
                '}';
    }
}