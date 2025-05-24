package org.example.design_patterns.behavioral.strategy;

public class DebitCardPayment implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Payment is being processed via debit card.");
    }
}
