package org.isimo.payload;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class OrderCreatedPayload {

    private final String paymentMethod;
    private final BigDecimal amount;

    @JsonCreator
    public OrderCreatedPayload(
            @JsonProperty("paymentMethod") String paymentMethod,
            @JsonProperty("amount") BigDecimal amount
    ) {
        this.paymentMethod = paymentMethod;
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
