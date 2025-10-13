package com.shiftly.auth.domain;

/**
 * Enum para roles de usuário
 * Implementa controle de acesso baseado em roles
 */
public enum Role {
    ADMIN("Administrador", "Acesso total ao sistema"),
    HR("Recursos Humanos", "Gestão de funcionários e relatórios"),
    MANAGER("Gerente", "Gestão de equipe e aprovações"),
    EMPLOYEE("Funcionário", "Acesso básico ao sistema"),
    AUDITOR("Auditor", "Acesso somente leitura para auditoria");
    
    private final String description;
    private final String permissions;
    
    Role(String description, String permissions) {
        this.description = description;
        this.permissions = permissions;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getPermissions() {
        return permissions;
    }
    
    /**
     * Verifica se role tem permissão para acessar recurso
     */
    public boolean hasPermission(String resource) {
        return switch (this) {
            case ADMIN -> true;
            case HR -> resource.matches("(users|employees|reports|timesheets).*");
            case MANAGER -> resource.matches("(team|timesheets|approvals).*");
            case EMPLOYEE -> resource.matches("(profile|timesheets|punch).*");
            case AUDITOR -> resource.matches("(reports|audit|logs).*");
        };
    }
    
    /**
     * Verifica se role pode gerenciar outros usuários
     */
    public boolean canManageUsers() {
        return this == ADMIN || this == HR;
    }
    
    /**
     * Verifica se role pode aprovar registros
     */
    public boolean canApprove() {
        return this == ADMIN || this == HR || this == MANAGER;
    }
    
    /**
     * Verifica se role tem acesso administrativo
     */
    public boolean isAdministrative() {
        return this == ADMIN || this == HR;
    }
}



