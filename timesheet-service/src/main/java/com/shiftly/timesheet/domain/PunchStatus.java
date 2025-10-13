package com.shiftly.timesheet.domain;

/**
 * Enum para status de registro de ponto
 */
public enum PunchStatus {
    PENDING("Pendente", "Aguardando aprovação"),
    APPROVED("Aprovado", "Registro aprovado"),
    REJECTED("Rejeitado", "Registro rejeitado"),
    CANCELLED("Cancelado", "Registro cancelado");
    
    private final String description;
    private final String details;
    
    PunchStatus(String description, String details) {
        this.description = description;
        this.details = details;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getDetails() {
        return details;
    }
    
    /**
     * Verifica se está pendente
     */
    public boolean isPending() {
        return this == PENDING;
    }
    
    /**
     * Verifica se foi aprovado
     */
    public boolean isApproved() {
        return this == APPROVED;
    }
    
    /**
     * Verifica se foi rejeitado
     */
    public boolean isRejected() {
        return this == REJECTED;
    }
    
    /**
     * Verifica se foi cancelado
     */
    public boolean isCancelled() {
        return this == CANCELLED;
    }
}



