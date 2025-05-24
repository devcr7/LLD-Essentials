package org.example.design_patterns.structural.decorator;

public class VanillaDecorator extends CoffeeDecorator {
    public VanillaDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Vanilla";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 10;
    }
}
