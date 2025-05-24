package org.example.design_patterns.behavioral.strategy;

public class UPIPayment implements PaymentStrategy {
    @Override
    public void processPayment() {
        System.out.println("Payment is being processed via UPI.");
    }
}
