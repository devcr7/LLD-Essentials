package org.example.behavioral_design_patterns.state;

public class CancelledState implements OrderState {
    @Override
    public void next(OrderContext orderContext) {
        System.out.println("Cancelled order cannot be progressed.");
    }

    @Override
    public void cancel(OrderContext orderContext) {
        System.out.println("Order already cancelled.");
    }

    @Override
    public void printStatus() {
        System.out.println("Order has been cancelled.");
    }
}
