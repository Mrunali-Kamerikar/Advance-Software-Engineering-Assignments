package com.admission.process;

import com.admission.core.Application;
import com.admission.criteria.SelectionCriteria;
import com.admission.payment.Payment;
import com.admission.payment.Payment.PaymentType;

/**
 * Concrete implementation of AdmissionProcess for postgraduate programs.
 * Demonstrates inheritance and template pattern implementation.
 */
public class PostgraduateAdmissionProcess extends AdmissionProcess {

    public PostgraduateAdmissionProcess(SelectionCriteria selectionCriteria) {
        super(selectionCriteria);
    }

    @Override
    protected boolean verifyDocuments(Application application) {
        // Specific document verification for postgraduate programs
        application.updateStatus(Application.ApplicationStatus.DOCUMENT_VERIFICATION);
        
        // In a real implementation, this would check:
        // - Bachelor's degree mark sheets
        // - Degree certificate
        // - Entrance exam score card (GATE, CAT, etc.)
        // - Work experience certificates (if required)
        // - Research proposal (for PhD)
        
        System.out.println("Verifying postgraduate documents for " + 
                          application.getStudent().getName());
        return true;
    }

    @Override
    protected Payment processPayment(Application application) {
        // Higher application fee for postgraduate programs
        double fee = application.getCourse().getCourseFee() * 0.15; // 15% as application fee
        Payment payment = paymentManager.createPayment(
            application.getApplicationId(), 
            fee, 
            PaymentType.APPLICATION_FEE,
            "PG Application fee for " + application.getCourse().getCourseName()
        );
        payment.processPayment("ONLINE");
        return payment;
    }

    @Override
    protected void completeProcessing(Application application) {
        // Complete processing specific to postgraduate admission
        System.out.println("Completing postgraduate admission process for " + 
                          application.getStudent().getName());
        
        // Additional steps for PG programs
        if (application.getStatus() == Application.ApplicationStatus.COUNSELLING_SCHEDULED) {
            // Schedule interview if required
            application.updateStatus(Application.ApplicationStatus.UNDER_REVIEW);
        }
    }
}