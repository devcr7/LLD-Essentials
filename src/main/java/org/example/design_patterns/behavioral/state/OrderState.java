package org.example.design_patterns.behavioral.state;

public interface OrderState {
    void next(OrderContext orderContext);
    void cancel(OrderContext orderContext);
    void printStatus();
}
