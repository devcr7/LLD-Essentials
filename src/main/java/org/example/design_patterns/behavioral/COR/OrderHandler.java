package org.example.design_patterns.behavioral.COR;

public abstract class OrderHandler {
    private OrderHandler next;

    public void handle(Order order) {
        process(order);
        if(next != null) {
            next.handle(order);
        }
    }

    public void setNext(OrderHandler next) {
        this.next = next;
    }

    protected abstract void process(Order order);
}
