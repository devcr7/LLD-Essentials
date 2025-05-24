package org.example.design_patterns.behavioral.strategy;

public class CashPayment implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Payment is being processed via cash.");
    }
}
