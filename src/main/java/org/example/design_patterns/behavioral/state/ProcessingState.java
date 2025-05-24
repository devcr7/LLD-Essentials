package org.example.design_patterns.behavioral.state;

public class ProcessingState implements OrderState {
    @Override
    public void next(OrderContext orderContext) {
        System.out.println("Order is now shipped.");
        orderContext.setState(new ShippedState());
    }

    @Override
    public void cancel(OrderContext orderContext) {
        System.out.println("Order cancelled during processing.");
        orderContext.setState(new CancelledState());
    }

    @Override
    public void printStatus() {
        System.out.println("Order is being processed.");
    }
}
