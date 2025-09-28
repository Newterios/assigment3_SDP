package main.java.com.payment.adapter;

import main.java.com.payment.gateway.PaymentGateway;
import main.java.com.payment.model.PaymentDetails;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PaymentProcessor {
    private final List<PaymentGateway> paymentGateways;

    public PaymentProcessor() {
        this.paymentGateways = new ArrayList<>();
    }

    public void addGateway(PaymentGateway gateway) {
        paymentGateways.add(gateway);
    }

    public void processPaymentWithAllGateways(PaymentDetails paymentDetails) {
        for (PaymentGateway gateway : paymentGateways) {
            System.out.println("Processing with: " + gateway.getGatewayName());
            boolean success = gateway.processPayment(paymentDetails);
            System.out.println("Result: " + (success ? "SUCCESS" : "FAILED"));
            System.out.println("---");
        }
    }

    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        processor.addGateway(new StripeAdapter(new main.java.com.payment.gateway.StripeGateway()));
        processor.addGateway(new PayPalAdapter(new main.java.com.payment.gateway.PayPalGateway()));

        PaymentDetails payment = new PaymentDetails(
                new BigDecimal("99.99"),
                "USD",
                "Premium Subscription",
                "customer@example.com"
        );

        processor.processPaymentWithAllGateways(payment);
    }
}