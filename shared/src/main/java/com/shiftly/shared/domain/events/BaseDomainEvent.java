package com.shiftly.shared.domain.events;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Implementação base para eventos de domínio
 */
public abstract class BaseDomainEvent implements DomainEvent {
    
    @JsonProperty("eventId")
    private final UUID eventId;
    
    @JsonProperty("occurredOn")
    private final LocalDateTime occurredOn;
    
    @JsonProperty("eventVersion")
    private final String eventVersion;
    
    @JsonProperty("eventType")
    private final String eventType;
    
    @JsonProperty("aggregateId")
    private final UUID aggregateId;
    
    @JsonProperty("aggregateType")
    private final String aggregateType;
    
    private static final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());
    
    protected BaseDomainEvent(UUID aggregateId, String aggregateType, String eventVersion) {
        this.eventId = UUID.randomUUID();
        this.occurredOn = LocalDateTime.now();
        this.eventVersion = eventVersion;
        this.eventType = this.getClass().getSimpleName();
        this.aggregateId = aggregateId;
        this.aggregateType = aggregateType;
    }
    
    @Override
    public UUID getEventId() {
        return eventId;
    }
    
    @Override
    public LocalDateTime getOccurredOn() {
        return occurredOn;
    }
    
    @Override
    public String getEventVersion() {
        return eventVersion;
    }
    
    @Override
    public String getEventType() {
        return eventType;
    }
    
    @Override
    public String getEventData() {
        try {
            return objectMapper.writeValueAsString(this);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao serializar evento", e);
        }
    }
    
    @Override
    public UUID getAggregateId() {
        return aggregateId;
    }
    
    @Override
    public String getAggregateType() {
        return aggregateType;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BaseDomainEvent that = (BaseDomainEvent) obj;
        return eventId.equals(that.eventId);
    }
    
    @Override
    public int hashCode() {
        return eventId.hashCode();
    }
    
    @Override
    public String toString() {
        return String.format("%s{eventId=%s, occurredOn=%s, aggregateId=%s}", 
                eventType, eventId, occurredOn, aggregateId);
    }
}



