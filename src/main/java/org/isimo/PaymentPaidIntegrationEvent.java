package org.isimo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.isimo.payload.PaymentPaidPayload;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class PaymentPaidIntegrationEvent extends IntegrationEvent {

    private final PaymentPaidPayload payload;

    public static final String EVENT_TYPE = "PaymentPaid";
    public static final int VERSION = 1;

    @JsonCreator
    public PaymentPaidIntegrationEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("aggregationId") UUID aggregateId,
            @JsonProperty("occurredAt") Instant occurredAt,
            @JsonProperty("correlationId") String correlationId,
            @JsonProperty("payload") PaymentPaidPayload payload) {
        super(eventId, aggregateId, EVENT_TYPE, occurredAt, VERSION, correlationId);
        this.payload = payload;
    }

    public static PaymentPaidIntegrationEvent create(UUID orderId, UUID paymentId, String correlationId, String provider, BigDecimal amount) {
        return new PaymentPaidIntegrationEvent(
                UUID.randomUUID(),
                orderId,
                Instant.now(),
                correlationId,
                new PaymentPaidPayload(paymentId, provider, amount)
        );
    }

    @Override
    public String getEventType() {
        return EVENT_TYPE;
    }

    @Override
    public int getVersion() {
        return VERSION;
    }

    public PaymentPaidPayload getPayload() {
        return payload;
    }
}