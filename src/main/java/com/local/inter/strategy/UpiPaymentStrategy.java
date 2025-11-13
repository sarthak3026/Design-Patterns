package com.local.inter.strategy;

public class UpiPaymentStrategy implements PaymentStrategy {

    private final String upiId;

    public UpiPaymentStrategy(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(int amount) {
        System.out.printf("Paid amount %s with upi id %s%n", amount, upiId);
    }
}
