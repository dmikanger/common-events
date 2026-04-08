package org.isimo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.isimo.payload.PaymentFailedPayload;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class PaymentFailedIntegrationEvent implements IntegrationEvent{

    private final UUID eventId;
    private final UUID aggregateId;
    private final PaymentFailedPayload payload;
    private final Instant occurredAt;

    public static final String EVENT_TYPE = "PaymentFailed";
    public static final int VERSION = 1;

    @JsonCreator
    public PaymentFailedIntegrationEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("aggregateId") UUID aggregateId,
            @JsonProperty("occurredAt") Instant occurredAt,
            @JsonProperty("payload") PaymentFailedPayload payload) {
        this.eventId = eventId;
        this.aggregateId = aggregateId;
        this.payload = payload;
        this.occurredAt = occurredAt;
    }

    public static PaymentFailedIntegrationEvent create(UUID paymentId, UUID aggregateId, String provider, BigDecimal amount, String reason) {
        return new PaymentFailedIntegrationEvent(
                UUID.randomUUID(),
                aggregateId,
                Instant.now(),
                new PaymentFailedPayload(paymentId, provider, amount, reason));
    }

    @Override
    public UUID getEventId() {
        return eventId;
    }

    @Override
    public UUID getAggregateId() {
        return aggregateId;
    }

    @Override
    public String getEventType() {
        return EVENT_TYPE;
    }

    @Override
    public Instant getOccurredAt() {
        return occurredAt;
    }

    @Override
    public int getVersion() {
        return VERSION;
    }

    public PaymentFailedPayload getPayload() {
        return payload;
    }
}
