package org.example.behavioral_design_patterns.strategy;

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Payment is being processed via credit card.");
    }
}
