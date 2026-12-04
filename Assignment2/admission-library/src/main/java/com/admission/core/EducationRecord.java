package com.admission.core;

/**
 * Represents a single education record (degree, marks, institution, etc.)
 */
public class EducationRecord {
    // Education levels
    public static final int HIGH_SCHOOL = 1;
    public static final int INTERMEDIATE = 2;
    public static final int BACHELORS = 3;
    public static final int MASTERS = 4;
    public static final int PHD = 5;

    private String institution;
    private String degree;
    private String fieldOfStudy;
    private int level;
    private double percentage;
    private int yearOfCompletion;
    private String boardUniversity;

    public EducationRecord(String institution, String degree, String fieldOfStudy, 
                          int level, double percentage, int yearOfCompletion, String boardUniversity) {
        this.institution = institution;
        this.degree = degree;
        this.fieldOfStudy = fieldOfStudy;
        this.level = level;
        this.percentage = percentage;
        this.yearOfCompletion = yearOfCompletion;
        this.boardUniversity = boardUniversity;
    }

    // Getters and Setters
    public String getInstitution() { return institution; }
    public void setInstitution(String institution) { this.institution = institution; }
    
    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }
    
    public String getFieldOfStudy() { return fieldOfStudy; }
    public void setFieldOfStudy(String fieldOfStudy) { this.fieldOfStudy = fieldOfStudy; }
    
    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
    
    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }
    
    public int getYearOfCompletion() { return yearOfCompletion; }
    public void setYearOfCompletion(int yearOfCompletion) { this.yearOfCompletion = yearOfCompletion; }
    
    public String getBoardUniversity() { return boardUniversity; }
    public void setBoardUniversity(String boardUniversity) { this.boardUniversity = boardUniversity; }

    @Override
    public String toString() {
        return "EducationRecord{" +
                "institution='" + institution + '\'' +
                ", degree='" + degree + '\'' +
                ", fieldOfStudy='" + fieldOfStudy + '\'' +
                ", level=" + level +
                ", percentage=" + percentage +
                ", yearOfCompletion=" + yearOfCompletion +
                ", boardUniversity='" + boardUniversity + '\'' +
                '}';
    }
}