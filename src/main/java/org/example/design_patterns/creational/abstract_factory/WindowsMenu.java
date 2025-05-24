package org.example.design_patterns.creational.abstract_factory;

public class WindowsMenu implements Menu{
    @Override
    public void show() {
        System.out.println("This is windows menu");
    }
}
