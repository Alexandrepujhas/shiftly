package com.shiftly.shared.domain;

import java.io.Serializable;

/**
 * Interface para Value Objects
 * Implementa padrão DDD para objetos de valor
 */
public interface ValueObject extends Serializable {
    
    /**
     * Verifica se dois value objects são iguais
     */
    boolean equals(Object obj);
    
    /**
     * Retorna hash code do value object
     */
    int hashCode();
    
    /**
     * Retorna representação string do value object
     */
    String toString();
}



