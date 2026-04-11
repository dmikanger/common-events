package org.isimo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class PaymentRequestIntegrationEvent extends IntegrationEvent {

    private final BigDecimal amount;

    public static final String EVENT_TYPE = "PaymentRequest";
    public static final int VERSION = 1;

    @JsonCreator
    public PaymentRequestIntegrationEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("aggregationId") UUID aggregateId,
            @JsonProperty("occurredAt") Instant occurredAt,
            @JsonProperty("correlationId") String correlationId,
            @JsonProperty("amount") BigDecimal amount) {
        super(eventId, aggregateId, EVENT_TYPE, occurredAt, VERSION, correlationId);
        this.amount = amount;
    }

    public static PaymentRequestIntegrationEvent create(UUID orderId, String correlationId, BigDecimal amount) {
        return new PaymentRequestIntegrationEvent(
                UUID.randomUUID(),
                orderId,
                Instant.now(),
                correlationId,
                amount
        );
    }

    public BigDecimal getAmount() {
        return amount;
    }

}
