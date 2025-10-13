package com.shiftly.shared.domain.events;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Interface para eventos de domínio
 * Implementa padrão Domain Events do DDD
 */
public interface DomainEvent {
    
    /**
     * ID único do evento
     */
    UUID getEventId();
    
    /**
     * Timestamp de quando o evento ocorreu
     */
    LocalDateTime getOccurredOn();
    
    /**
     * Versão do evento para compatibilidade
     */
    String getEventVersion();
    
    /**
     * Tipo do evento
     */
    String getEventType();
    
    /**
     * Dados do evento serializados
     */
    String getEventData();
    
    /**
     * ID da agregação que gerou o evento
     */
    UUID getAggregateId();
    
    /**
     * Tipo da agregação
     */
    String getAggregateType();
}



