package main.java.com.payment.gateway;

import main.java.com.payment.model.PaymentDetails;

public interface PaymentGateway {
    boolean processPayment(PaymentDetails paymentDetails);
    boolean refundPayment(String transactionId);
    String getGatewayName();
}