package com.shiftly.timesheet.domain;

import com.shiftly.shared.domain.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidade para registro de ponto
 * Implementa conformidade com Portaria MTP nº 671/2021
 */
@Entity
@Table(name = "punch_records",
       indexes = {
           @Index(name = "idx_punch_user_date", columnList = "user_id, punch_date"),
           @Index(name = "idx_punch_type", columnList = "punch_type"),
           @Index(name = "idx_punch_status", columnList = "status")
       })
public class PunchRecord extends BaseEntity {
    
    @NotNull(message = "ID do usuário é obrigatório")
    @Column(name = "user_id", nullable = false)
    private UUID userId;
    
    @NotNull(message = "Data/hora do ponto é obrigatória")
    @Column(name = "punch_date", nullable = false)
    private LocalDateTime punchDate;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "punch_type", nullable = false)
    private PunchType punchType;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private PunchStatus status = PunchStatus.PENDING;
    
    @Column(name = "location_latitude")
    private Double locationLatitude;
    
    @Column(name = "location_longitude")
    private Double locationLongitude;
    
    @Column(name = "location_address", length = 255)
    private String locationAddress;
    
    @Column(name = "device_info", length = 255)
    private String deviceInfo;
    
    @Column(name = "ip_address", length = 45)
    private String ipAddress;
    
    @Column(name = "facial_recognition_score")
    private Double facialRecognitionScore;
    
    @Column(name = "facial_recognition_data", columnDefinition = "TEXT")
    private String facialRecognitionData;
    
    @Column(name = "blockchain_hash", length = 64)
    private String blockchainHash;
    
    @Column(name = "blockchain_transaction_id", length = 100)
    private String blockchainTransactionId;
    
    @Column(name = "approval_notes", length = 500)
    private String approvalNotes;
    
    @Column(name = "approved_by")
    private UUID approvedBy;
    
    @Column(name = "approved_at")
    private LocalDateTime approvedAt;
    
    @Column(name = "rejection_reason", length = 500)
    private String rejectionReason;
    
    @Column(name = "rejected_by")
    private UUID rejectedBy;
    
    @Column(name = "rejected_at")
    private LocalDateTime rejectedAt;
    
    // Constructors
    protected PunchRecord() {}
    
    public PunchRecord(UUID userId, LocalDateTime punchDate, PunchType punchType) {
        this.userId = userId;
        this.punchDate = punchDate;
        this.punchType = punchType;
        this.status = PunchStatus.PENDING;
    }
    
    // Business Methods
    public void approve(UUID approvedBy, String notes) {
        this.status = PunchStatus.APPROVED;
        this.approvedBy = approvedBy;
        this.approvedAt = LocalDateTime.now();
        this.approvalNotes = notes;
    }
    
    public void reject(UUID rejectedBy, String reason) {
        this.status = PunchStatus.REJECTED;
        this.rejectedBy = rejectedBy;
        this.rejectedAt = LocalDateTime.now();
        this.rejectionReason = reason;
    }
    
    public void setLocation(Double latitude, Double longitude, String address) {
        this.locationLatitude = latitude;
        this.locationLongitude = longitude;
        this.locationAddress = address;
    }
    
    public void setDeviceInfo(String deviceInfo, String ipAddress) {
        this.deviceInfo = deviceInfo;
        this.ipAddress = ipAddress;
    }
    
    public void setFacialRecognition(Double score, String data) {
        this.facialRecognitionScore = score;
        this.facialRecognitionData = data;
    }
    
    public void setBlockchainInfo(String hash, String transactionId) {
        this.blockchainHash = hash;
        this.blockchainTransactionId = transactionId;
    }
    
    // Getters and Setters
    public UUID getUserId() {
        return userId;
    }
    
    public void setUserId(UUID userId) {
        this.userId = userId;
    }
    
    public LocalDateTime getPunchDate() {
        return punchDate;
    }
    
    public void setPunchDate(LocalDateTime punchDate) {
        this.punchDate = punchDate;
    }
    
    public PunchType getPunchType() {
        return punchType;
    }
    
    public void setPunchType(PunchType punchType) {
        this.punchType = punchType;
    }
    
    public PunchStatus getStatus() {
        return status;
    }
    
    public void setStatus(PunchStatus status) {
        this.status = status;
    }
    
    public Double getLocationLatitude() {
        return locationLatitude;
    }
    
    public void setLocationLatitude(Double locationLatitude) {
        this.locationLatitude = locationLatitude;
    }
    
    public Double getLocationLongitude() {
        return locationLongitude;
    }
    
    public void setLocationLongitude(Double locationLongitude) {
        this.locationLongitude = locationLongitude;
    }
    
    public String getLocationAddress() {
        return locationAddress;
    }
    
    public void setLocationAddress(String locationAddress) {
        this.locationAddress = locationAddress;
    }
    
    public String getDeviceInfo() {
        return deviceInfo;
    }
    
    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }
    
    public String getIpAddress() {
        return ipAddress;
    }
    
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    
    public Double getFacialRecognitionScore() {
        return facialRecognitionScore;
    }
    
    public void setFacialRecognitionScore(Double facialRecognitionScore) {
        this.facialRecognitionScore = facialRecognitionScore;
    }
    
    public String getFacialRecognitionData() {
        return facialRecognitionData;
    }
    
    public void setFacialRecognitionData(String facialRecognitionData) {
        this.facialRecognitionData = facialRecognitionData;
    }
    
    public String getBlockchainHash() {
        return blockchainHash;
    }
    
    public void setBlockchainHash(String blockchainHash) {
        this.blockchainHash = blockchainHash;
    }
    
    public String getBlockchainTransactionId() {
        return blockchainTransactionId;
    }
    
    public void setBlockchainTransactionId(String blockchainTransactionId) {
        this.blockchainTransactionId = blockchainTransactionId;
    }
    
    public String getApprovalNotes() {
        return approvalNotes;
    }
    
    public void setApprovalNotes(String approvalNotes) {
        this.approvalNotes = approvalNotes;
    }
    
    public UUID getApprovedBy() {
        return approvedBy;
    }
    
    public void setApprovedBy(UUID approvedBy) {
        this.approvedBy = approvedBy;
    }
    
    public LocalDateTime getApprovedAt() {
        return approvedAt;
    }
    
    public void setApprovedAt(LocalDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }
    
    public String getRejectionReason() {
        return rejectionReason;
    }
    
    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
    
    public UUID getRejectedBy() {
        return rejectedBy;
    }
    
    public void setRejectedBy(UUID rejectedBy) {
        this.rejectedBy = rejectedBy;
    }
    
    public LocalDateTime getRejectedAt() {
        return rejectedAt;
    }
    
    public void setRejectedAt(LocalDateTime rejectedAt) {
        this.rejectedAt = rejectedAt;
    }
}



