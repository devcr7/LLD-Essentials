package org.example.design_patterns.behavioral.state;

public class ShippedState implements OrderState {
    @Override
    public void next(OrderContext orderContext) {
        System.out.println("Order delivered successfully.");
        orderContext.setState(new DeliveredState());
    }

    @Override
    public void cancel(OrderContext orderContext) {
        System.out.println("Cannot cancel. Order already shipped.");
    }

    @Override
    public void printStatus() {
        System.out.println("Order has been shipped.");
    }
}
