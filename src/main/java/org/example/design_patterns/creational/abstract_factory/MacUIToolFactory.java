package org.example.design_patterns.creational.abstract_factory;

public class MacUIToolFactory implements UIToolFactory {
    @Override
    public Button getButton() {
        return new MacButton();
    }

    @Override
    public Menu getMenu() {
        return new MacMenu();
    }
}
