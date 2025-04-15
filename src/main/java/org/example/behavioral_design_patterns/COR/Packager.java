package org.example.behavioral_design_patterns.COR;

public class Packager extends OrderHandler {

    @Override
    protected void process(Order order) {
        System.out.println("Packager is packing the item.");
    }
}
