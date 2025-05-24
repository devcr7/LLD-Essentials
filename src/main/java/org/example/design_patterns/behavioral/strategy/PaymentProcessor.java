package org.example.design_patterns.behavioral.strategy;

public class PaymentProcessor implements PaymentStrategy{
    private PaymentStrategy paymentStrategy;
    private static volatile PaymentProcessor instance;

    private PaymentProcessor(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
        System.out.println("Payment processor object created.");
    }

    public static PaymentProcessor getPaymentProcessorInstance(PaymentStrategy paymentStrategy) {
        if (instance == null) {
            synchronized (PaymentProcessor.class) {
                if (instance == null) {
                    instance = new PaymentProcessor(paymentStrategy);
                }
            }
        }
        else {
            instance.setPaymentStrategy(paymentStrategy);
        }
        return instance;
    }

    @Override
    public void processPayment() {
        paymentStrategy.processPayment();
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
}
