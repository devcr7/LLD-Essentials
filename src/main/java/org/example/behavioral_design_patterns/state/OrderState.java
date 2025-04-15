package org.example.behavioral_design_patterns.state;

public interface OrderState {
    void next(OrderContext orderContext);
    void cancel(OrderContext orderContext);
    void printStatus();
}
