package org.example.design_patterns.behavioral.state;

public class OrderContext {
    private OrderState currentState;

    public OrderContext() {
        currentState = new NewState();
    }

    public void setState(OrderState state) {
        this.currentState = state;
    }

    public void next() {
        currentState.next(this);
    }

    public void cancel() {
        currentState.cancel(this);
    }

    public void printStatus() {
        currentState.printStatus();
    }

    public String getStateName() {
        return currentState.getClass().getSimpleName();
    }
}

