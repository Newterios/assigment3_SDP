package main.java.com.payment.gateway;

import java.math.BigDecimal;

public class StripeGateway {
    public boolean createCharge(String email, BigDecimal amount, String currency, String description) {
        System.out.println("Processing Stripe charge: " + amount + " " + currency + " for " + email);
        return Math.random() > 0.1;
    }

    public boolean refundCharge(String chargeId) {
        System.out.println("Refunding Stripe charge: " + chargeId);
        return Math.random() > 0.1;
    }

    public String generateTransactionId() {
        return "stripe_" + System.currentTimeMillis();
    }
}