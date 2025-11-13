package com.local.inter.adapter;

public class AdapterMain {
    public static void main(String[] args) throws InterruptedException {
        PaymentProcessor paymentProcessor = new InHousePaymentProcessor();
        CheckoutService checkoutService = new CheckoutService(paymentProcessor);
        checkoutService.checkout(500);

        System.out.println("---------------------\n");

        LegacyGateway legacyGateway = new LegacyGateway();
        paymentProcessor = new LegacyAdapter(legacyGateway);
        checkoutService = new CheckoutService(paymentProcessor);
        checkoutService.checkout(1000);
    }
}
