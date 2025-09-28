package main.java.com.payment.adapter;

import main.java.com.payment.gateway.PaymentGateway;
import main.java.com.payment.gateway.StripeGateway;
import main.java.com.payment.model.PaymentDetails;

public class StripeAdapter implements PaymentGateway {
    private final StripeGateway stripeGateway;

    public StripeAdapter(StripeGateway stripeGateway) {
        this.stripeGateway = stripeGateway;
    }

    @Override
    public boolean processPayment(PaymentDetails paymentDetails) {
        return stripeGateway.createCharge(
                paymentDetails.getCustomerEmail(),
                paymentDetails.getAmount(),
                paymentDetails.getCurrency(),
                paymentDetails.getDescription()
        );
    }

    @Override
    public boolean refundPayment(String transactionId) {
        return stripeGateway.refundCharge(transactionId);
    }

    @Override
    public String getGatewayName() {
        return "Stripe";
    }
}