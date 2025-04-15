package org.example.behavioral_design_patterns.strategy;

public class CashPayment implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Payment is being processed via cash.");
    }
}
