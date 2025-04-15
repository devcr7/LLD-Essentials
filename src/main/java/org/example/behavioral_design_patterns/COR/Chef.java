package org.example.behavioral_design_patterns.COR;

public class Chef extends OrderHandler{
    @Override
    protected void process(Order order) {
        System.out.println("Chef is preparing the item: " + order.getItem());
    }
}
