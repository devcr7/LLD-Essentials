package org.example.design_patterns.behavioral.COR;

public class Packager extends OrderHandler {

    @Override
    protected void process(Order order) {
        System.out.println("Packager is packing the item.");
    }
}
