package com.shiftly.geolocation.domain;

/**
 * Enum para tipos de geofence
 */
public enum GeofenceType {
    WORK_LOCATION("Local de Trabalho", "Área principal de trabalho"),
    BRANCH_OFFICE("Filial", "Filial da empresa"),
    CLIENT_LOCATION("Local do Cliente", "Local de atendimento ao cliente"),
    HOME_OFFICE("Home Office", "Trabalho remoto"),
    MEETING_ROOM("Sala de Reunião", "Sala para reuniões"),
    TRAINING_CENTER("Centro de Treinamento", "Local para treinamentos"),
    WAREHOUSE("Depósito", "Depósito ou armazém"),
    FIELD_WORK("Campo", "Trabalho de campo");
    
    private final String description;
    private final String details;
    
    GeofenceType(String description, String details) {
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
     * Verifica se permite trabalho remoto
     */
    public boolean allowsRemoteWork() {
        return this == HOME_OFFICE || this == CLIENT_LOCATION || this == FIELD_WORK;
    }
    
    /**
     * Verifica se é local fixo
     */
    public boolean isFixedLocation() {
        return this == WORK_LOCATION || this == BRANCH_OFFICE || this == MEETING_ROOM || this == TRAINING_CENTER || this == WAREHOUSE;
    }
    
    /**
     * Verifica se requer validação especial
     */
    public boolean requiresSpecialValidation() {
        return this == CLIENT_LOCATION || this == FIELD_WORK;
    }
}



