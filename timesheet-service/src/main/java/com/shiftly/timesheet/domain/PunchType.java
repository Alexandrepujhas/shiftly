package com.shiftly.timesheet.domain;

/**
 * Enum para tipos de registro de ponto
 * Implementa conformidade com CLT 2025
 */
public enum PunchType {
    ENTRY("Entrada", "Registro de entrada no trabalho"),
    EXIT("Saída", "Registro de saída do trabalho"),
    BREAK_START("Início do Intervalo", "Início do intervalo para refeição"),
    BREAK_END("Fim do Intervalo", "Fim do intervalo para refeição"),
    OVERTIME_START("Início de Hora Extra", "Início de trabalho em hora extra"),
    OVERTIME_END("Fim de Hora Extra", "Fim de trabalho em hora extra"),
    REMOTE_START("Início Remoto", "Início de trabalho remoto"),
    REMOTE_END("Fim Remoto", "Fim de trabalho remoto");
    
    private final String description;
    private final String details;
    
    PunchType(String description, String details) {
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
     * Verifica se é um tipo de entrada
     */
    public boolean isEntry() {
        return this == ENTRY || this == BREAK_END || this == OVERTIME_START || this == REMOTE_START;
    }
    
    /**
     * Verifica se é um tipo de saída
     */
    public boolean isExit() {
        return this == EXIT || this == BREAK_START || this == OVERTIME_END || this == REMOTE_END;
    }
    
    /**
     * Verifica se é trabalho remoto
     */
    public boolean isRemote() {
        return this == REMOTE_START || this == REMOTE_END;
    }
    
    /**
     * Verifica se é hora extra
     */
    public boolean isOvertime() {
        return this == OVERTIME_START || this == OVERTIME_END;
    }
    
    /**
     * Verifica se é intervalo
     */
    public boolean isBreak() {
        return this == BREAK_START || this == BREAK_END;
    }
}



