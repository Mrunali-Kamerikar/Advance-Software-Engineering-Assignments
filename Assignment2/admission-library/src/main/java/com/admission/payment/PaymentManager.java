package com.admission.payment;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Manages payments in the admission system.
 * Demonstrates thread-safe collection management.
 */
public class PaymentManager {
    private ConcurrentHashMap<String, Payment> payments;
    private ReentrantLock lock = new ReentrantLock();

    public PaymentManager() {
        this.payments = new ConcurrentHashMap<>();
    }

    public Payment createPayment(String applicationId, double amount, 
                                 Payment.PaymentType paymentType, String description) {
        Payment payment = new Payment(applicationId, amount, paymentType, description);
        payments.put(payment.getPaymentId(), payment);
        return payment;
    }

    public boolean processPayment(String paymentId, String paymentMethod) {
        Payment payment = payments.get(paymentId);
        if (payment != null) {
            return payment.processPayment(paymentMethod);
        }
        return false;
    }

    public boolean refundPayment(String paymentId) {
        Payment payment = payments.get(paymentId);
        if (payment != null) {
            return payment.refund();
        }
        return false;
    }

    public Payment getPayment(String paymentId) {
        return payments.get(paymentId);
    }

    public List<Payment> getPaymentsByApplication(String applicationId) {
        List<Payment> result = new ArrayList<>();
        for (Payment payment : payments.values()) {
            if (payment.getApplicationId().equals(applicationId)) {
                result.add(payment);
            }
        }
        return result;
    }

    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments.values());
    }

    public double getTotalPaymentsByApplication(String applicationId) {
        return getPaymentsByApplication(applicationId).stream()
                .filter(p -> p.getStatus() == Payment.PaymentStatus.COMPLETED)
                .mapToDouble(Payment::getAmount)
                .sum();
    }
}