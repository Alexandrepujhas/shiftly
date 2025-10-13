package com.shiftly.auth.service;

import com.shiftly.auth.domain.Role;
import com.shiftly.auth.domain.User;
import com.shiftly.auth.dto.CreateUserRequest;
import com.shiftly.auth.dto.UpdateUserRequest;
import com.shiftly.auth.dto.UserResponse;
import com.shiftly.auth.repository.UserRepository;
import com.shiftly.shared.exception.BusinessException;
import com.shiftly.shared.exception.ResourceNotFoundException;
import com.shiftly.shared.security.CryptoUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Serviço para gerenciamento de usuários
 * Implementa lógica de negócio para usuários
 */
@Service
@Transactional
public class UserService {
    
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CryptoUtils cryptoUtils;
    
    /**
     * Cria novo usuário
     */
    public UserResponse createUser(CreateUserRequest request) {
        logger.info("Criando usuário: {}", request.getEmail());
        
        // Validações
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("EMAIL_ALREADY_EXISTS", "Email já cadastrado");
        }
        
        if (userRepository.existsByCpf(request.getCpf())) {
            throw new BusinessException("CPF_ALREADY_EXISTS", "CPF já cadastrado");
        }
        
        // Criptografa dados sensíveis
        String encryptedCpf = cryptoUtils.encrypt(request.getCpf());
        String salt = CryptoUtils.generateSalt();
        String passwordHash = cryptoUtils.hashPassword(request.getPassword(), salt);
        
        // Cria usuário
        User user = new User(
            request.getName(),
            request.getEmail(),
            encryptedCpf,
            passwordHash,
            salt
        );
        
        // Adiciona roles
        if (request.getRoles() != null) {
            request.getRoles().forEach(user::addRole);
        } else {
            user.addRole(Role.EMPLOYEE);
        }
        
        // Informações pessoais
        if (request.getPersonalInfo() != null) {
            user.setPersonalInfo(request.getPersonalInfo());
        }
        
        // Informações da empresa
        if (request.getCompanyInfo() != null) {
            user.setCompanyInfo(request.getCompanyInfo());
        }
        
        User savedUser = userRepository.save(user);
        logger.info("Usuário criado com sucesso: {}", savedUser.getId());
        
        return mapToResponse(savedUser);
    }
    
    /**
     * Busca usuário por ID
     */
    @Transactional(readOnly = true)
    public UserResponse getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id.toString()));
        
        return mapToResponse(user);
    }
    
    /**
     * Busca usuário por email
     */
    @Transactional(readOnly = true)
    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", email));
        
        return mapToResponse(user);
    }
    
    /**
     * Lista usuários com paginação
     */
    @Transactional(readOnly = true)
    public Page<UserResponse> getUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(this::mapToResponse);
    }
    
    /**
     * Lista usuários por filtros
     */
    @Transactional(readOnly = true)
    public Page<UserResponse> getUsersByFilters(String name, String email, 
                                              String department, Boolean active, 
                                              Pageable pageable) {
        return userRepository.findByFilters(name, email, department, active, pageable)
                .map(this::mapToResponse);
    }
    
    /**
     * Atualiza usuário
     */
    public UserResponse updateUser(UUID id, UpdateUserRequest request) {
        logger.info("Atualizando usuário: {}", id);
        
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id.toString()));
        
        // Atualiza campos básicos
        if (request.getName() != null) {
            user.setName(request.getName());
        }
        
        if (request.getEmail() != null && !request.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(request.getEmail())) {
                throw new BusinessException("EMAIL_ALREADY_EXISTS", "Email já cadastrado");
            }
            user.setEmail(request.getEmail());
        }
        
        // Atualiza informações pessoais
        if (request.getPersonalInfo() != null) {
            user.setPersonalInfo(request.getPersonalInfo());
        }
        
        // Atualiza informações da empresa
        if (request.getCompanyInfo() != null) {
            user.setCompanyInfo(request.getCompanyInfo());
        }
        
        // Atualiza roles
        if (request.getRoles() != null) {
            user.getRoles().clear();
            request.getRoles().forEach(user::addRole);
        }
        
        User savedUser = userRepository.save(user);
        logger.info("Usuário atualizado com sucesso: {}", savedUser.getId());
        
        return mapToResponse(savedUser);
    }
    
    /**
     * Ativa usuário
     */
    public void activateUser(UUID id) {
        logger.info("Ativando usuário: {}", id);
        
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id.toString()));
        
        user.activate();
        userRepository.save(user);
        
        logger.info("Usuário ativado: {}", id);
    }
    
    /**
     * Desativa usuário
     */
    public void deactivateUser(UUID id) {
        logger.info("Desativando usuário: {}", id);
        
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id.toString()));
        
        user.deactivate();
        userRepository.save(user);
        
        logger.info("Usuário desativado: {}", id);
    }
    
    /**
     * Altera senha do usuário
     */
    public void changePassword(UUID id, String currentPassword, String newPassword) {
        logger.info("Alterando senha do usuário: {}", id);
        
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id.toString()));
        
        // Verifica senha atual
        if (!cryptoUtils.verifyPassword(currentPassword, user.getSalt(), user.getPasswordHash())) {
            throw new BusinessException("INVALID_CURRENT_PASSWORD", "Senha atual inválida");
        }
        
        // Gera nova senha
        String salt = CryptoUtils.generateSalt();
        String passwordHash = cryptoUtils.hashPassword(newPassword, salt);
        
        user.updatePassword(passwordHash);
        user.setSalt(salt);
        
        userRepository.save(user);
        logger.info("Senha alterada com sucesso: {}", id);
    }
    
    /**
     * Reseta senha do usuário
     */
    public void resetPassword(UUID id, String newPassword) {
        logger.info("Resetando senha do usuário: {}", id);
        
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id.toString()));
        
        String salt = CryptoUtils.generateSalt();
        String passwordHash = cryptoUtils.hashPassword(newPassword, salt);
        
        user.updatePassword(passwordHash);
        user.setSalt(salt);
        
        userRepository.save(user);
        logger.info("Senha resetada com sucesso: {}", id);
    }
    
    /**
     * Verifica email do usuário
     */
    public void verifyEmail(UUID id) {
        logger.info("Verificando email do usuário: {}", id);
        
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id.toString()));
        
        user.verifyEmail();
        userRepository.save(user);
        
        logger.info("Email verificado: {}", id);
    }
    
    /**
     * Lista usuários inativos
     */
    @Transactional(readOnly = true)
    public List<UserResponse> getInactiveUsers(int days) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);
        return userRepository.findInactiveUsers(cutoffDate)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista usuários com senha expirada
     */
    @Transactional(readOnly = true)
    public List<UserResponse> getUsersWithExpiredPassword(int days) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);
        return userRepository.findUsersWithExpiredPassword(cutoffDate)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Mapeia User para UserResponse
     */
    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .active(user.getActive())
                .emailVerified(user.getEmailVerified())
                .lastLogin(user.getLastLogin())
                .roles(user.getRoles())
                .personalInfo(user.getPersonalInfo())
                .companyInfo(user.getCompanyInfo())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}



