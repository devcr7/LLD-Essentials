package org.example.design_patterns.behavioral.COR;

public class Waiter extends OrderHandler {

    @Override
    protected void process(Order order) {
        System.out.println("Waiter is taking the order: " + order.getItem());
    }
}
