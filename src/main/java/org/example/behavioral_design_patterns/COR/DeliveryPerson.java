package org.example.behavioral_design_patterns.COR;

public class DeliveryPerson extends OrderHandler {

    @Override
    protected void process(Order order) {
        if (order.isDelivery()) {
            System.out.println("Delivery person is delivering the order.");
        } else {
            System.out.println("No delivery needed.");
        }
    }
}
