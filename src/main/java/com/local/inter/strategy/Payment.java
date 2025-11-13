package com.local.inter.strategy;

import lombok.Setter;

@Setter
public class Payment {

    private PaymentStrategy strategy;

    public void makePayment(int amount) {
        if(strategy == null) {
            throw new IllegalArgumentException("Invalid Strategy!!!");
        }
        strategy.pay(amount);
    }
}
