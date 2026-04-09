package org.isimo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.isimo.payload.OrderCreatedPayload;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class OrderCreatedIntegrationEvent extends IntegrationEvent {

    private final OrderCreatedPayload payload;

    public static final String EVENT_TYPE = "OrderCreated";
    public static final int VERSION = 1;

    @JsonCreator
    public OrderCreatedIntegrationEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("aggregateId") UUID aggregateId,
            @JsonProperty("occurredAt") Instant occurredAt,
            @JsonProperty("correlationId") String correlationId,
            @JsonProperty("payload") OrderCreatedPayload payload) {
        super(eventId, aggregateId, EVENT_TYPE, occurredAt, VERSION, correlationId);
        this.payload = payload;
    }

    public static OrderCreatedIntegrationEvent create(UUID orderId, String correlationId, BigDecimal amount, String paymentMethod) {
        return new OrderCreatedIntegrationEvent(
                UUID.randomUUID(),
                orderId,
                Instant.now(),
                correlationId,
                new OrderCreatedPayload(paymentMethod, amount)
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

    public OrderCreatedPayload getPayload() {
        return payload;
    }
}