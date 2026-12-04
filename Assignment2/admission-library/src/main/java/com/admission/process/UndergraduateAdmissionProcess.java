package com.admission.process;

import com.admission.core.Application;
import com.admission.criteria.SelectionCriteria;

/**
 * Concrete implementation of AdmissionProcess for undergraduate programs.
 * Demonstrates inheritance and template pattern implementation.
 */
public class UndergraduateAdmissionProcess extends AdmissionProcess {

    public UndergraduateAdmissionProcess(SelectionCriteria selectionCriteria) {
        super(selectionCriteria);
    }

    @Override
    protected boolean verifyDocuments(Application application) {
        // Specific document verification for undergraduate programs
        application.updateStatus(Application.ApplicationStatus.DOCUMENT_VERIFICATION);
        
        // In a real implementation, this would check:
        // - High school mark sheets
        // - Birth certificate
        // - Entrance exam score card
        // - Category certificates (if applicable)
        
        System.out.println("Verifying undergraduate documents for " + 
                          application.getStudent().getName());
        return true;
    }

    @Override
    protected void completeProcessing(Application application) {
        // Complete processing specific to undergraduate admission
        System.out.println("Completing undergraduate admission process for " + 
                          application.getStudent().getName());
        
        // Move to final status
        if (application.getStatus() == Application.ApplicationStatus.COUNSELLING_SCHEDULED) {
            application.updateStatus(Application.ApplicationStatus.UNDER_REVIEW);
        }
    }
}