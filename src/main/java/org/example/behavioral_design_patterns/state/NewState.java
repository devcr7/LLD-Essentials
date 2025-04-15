package org.example.behavioral_design_patterns.state;

public class NewState implements OrderState {
    @Override
    public void next(OrderContext orderContext) {
        System.out.println("Order is now being processed.");
        orderContext.setState(new ProcessingState());
    }

    @Override
    public void cancel(OrderContext orderContext) {
        System.out.println("Order cancelled from New state.");
        orderContext.setState(new CancelledState());
    }

    @Override
    public void printStatus() {
        System.out.println("Order is new and waiting to be processed.");
    }
}
