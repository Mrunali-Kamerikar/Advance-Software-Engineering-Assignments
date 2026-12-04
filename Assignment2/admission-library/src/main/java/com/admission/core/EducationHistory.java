package com.admission.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Class to store education history of a student.
 * Demonstrates composition pattern.
 */
public class EducationHistory {
    private List<EducationRecord> records;

    public EducationHistory() {
        this.records = new ArrayList<>();
    }

    public void addRecord(EducationRecord record) {
        records.add(record);
    }

    public EducationRecord getHighestQualification() {
        return records.stream()
                .max((r1, r2) -> Integer.compare(r1.getLevel(), r2.getLevel()))
                .orElse(null);
    }

    public EducationRecord getRecordByLevel(int level) {
        return records.stream()
                .filter(record -> record.getLevel() == level)
                .findFirst()
                .orElse(null);
    }

    public List<EducationRecord> getAllRecords() {
        return new ArrayList<>(records);
    }

    public boolean hasQualification(String degree) {
        return records.stream()
                .anyMatch(record -> record.getDegree().equalsIgnoreCase(degree));
    }
}