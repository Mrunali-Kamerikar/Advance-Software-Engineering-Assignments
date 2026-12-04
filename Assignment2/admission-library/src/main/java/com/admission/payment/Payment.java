package com.admission.payment;

import java.time.LocalDate;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Represents a payment in the admission system.
 * Demonstrates thread-safe payment processing.
 */
public class Payment {
    public enum PaymentStatus {
        PENDING, PROCESSING, COMPLETED, FAILED, REFUNDED
    }

    public enum PaymentType {
        APPLICATION_FEE, ADMISSION_FEE, TUITION_FEE, OTHER
    }

    private String paymentId;
    private String applicationId;
    private double amount;
    private PaymentType paymentType;
    private PaymentStatus status;
    private LocalDate paymentDate;
    private String transactionId;
    private String paymentMethod;
    private String description;
    private final AtomicBoolean processing = new AtomicBoolean(false);

    public Payment(String applicationId, double amount, PaymentType paymentType, String description) {
        this.paymentId = UUID.randomUUID().toString();
        this.applicationId = applicationId;
        this.amount = amount;
        this.paymentType = paymentType;
        this.status = PaymentStatus.PENDING;
        this.description = description;
    }

    /**
     * Thread-safe payment processing
     */
    public boolean processPayment(String paymentMethod) {
        if (processing.compareAndSet(false, true)) {
            try {
                this.paymentMethod = paymentMethod;
                this.status = PaymentStatus.PROCESSING;
                this.paymentDate = LocalDate.now();
                this.transactionId = "TXN" + System.currentTimeMillis();
                
                // Simulate payment processing
                Thread.sleep(100);
                
                // For demo, always succeed
                this.status = PaymentStatus.COMPLETED;
                return true;
            } catch (InterruptedException e) {
                this.status = PaymentStatus.FAILED;
                Thread.currentThread().interrupt();
                return false;
            } finally {
                processing.set(false);
            }
        }
        return false;
    }

    public boolean refund() {
        if (status == PaymentStatus.COMPLETED && processing.compareAndSet(false, true)) {
            try {
                this.status = PaymentStatus.REFUNDED;
                return true;
            } finally {
                processing.set(false);
            }
        }
        return false;
    }

    // Getters
    public String getPaymentId() { return paymentId; }
    public String getApplicationId() { return applicationId; }
    public double getAmount() { return amount; }
    public PaymentType getPaymentType() { return paymentType; }
    public PaymentStatus getStatus() { return status; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public String getTransactionId() { return transactionId; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId='" + paymentId + '\'' +
                ", applicationId='" + applicationId + '\'' +
                ", amount=" + amount +
                ", paymentType=" + paymentType +
                ", status=" + status +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }
}