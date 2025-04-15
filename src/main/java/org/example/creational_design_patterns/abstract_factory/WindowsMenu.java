package org.example.creational_design_patterns.abstract_factory;

public class WindowsMenu implements Menu{
    @Override
    public void show() {
        System.out.println("This is windows menu");
    }
}
