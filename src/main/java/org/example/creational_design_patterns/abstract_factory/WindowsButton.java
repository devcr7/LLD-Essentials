package org.example.creational_design_patterns.abstract_factory;

public class WindowsButton implements Button{
    @Override
    public void display() {
        System.out.println("This is windows button");
    }
}
