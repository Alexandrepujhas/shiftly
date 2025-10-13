package com.shiftly.auth.repository;

import com.shiftly.auth.domain.Role;
import com.shiftly.auth.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository para entidade User
 * Implementa padrão Repository com queries customizadas
 */
@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    
    /**
     * Busca usuário por email
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Busca usuário por CPF
     */
    Optional<User> findByCpf(String cpf);
    
    /**
     * Verifica se email existe
     */
    boolean existsByEmail(String email);
    
    /**
     * Verifica se CPF existe
     */
    boolean existsByCpf(String cpf);
    
    /**
     * Busca usuários ativos
     */
    List<User> findByActiveTrue();
    
    /**
     * Busca usuários por role
     */
    List<User> findByRolesContaining(Role role);
    
    /**
     * Busca usuários por departamento
     */
    @Query("SELECT u FROM User u WHERE u.companyInfo.department = :department AND u.active = true")
    List<User> findByDepartment(@Param("department") String department);
    
    /**
     * Busca usuários com tentativas de login falhadas
     */
    @Query("SELECT u FROM User u WHERE u.failedLoginAttempts >= :maxAttempts AND u.active = true")
    List<User> findUsersWithFailedLoginAttempts(@Param("maxAttempts") Integer maxAttempts);
    
    /**
     * Busca usuários bloqueados
     */
    @Query("SELECT u FROM User u WHERE u.lockedUntil > :now AND u.active = true")
    List<User> findLockedUsers(@Param("now") LocalDateTime now);
    
    /**
     * Busca usuários que não fizeram login recentemente
     */
    @Query("SELECT u FROM User u WHERE u.lastLogin < :cutoffDate OR u.lastLogin IS NULL")
    List<User> findInactiveUsers(@Param("cutoffDate") LocalDateTime cutoffDate);
    
    /**
     * Busca usuários com senha expirada
     */
    @Query("SELECT u FROM User u WHERE u.passwordChangedAt < :cutoffDate")
    List<User> findUsersWithExpiredPassword(@Param("cutoffDate") LocalDateTime cutoffDate);
    
    /**
     * Busca usuários por filtros
     */
    @Query("SELECT u FROM User u WHERE " +
           "(:name IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:email IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%'))) AND " +
           "(:department IS NULL OR u.companyInfo.department = :department) AND " +
           "(:active IS NULL OR u.active = :active)")
    Page<User> findByFilters(@Param("name") String name,
                            @Param("email") String email,
                            @Param("department") String department,
                            @Param("active") Boolean active,
                            Pageable pageable);
    
    /**
     * Conta usuários por role
     */
    @Query("SELECT COUNT(u) FROM User u JOIN u.roles r WHERE r = :role AND u.active = true")
    long countByRole(@Param("role") Role role);
    
    /**
     * Conta usuários por departamento
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.companyInfo.department = :department AND u.active = true")
    long countByDepartment(@Param("department") String department);
    
    /**
     * Busca usuários para auditoria
     */
    @Query("SELECT u FROM User u WHERE u.updatedAt BETWEEN :startDate AND :endDate")
    List<User> findUsersUpdatedBetween(@Param("startDate") LocalDateTime startDate,
                                      @Param("endDate") LocalDateTime endDate);
}



