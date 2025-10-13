package com.shiftly.shared.exception;

/**
 * Exceção para recursos não encontrados
 */
public class ResourceNotFoundException extends BusinessException {
    
    public ResourceNotFoundException(String message) {
        super("RESOURCE_NOT_FOUND", message);
    }
    
    public ResourceNotFoundException(String resource, String identifier) {
        super("RESOURCE_NOT_FOUND", String.format("%s com identificador %s não encontrado", resource, identifier));
    }
}



