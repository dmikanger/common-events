package org.isimo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.isimo.payload.OrderPaidPayload;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class OrderPaidIntegrationEvent extends IntegrationEvent {

    private final OrderPaidPayload payload;

    public static final String EVENT_TYPE = "OrderPaid";
    public static final int VERSION = 1;

    @JsonCreator
    public OrderPaidIntegrationEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("aggregationId") UUID aggregateId,
            @JsonProperty("occurredAt") Instant occurredAt,
            @JsonProperty("correlationId") String correlationId,
            @JsonProperty("payload") OrderPaidPayload payload) {
        super(eventId, aggregateId, EVENT_TYPE, occurredAt, VERSION, correlationId);
        this.payload = payload;
    }

    public static OrderPaidIntegrationEvent create(UUID orderId, UUID paymentId, String correlationId, String provider, BigDecimal amount) {
        return new OrderPaidIntegrationEvent(
                UUID.randomUUID(),
                orderId,
                Instant.now(),
                correlationId,
                new OrderPaidPayload(paymentId, provider, amount)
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

    public OrderPaidPayload getPayload() {
        return payload;
    }
}