package com.local.inter.adapter;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LegacyGateway {
    @Getter
    private Long transactionReference;
    private Boolean isTransactionSuccess;

    public void executeTransaction(double amount) throws InterruptedException {
        System.out.println("Processing payment!!!");
        Thread.sleep(5000);
        System.out.println("Payment Successful!!!");
        transactionReference = System.nanoTime();
        isTransactionSuccess = true;
    }

    public Boolean isPaymentSuccess(Long transactionReferenceId) {
        System.out.println("Checking the status of the payment!!!");
        return isTransactionSuccess;
    }
}
