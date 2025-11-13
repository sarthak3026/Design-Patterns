package com.local.inter.adapter;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InHousePaymentProcessor implements PaymentProcessor {
    String transactionId;
    Boolean isPaymentSuccessful;
    @Override
    public void processPayment(double amount) throws InterruptedException {
        System.out.println("Processing payment!!!");
        Thread.sleep(5000);
        System.out.println("Payment Successful!!!");
        transactionId = "TXN_" + System.currentTimeMillis();
        isPaymentSuccessful = true;
    }

    @Override
    public boolean isPaymentSuccessful() {
        return isPaymentSuccessful;
    }

    @Override
    public String getYTransactionId() {
        return transactionId;
    }
}
