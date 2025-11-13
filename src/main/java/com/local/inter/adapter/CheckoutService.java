package com.local.inter.adapter;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CheckoutService {
    private final PaymentProcessor paymentProcessor;

    public CheckoutService(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void checkout(double amount) throws InterruptedException {
        System.out.println("CheckoutService: Attempting to process order for " + amount );
        paymentProcessor.processPayment(amount);
        if (paymentProcessor.isPaymentSuccessful()) {
            System.out.println("CheckoutService: Order successful! Transaction ID: "
                    + paymentProcessor.getYTransactionId());
        } else {
            System.out.println("CheckoutService: Order failed. Payment was not successful.");
        }
    }
}
