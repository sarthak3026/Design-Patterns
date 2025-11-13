package com.local.inter.strategy;

public class CreditCardStrategy implements PaymentStrategy {

    private final String cardNumber;

    public CreditCardStrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(int amount) {
        System.out.printf("Paid amount %s with card number %s%n", amount, cardNumber);
    }
}
