package com.admission.util;

import com.admission.core.Application;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a merit list for a course.
 */
public class MeritList {
    private String courseId;
    private LocalDate generationDate;
    private List<MeritListItem> items;
    private int totalSeats;
    private int waitListStart;

    public MeritList(String courseId) {
        this.courseId = courseId;
        this.generationDate = LocalDate.now();
        this.items = new ArrayList<>();
        this.totalSeats = 0;
        this.waitListStart = 0;
    }

    public void addApplication(Application application, int rank) {
        MeritListItem item = new MeritListItem(
            application.getApplicationId(),
            application.getStudent().getStudentId(),
            application.getStudent().getName(),
            rank,
            application.getMeritScore()
        );
        items.add(item);
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
        this.waitListStart = Math.min(totalSeats + 1, items.size());
    }

    public List<MeritListItem> getSelectedCandidates() {
        if (totalSeats == 0) {
            return new ArrayList<>(items);
        }
        return items.subList(0, Math.min(totalSeats, items.size()));
    }

    public List<MeritListItem> getWaitListCandidates() {
        if (totalSeats == 0 || items.size() <= totalSeats) {
            return new ArrayList<>();
        }
        return items.subList(totalSeats, items.size());
    }

    public MeritListItem getCandidateByRank(int rank) {
        return items.stream()
                .filter(item -> item.getRank() == rank)
                .findFirst()
                .orElse(null);
    }

    // Getters
    public String getCourseId() { return courseId; }
    public LocalDate getGenerationDate() { return generationDate; }
    public List<MeritListItem> getAllItems() { return new ArrayList<>(items); }
    public int getTotalSeats() { return totalSeats; }
    public int getWaitListStart() { return waitListStart; }
    public int getTotalCandidates() { return items.size(); }

    @Override
    public String toString() {
        return "MeritList{" +
                "courseId='" + courseId + '\'' +
                ", generationDate=" + generationDate +
                ", totalCandidates=" + items.size() +
                ", totalSeats=" + totalSeats +
                ", selected=" + getSelectedCandidates().size() +
                ", waitList=" + getWaitListCandidates().size() +
                '}';
    }
}