package org.example.design_patterns.behavioral.state;

public class DeliveredState implements OrderState {
    @Override
    public void next(OrderContext orderContext) {
        System.out.println("Order is already delivered!");
    }

    @Override
    public void cancel(OrderContext orderContext) {
        System.out.println("Cannot cancel. Order already delivered.");
    }

    @Override
    public void printStatus() {
        System.out.println("Order has been delivered.");
    }
}
