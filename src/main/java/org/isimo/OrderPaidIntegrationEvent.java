package org.isimo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.isimo.payload.OrderPaidPayload;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class OrderPaidIntegrationEvent implements IntegrationEvent {

    private final UUID eventId;
    private final UUID aggregateId;
    private final OrderPaidPayload payload;
    private final Instant occurredAt;

    public static final String EVENT_TYPE = "OrderPaid";
    public static final int VERSION = 1;

    @JsonCreator
    public OrderPaidIntegrationEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("aggregationId") UUID aggregateId,
            @JsonProperty("occurredAt") Instant occurredAt,
            @JsonProperty("payload") OrderPaidPayload payload) {
        this.eventId = eventId;
        this.aggregateId = aggregateId;
        this.payload = payload;
        this.occurredAt = occurredAt;
    }

    public static OrderPaidIntegrationEvent create(UUID orderId, UUID paymentId, String provider, BigDecimal amount) {
        return new OrderPaidIntegrationEvent(
                UUID.randomUUID(),
                orderId,
                Instant.now(),
                new OrderPaidPayload(paymentId, provider, amount)
        );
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

    public OrderPaidPayload getPayload() {
        return payload;
    }
}