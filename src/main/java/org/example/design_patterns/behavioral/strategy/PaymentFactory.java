package org.example.design_patterns.behavioral.strategy;

public class PaymentFactory {
    public static PaymentStrategy getPaymentStrategy(PaymentType paymentType) {
        switch (paymentType) {
            case CREDIT_CARD -> {
                return new CreditCardPayment();
            }
            case DEBIT_CARD -> {
                return new DebitCardPayment();
            }
            case UPI -> {
                return new UPIPayment();
            }
            default -> {
                return new CashPayment();
            }
        }
    }
}
