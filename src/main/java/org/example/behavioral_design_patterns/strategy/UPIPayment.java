package org.example.behavioral_design_patterns.strategy;

public class UPIPayment implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Payment is being processed via UPI.");
    }
}
