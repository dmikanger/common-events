package org.isimo.payload;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.UUID;

public class PaymentPaidPayload {

    private final UUID paymentId;
    private final String paymentProvider;
    private final BigDecimal amount;

    @JsonCreator
    public PaymentPaidPayload(@JsonProperty("paymentId") UUID paymentId,
                              @JsonProperty("paymentProvider") String paymentProvider,
                              @JsonProperty("amount") BigDecimal amount) {
        this.paymentId = paymentId;
        this.paymentProvider = paymentProvider;
        this.amount = amount;
    }

    public UUID getPaymentId() {
        return paymentId;
    }

    public String getPaymentProvider() {
        return paymentProvider;
    }

    public BigDecimal getAmount() {
        return amount;
    }


}