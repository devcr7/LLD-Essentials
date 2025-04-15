package org.example.behavioral_design_patterns.COR;

public abstract class OrderHandler {
    private OrderHandler next;

    public void handle(Order order) {
        process(order);
        if(next != null) {
            next.handle(order);
        }
    }

    protected abstract void process(Order order);

    public void setNext(OrderHandler next) {
        this.next = next;
    }

}
