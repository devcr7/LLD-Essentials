package org.example.design_patterns.behavioral.COR;

public class Order {
    private String item;
    private boolean delivery;

    public Order(String item, boolean delivery) {
        this.item = item;
        this.delivery = delivery;
    }

    public String getItem() {
        return item;
    }

    public boolean isDelivery() {
        return delivery;
    }
}
