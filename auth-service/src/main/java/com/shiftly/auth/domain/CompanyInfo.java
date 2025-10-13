package com.shiftly.auth.domain;

import com.shiftly.shared.domain.ValueObject;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Value Object para informações da empresa
 */
@Embeddable
public class CompanyInfo implements ValueObject {
    
    @Size(max = 50, message = "Matrícula deve ter no máximo 50 caracteres")
    @Column(name = "employee_id", length = 50)
    private String employeeId;
    
    @Size(max = 100, message = "Departamento deve ter no máximo 100 caracteres")
    @Column(name = "department", length = 100)
    private String department;
    
    @Size(max = 100, message = "Cargo deve ter no máximo 100 caracteres")
    @Column(name = "position", length = 100)
    private String position;
    
    @Column(name = "hire_date")
    private LocalDate hireDate;
    
    @Column(name = "contract_type")
    private String contractType;
    
    @Column(name = "work_schedule")
    private String workSchedule;
    
    @Size(max = 100, message = "Supervisor deve ter no máximo 100 caracteres")
    @Column(name = "supervisor", length = 100)
    private String supervisor;
    
    @Size(max = 100, message = "Local de trabalho deve ter no máximo 100 caracteres")
    @Column(name = "work_location", length = 100)
    private String workLocation;
    
    @Column(name = "salary")
    private Double salary;
    
    @Column(name = "benefits")
    private String benefits;
    
    // Constructors
    protected CompanyInfo() {}
    
    public CompanyInfo(String employeeId, String department, String position, 
                      LocalDate hireDate, String contractType, String workSchedule,
                      String supervisor, String workLocation, Double salary, String benefits) {
        this.employeeId = employeeId;
        this.department = department;
        this.position = position;
        this.hireDate = hireDate;
        this.contractType = contractType;
        this.workSchedule = workSchedule;
        this.supervisor = supervisor;
        this.workLocation = workLocation;
        this.salary = salary;
        this.benefits = benefits;
    }
    
    // Getters and Setters
    public String getEmployeeId() {
        return employeeId;
    }
    
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getPosition() {
        return position;
    }
    
    public void setPosition(String position) {
        this.position = position;
    }
    
    public LocalDate getHireDate() {
        return hireDate;
    }
    
    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }
    
    public String getContractType() {
        return contractType;
    }
    
    public void setContractType(String contractType) {
        this.contractType = contractType;
    }
    
    public String getWorkSchedule() {
        return workSchedule;
    }
    
    public void setWorkSchedule(String workSchedule) {
        this.workSchedule = workSchedule;
    }
    
    public String getSupervisor() {
        return supervisor;
    }
    
    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor;
    }
    
    public String getWorkLocation() {
        return workLocation;
    }
    
    public void setWorkLocation(String workLocation) {
        this.workLocation = workLocation;
    }
    
    public Double getSalary() {
        return salary;
    }
    
    public void setSalary(Double salary) {
        this.salary = salary;
    }
    
    public String getBenefits() {
        return benefits;
    }
    
    public void setBenefits(String benefits) {
        this.benefits = benefits;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CompanyInfo that = (CompanyInfo) obj;
        return java.util.Objects.equals(employeeId, that.employeeId) &&
               java.util.Objects.equals(department, that.department) &&
               java.util.Objects.equals(position, that.position) &&
               java.util.Objects.equals(hireDate, that.hireDate) &&
               java.util.Objects.equals(contractType, that.contractType) &&
               java.util.Objects.equals(workSchedule, that.workSchedule) &&
               java.util.Objects.equals(supervisor, that.supervisor) &&
               java.util.Objects.equals(workLocation, that.workLocation) &&
               java.util.Objects.equals(salary, that.salary) &&
               java.util.Objects.equals(benefits, that.benefits);
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(employeeId, department, position, hireDate, 
                contractType, workSchedule, supervisor, workLocation, salary, benefits);
    }
    
    @Override
    public String toString() {
        return String.format("CompanyInfo{employeeId='%s', department='%s', position='%s'}", 
                employeeId, department, position);
    }
}



