package org.example.design_patterns.creational.abstract_factory;

public class WindowsUIToolFactory implements UIToolFactory{
    @Override
    public Button getButton() {
        return new WindowsButton();
    }

    @Override
    public Menu getMenu() {
        return new WindowsMenu();
    }
}
