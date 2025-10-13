package com.shiftly.auth.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.shiftly.auth.domain.CompanyInfo;
import com.shiftly.auth.domain.PersonalInfo;
import com.shiftly.auth.domain.Role;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

/**
 * DTO para resposta de usuário
 */
@Data
@Builder
public class UserResponse {
    
    private UUID id;
    private String name;
    private String email;
    private Boolean active;
    private Boolean emailVerified;
    
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime lastLogin;
    
    private Set<Role> roles;
    private PersonalInfo personalInfo;
    private CompanyInfo companyInfo;
    
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
    
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updatedAt;
}



