package org.isimo;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.time.Instant;
import java.util.UUID;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY, // використовуємо поле, що вже є в JSON
        property = "eventType",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = OrderCreatedIntegrationEvent.class, name = "OrderCreated"),
        @JsonSubTypes.Type(value = PaymentRequestIntegrationEvent.class, name = "PaymentRequest"),
        @JsonSubTypes.Type(value = PaymentPaidIntegrationEvent.class, name = "PaymentPaid"),
        @JsonSubTypes.Type(value = PaymentFailedIntegrationEvent.class, name = "PaymentFailed")
        //інші типи подій
})
public abstract class IntegrationEvent {

    private UUID eventId;
    private UUID aggregateId;
    private String eventType;
    private Instant occurredAt;
    private int version;
    private String correlationId;

    protected IntegrationEvent() {}

    protected IntegrationEvent(
            UUID eventId,
            UUID aggregateId,
            String eventType,
            Instant occurredAt,
            int version,
            String correlationId) {
        this.eventId = eventId;
        this.aggregateId = aggregateId;
        this.occurredAt = occurredAt;
        this.correlationId = correlationId;
        this.eventType = eventType;
        this.version = version;
    }

    public UUID getEventId() {
        return eventId;
    };

    public UUID getAggregateId() {
        return aggregateId;
    };

    public String getEventType() {
        return eventType;
    };

    public Instant getOccurredAt() {
        return occurredAt;
    };

    public int getVersion() {
        return version;
    };

    public String getCorrelationId() {
        return correlationId;
    }

}