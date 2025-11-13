package com.local.inter.adapter;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LegacyAdapter implements PaymentProcessor {

    Long transactionRefId;
    private final LegacyGateway legacyGateway;

    public LegacyAdapter(LegacyGateway legacyGateway) {
        this.legacyGateway = legacyGateway;
    }

    @Override
    public void processPayment(double amount) throws InterruptedException {
        System.out.println("Processing payment using legacy processor!!!");
        Thread.sleep(1000);
        legacyGateway.executeTransaction(amount);
        transactionRefId = legacyGateway.getTransactionReference();
    }

    @Override
    public boolean isPaymentSuccessful() {
        return legacyGateway.isPaymentSuccess(transactionRefId);
    }

    @Override
    public String getYTransactionId() {
        return "LEG_TXN_" + transactionRefId.toString();
    }
}
