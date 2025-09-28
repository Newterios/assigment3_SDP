package main.java.com.payment.adapter;

import main.java.com.payment.gateway.PaymentGateway;
import main.java.com.payment.gateway.PayPalGateway;
import main.java.com.payment.model.PaymentDetails;

public class PayPalAdapter implements PaymentGateway {
    private final PayPalGateway payPalGateway;

    public PayPalAdapter(PayPalGateway payPalGateway) {
        this.payPalGateway = payPalGateway;
    }

    @Override
    public boolean processPayment(PaymentDetails paymentDetails) {
        return payPalGateway.makePayment(
                paymentDetails.getAmount(),
                paymentDetails.getCurrency(),
                paymentDetails.getDescription(),
                paymentDetails.getCustomerEmail()
        );
    }

    @Override
    public boolean refundPayment(String transactionId) {
        return payPalGateway.issueRefund(transactionId);
    }

    @Override
    public String getGatewayName() {
        return "PayPal";
    }
}