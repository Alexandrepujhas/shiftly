package com.shiftly.geolocation.domain;

import com.shiftly.shared.domain.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.locationtech.jts.geom.Point;

import java.util.UUID;

/**
 * Entidade para geofences (áreas geográficas)
 * Implementa validação de localização para registro de ponto
 */
@Entity
@Table(name = "geofences",
       indexes = {
           @Index(name = "idx_geofence_company", columnList = "company_id"),
           @Index(name = "idx_geofence_active", columnList = "active"),
           @Index(name = "idx_geofence_location", columnList = "center_point")
       })
public class Geofence extends BaseEntity {
    
    @NotNull(message = "ID da empresa é obrigatório")
    @Column(name = "company_id", nullable = false)
    private UUID companyId;
    
    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    @Size(max = 500, message = "Descrição deve ter no máximo 500 caracteres")
    @Column(name = "description", length = 500)
    private String description;
    
    @NotNull(message = "Ponto central é obrigatório")
    @Column(name = "center_point", nullable = false, columnDefinition = "geometry(Point,4326)")
    private Point centerPoint;
    
    @NotNull(message = "Raio é obrigatório")
    @Column(name = "radius_meters", nullable = false)
    private Double radiusMeters;
    
    @NotNull(message = "Status ativo é obrigatório")
    @Column(name = "active", nullable = false)
    private Boolean active = true;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private GeofenceType type;
    
    @Column(name = "allowed_punch_types", length = 100)
    private String allowedPunchTypes;
    
    @Column(name = "time_restrictions", length = 200)
    private String timeRestrictions;
    
    @Column(name = "validation_rules", length = 500)
    private String validationRules;
    
    // Constructors
    protected Geofence() {}
    
    public Geofence(UUID companyId, String name, Point centerPoint, Double radiusMeters, GeofenceType type) {
        this.companyId = companyId;
        this.name = name;
        this.centerPoint = centerPoint;
        this.radiusMeters = radiusMeters;
        this.type = type;
        this.active = true;
    }
    
    // Business Methods
    public void activate() {
        this.active = true;
    }
    
    public void deactivate() {
        this.active = false;
    }
    
    public boolean isPointInside(Point point) {
        if (point == null || centerPoint == null) {
            return false;
        }
        
        // Calcula distância entre pontos usando fórmula de Haversine
        double distance = calculateDistance(
            centerPoint.getY(), centerPoint.getX(),
            point.getY(), point.getX()
        );
        
        return distance <= radiusMeters;
    }
    
    /**
     * Calcula distância entre dois pontos usando fórmula de Haversine
     */
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371000; // Raio da Terra em metros
        
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return R * c;
    }
    
    // Getters and Setters
    public UUID getCompanyId() {
        return companyId;
    }
    
    public void setCompanyId(UUID companyId) {
        this.companyId = companyId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Point getCenterPoint() {
        return centerPoint;
    }
    
    public void setCenterPoint(Point centerPoint) {
        this.centerPoint = centerPoint;
    }
    
    public Double getRadiusMeters() {
        return radiusMeters;
    }
    
    public void setRadiusMeters(Double radiusMeters) {
        this.radiusMeters = radiusMeters;
    }
    
    public Boolean getActive() {
        return active;
    }
    
    public void setActive(Boolean active) {
        this.active = active;
    }
    
    public GeofenceType getType() {
        return type;
    }
    
    public void setType(GeofenceType type) {
        this.type = type;
    }
    
    public String getAllowedPunchTypes() {
        return allowedPunchTypes;
    }
    
    public void setAllowedPunchTypes(String allowedPunchTypes) {
        this.allowedPunchTypes = allowedPunchTypes;
    }
    
    public String getTimeRestrictions() {
        return timeRestrictions;
    }
    
    public void setTimeRestrictions(String timeRestrictions) {
        this.timeRestrictions = timeRestrictions;
    }
    
    public String getValidationRules() {
        return validationRules;
    }
    
    public void setValidationRules(String validationRules) {
        this.validationRules = validationRules;
    }
}



