package com.admission.util;

import com.admission.core.Application;
import com.admission.core.Course;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Generates merit lists for courses.
 * Demonstrates multi-threading for parallel merit list generation.
 */
public class MeritListGenerator {
    private ExecutorService executorService;
    private ReentrantLock lock = new ReentrantLock();

    public MeritListGenerator() {
        this.executorService = Executors.newFixedThreadPool(4);
    }

    /**
     * Generate merit list for a single course using multi-threading
     */
    public MeritList generateMeritList(List<Application> applications, Course course) {
        MeritList meritList = new MeritList(course.getCourseId());
        
        // Filter eligible applications
        List<Application> eligibleApplications = applications.stream()
                .filter(app -> app.getStatus() == Application.ApplicationStatus.MERIT_LIST_GENERATED)
                .toList();

        // Sort by merit score in parallel
        CompletableFuture<List<Application>> sortedFuture = CompletableFuture.supplyAsync(() -> {
            return eligibleApplications.stream()
                    .sorted(Comparator.comparingDouble(Application::getMeritScore).reversed())
                    .toList();
        }, executorService);

        try {
            List<Application> sortedApplications = sortedFuture.get();
            
            // Assign ranks
            int rank = 1;
            for (Application app : sortedApplications) {
                app.updateMeritScore(app.getMeritScore(), rank);
                meritList.addApplication(app, rank);
                rank++;
            }
            
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
        }

        return meritList;
    }

    /**
     * Generate merit lists for multiple courses in parallel
     */
    public List<MeritList> generateMeritListsParallel(
            ConcurrentHashMap<String, List<Application>> courseApplicationsMap,
            ConcurrentHashMap<String, Course> courseMap) {
        
        List<CompletableFuture<MeritList>> futures = new ArrayList<>();

        for (String courseId : courseApplicationsMap.keySet()) {
            CompletableFuture<MeritList> future = CompletableFuture.supplyAsync(() -> {
                List<Application> applications = courseApplicationsMap.get(courseId);
                Course course = courseMap.get(courseId);
                return generateMeritList(applications, course);
            }, executorService);
            futures.add(future);
        }

        // Wait for all to complete
        CompletableFuture<Void> allFutures = CompletableFuture.allOf(
                futures.toArray(new CompletableFuture[0]));

        try {
            allFutures.get();
            
            List<MeritList> meritLists = new ArrayList<>();
            for (CompletableFuture<MeritList> future : futures) {
                meritLists.add(future.get());
            }
            return meritLists;
            
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
            return new ArrayList<>();
        }
    }

    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}