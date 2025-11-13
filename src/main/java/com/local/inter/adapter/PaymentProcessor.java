package com.local.inter.adapter;

public interface PaymentProcessor {
    void processPayment(double amount) throws InterruptedException;
    boolean isPaymentSuccessful();
    String getYTransactionId();
}
