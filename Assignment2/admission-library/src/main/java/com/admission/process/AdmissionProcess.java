package com.admission.process;

import com.admission.core.Application;
import com.admission.core.Student;
import com.admission.core.Course;
import com.admission.criteria.SelectionCriteria;
import com.admission.payment.Payment;
import com.admission.payment.PaymentManager;
import com.admission.payment.Payment.PaymentType;
import com.admission.counselling.CounsellingSession;
import com.admission.counselling.SeatAllocation;

import java.util.List;

/**
 * Abstract template class for admission process.
 * Demonstrates Template Method Pattern - defines the skeleton of the admission algorithm.
 */
public abstract class AdmissionProcess {
    protected SelectionCriteria selectionCriteria;
    protected PaymentManager paymentManager;
    
    public AdmissionProcess(SelectionCriteria selectionCriteria) {
        this.selectionCriteria = selectionCriteria;
        this.paymentManager = new PaymentManager();
    }

    /**
     * Template method - defines the skeleton of the admission process
     */
    public final Application processAdmission(Student student, Course course, int preferenceOrder) {
        // Step 1: Validate student eligibility
        if (!validateEligibility(student, course)) {
            return createRejectedApplication(student, course, preferenceOrder, "Not eligible");
        }

        // Step 2: Create application
        Application application = createApplication(student, course, preferenceOrder);

        // Step 3: Submit application
        submitApplication(application);

        // Step 4: Document verification (hook method)
        if (!verifyDocuments(application)) {
            application.updateStatus(Application.ApplicationStatus.REJECTED);
            application.setRemarks("Document verification failed");
            return application;
        }

        // Step 5: Calculate merit score
        double meritScore = calculateMeritScore(student, course);
        application.updateMeritScore(meritScore, -1);

        // Step 6: Update status to merit list generated
        application.updateStatus(Application.ApplicationStatus.MERIT_LIST_GENERATED);

        // Step 7: Process payment (hook method)
        Payment payment = processPayment(application);
        if (payment != null && payment.getStatus() == Payment.PaymentStatus.COMPLETED) {
            application.updateStatus(Application.ApplicationStatus.PAYMENT_COMPLETED);
        }

        // Step 8: Schedule counselling (hook method)
        scheduleCounselling(application);

        // Step 9: Final processing (abstract method - implemented by subclasses)
        completeProcessing(application);

        return application;
    }

    /**
     * Hook method - can be overridden by subclasses
     */
    protected boolean verifyDocuments(Application application) {
        // Default implementation - always returns true
        // Subclasses can override for actual document verification
        application.updateStatus(Application.ApplicationStatus.DOCUMENT_VERIFICATION);
        return true;
    }

    /**
     * Hook method - can be overridden by subclasses
     */
    protected Payment processPayment(Application application) {
        // Default implementation - process application fee
        double fee = application.getCourse().getCourseFee() * 0.1; // 10% as application fee
        Payment payment = paymentManager.createPayment(
            application.getApplicationId(), 
            fee, 
            PaymentType.APPLICATION_FEE,
            "Application fee for " + application.getCourse().getCourseName()
        );
        payment.processPayment("ONLINE");
        return payment;
    }

    /**
     * Hook method - can be overridden by subclasses
     */
    protected void scheduleCounselling(Application application) {
        // Default implementation - update status
        application.updateStatus(Application.ApplicationStatus.COUNSELLING_SCHEDULED);
    }

    /**
     * Abstract method - must be implemented by subclasses
     */
    protected abstract void completeProcessing(Application application);

    /**
     * Common methods used by template
     */
    protected boolean validateEligibility(Student student, Course course) {
        return selectionCriteria.isEligible(student, course);
    }

    protected double calculateMeritScore(Student student, Course course) {
        return selectionCriteria.calculateMeritScore(student, course);
    }

    protected Application createApplication(Student student, Course course, int preferenceOrder) {
        return new Application(student, course, preferenceOrder);
    }

    protected void submitApplication(Application application) {
        application.updateStatus(Application.ApplicationStatus.SUBMITTED);
    }

    protected Application createRejectedApplication(Student student, Course course, 
                                                    int preferenceOrder, String reason) {
        Application application = new Application(student, course, preferenceOrder);
        application.updateStatus(Application.ApplicationStatus.REJECTED);
        application.setRemarks(reason);
        return application;
    }

    // Getters
    public SelectionCriteria getSelectionCriteria() { return selectionCriteria; }
    public PaymentManager getPaymentManager() { return paymentManager; }
}