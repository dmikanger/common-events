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
        @JsonSubTypes.Type(value = OrderPaidIntegrationEvent.class, name = "OrderPaid"),
        @JsonSubTypes.Type(value = OrderCreatedIntegrationEvent.class, name = "OrderCreated"),
        @JsonSubTypes.Type(value = PaymentFailedIntegrationEvent.class, name = "PaymentFailed")
        //інші типи подій
})
public interface IntegrationEvent {

    UUID getEventId();
    UUID getAggregateId();
    String getEventType();
    Instant getOccurredAt();
    int getVersion();

}