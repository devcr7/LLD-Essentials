package org.example.creational_design_patterns.abstract_factory;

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
