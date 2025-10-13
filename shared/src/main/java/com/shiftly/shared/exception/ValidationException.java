package com.shiftly.shared.exception;

/**
 * Exceção de validação
 * Usada para erros de validação de dados de entrada
 */
public class ValidationException extends BusinessException {
    
    public ValidationException(String message) {
        super("VALIDATION_ERROR", message);
    }
    
    public ValidationException(String message, Object... parameters) {
        super("VALIDATION_ERROR", message, parameters);
    }
}



