package com.local.inter.strategy;

public class StrategyMain {
    public static void main(String[] args) {
        Payment payment = new Payment();
        payment.setStrategy(new CreditCardStrategy("1234-5678-9101-1121"));
        payment.makePayment(627);

        payment.setStrategy(new UpiPaymentStrategy("sarthak.sinha30@oksbi"));
        payment.makePayment(420);
    }
}
