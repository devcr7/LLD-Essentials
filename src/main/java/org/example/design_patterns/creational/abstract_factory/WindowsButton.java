package org.example.design_patterns.creational.abstract_factory;

public class WindowsButton implements Button{
    @Override
    public void display() {
        System.out.println("This is windows button");
    }
}
