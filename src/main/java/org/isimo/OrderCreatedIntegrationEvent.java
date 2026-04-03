package org.isimo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.isimo.payload.OrderCreatedPayload;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class OrderCreatedIntegrationEvent implements IntegrationEvent {

    private final UUID eventId;
    private final UUID aggregateId;
    private final OrderCreatedPayload payload;
    private final Instant occurredAt;

    public static final String EVENT_TYPE = "OrderCreated";
    public static final int VERSION = 1;

    @JsonCreator
    public OrderCreatedIntegrationEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("aggregateId") UUID aggregateId,
            @JsonProperty("occurredAt") Instant occurredAt,
            @JsonProperty("payload") OrderCreatedPayload payload) {
        this.eventId = eventId;
        this.aggregateId = aggregateId;
        this.payload = payload;
        this.occurredAt = occurredAt;
    }

    public static OrderCreatedIntegrationEvent create(UUID orderId, BigDecimal amount, String paymentMethod) {
        return new OrderCreatedIntegrationEvent(
                UUID.randomUUID(),
                orderId,
                Instant.now(),
                new OrderCreatedPayload(paymentMethod, amount)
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

    public OrderCreatedPayload getPayload() {
        return payload;
    }
}