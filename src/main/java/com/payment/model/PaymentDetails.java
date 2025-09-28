package main.java.com.payment.model;

import java.math.BigDecimal;

public class PaymentDetails {
    private final BigDecimal amount;
    private final String currency;
    private final String description;
    private final String customerEmail;

    public PaymentDetails(BigDecimal amount, String currency, String description, String customerEmail) {
        this.amount = amount;
        this.currency = currency;
        this.description = description;
        this.customerEmail = customerEmail;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getDescription() {
        return description;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }
}