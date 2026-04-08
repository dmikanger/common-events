package org.isimo.payload;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.UUID;

public class PaymentFailedPayload {

    private final UUID paymentId;
    private final String paymentProvider;
    private final BigDecimal amount;
    private final String reason;

    @JsonCreator
    public PaymentFailedPayload(
            @JsonProperty("paymentId") UUID paymentId,
            @JsonProperty("paymentProvider") String paymentProvider,
            @JsonProperty("amount") BigDecimal amount,
            @JsonProperty("reason") String reason) {
        this.paymentId = paymentId;
        this.paymentProvider = paymentProvider;
        this.amount = amount;
        this.reason = reason;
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

    public String getReason() {
        return reason;
    }
}
