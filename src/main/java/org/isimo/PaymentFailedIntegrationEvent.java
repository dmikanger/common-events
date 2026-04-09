package org.isimo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.isimo.payload.PaymentFailedPayload;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class PaymentFailedIntegrationEvent extends IntegrationEvent {

    private final PaymentFailedPayload payload;

    public static final String EVENT_TYPE = "PaymentFailed";
    public static final int VERSION = 1;

    @JsonCreator
    public PaymentFailedIntegrationEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("aggregateId") UUID aggregateId,
            @JsonProperty("occurredAt") Instant occurredAt,
            @JsonProperty("correlationId") String correlationId,
            @JsonProperty("payload") PaymentFailedPayload payload) {
        super(eventId, aggregateId, EVENT_TYPE, occurredAt, VERSION, correlationId);
        this.payload = payload;
    }

    public static PaymentFailedIntegrationEvent create(
            UUID paymentId,
            UUID aggregateId,
            String correlationId,
            String provider,
            BigDecimal amount,
            String reason) {
        return new PaymentFailedIntegrationEvent(
                UUID.randomUUID(),
                aggregateId,
                Instant.now(),
                correlationId,
                new PaymentFailedPayload(paymentId, provider, amount, reason));
    }

    @Override
    public String getEventType() {
        return EVENT_TYPE;
    }

    @Override
    public int getVersion() {
        return VERSION;
    }

    public PaymentFailedPayload getPayload() {
        return payload;
    }
}
