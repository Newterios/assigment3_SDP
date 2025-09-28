package main.java.com.payment.gateway;

import java.math.BigDecimal;

public class PayPalGateway {
    public boolean makePayment(BigDecimal totalAmount, String currencyCode, String itemDesc, String payerEmail) {
        System.out.println("Processing PayPal payment: " + totalAmount + " " + currencyCode + " for " + payerEmail);
        return Math.random() > 0.1;
    }

    public boolean issueRefund(String paymentId) {
        System.out.println("Issuing PayPal refund for: " + paymentId);
        return Math.random() > 0.1;
    }

    public String getPaymentId() {
        return "paypal_" + System.currentTimeMillis();
    }
}