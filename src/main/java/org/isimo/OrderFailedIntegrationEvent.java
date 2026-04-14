package org.isimo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.UUID;

public class OrderFailedIntegrationEvent extends IntegrationEvent {

    private final String reason;

    public static final String EVENT_TYPE = "OrderFailed";
    public static final int VERSION = 1;

    @JsonCreator
    public OrderFailedIntegrationEvent(
            @JsonProperty("eventId") UUID eventId,
            @JsonProperty("aggregateId") UUID aggregateId,
            @JsonProperty("occurredAt") Instant occurredAt,
            @JsonProperty("correlationId") String correlationId,
            @JsonProperty("reason") String reason) {
        super(eventId, aggregateId, EVENT_TYPE, occurredAt, VERSION, correlationId);
        this.reason = reason;
    }

    public static OrderFailedIntegrationEvent create(UUID orderId, String correlationId, String reason) {
        return new OrderFailedIntegrationEvent(
                UUID.randomUUID(),
                orderId,
                Instant.now(),
                correlationId,
                reason
        );
    }

    public String getReason() {
        return reason;
    }

    @Override
    public String getEventType() {
        return EVENT_TYPE;
    }

    @Override
    public int getVersion() {
        return VERSION;
    }
}
