package com.shiftly.auth.domain;

import com.shiftly.shared.domain.ValueObject;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Value Object para informações pessoais
 * Implementa padrão DDD para dados pessoais
 */
@Embeddable
public class PersonalInfo implements ValueObject {
    
    @Size(max = 20, message = "Telefone deve ter no máximo 20 caracteres")
    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Telefone deve ser válido")
    @Column(name = "phone", length = 20)
    private String phone;
    
    @Size(max = 20, message = "Celular deve ter no máximo 20 caracteres")
    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Celular deve ser válido")
    @Column(name = "mobile", length = 20)
    private String mobile;
    
    @Size(max = 100, message = "Endereço deve ter no máximo 100 caracteres")
    @Column(name = "address", length = 100)
    private String address;
    
    @Size(max = 50, message = "Cidade deve ter no máximo 50 caracteres")
    @Column(name = "city", length = 50)
    private String city;
    
    @Size(max = 2, message = "Estado deve ter 2 caracteres")
    @Column(name = "state", length = 2)
    private String state;
    
    @Size(max = 10, message = "CEP deve ter no máximo 10 caracteres")
    @Pattern(regexp = "^\\d{5}-?\\d{3}$", message = "CEP deve ser válido")
    @Column(name = "zip_code", length = 10)
    private String zipCode;
    
    @Size(max = 50, message = "País deve ter no máximo 50 caracteres")
    @Column(name = "country", length = 50)
    private String country;
    
    @Size(max = 100, message = "Nome da mãe deve ter no máximo 100 caracteres")
    @Column(name = "mother_name", length = 100)
    private String motherName;
    
    @Size(max = 100, message = "Nome do pai deve ter no máximo 100 caracteres")
    @Column(name = "father_name", length = 100)
    private String fatherName;
    
    // Constructors
    protected PersonalInfo() {}
    
    public PersonalInfo(String phone, String mobile, String address, String city, 
                       String state, String zipCode, String country, 
                       String motherName, String fatherName) {
        this.phone = phone;
        this.mobile = mobile;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.country = country;
        this.motherName = motherName;
        this.fatherName = fatherName;
    }
    
    // Getters and Setters
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getMobile() {
        return mobile;
    }
    
    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    public String getZipCode() {
        return zipCode;
    }
    
    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public String getMotherName() {
        return motherName;
    }
    
    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }
    
    public String getFatherName() {
        return fatherName;
    }
    
    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PersonalInfo that = (PersonalInfo) obj;
        return java.util.Objects.equals(phone, that.phone) &&
               java.util.Objects.equals(mobile, that.mobile) &&
               java.util.Objects.equals(address, that.address) &&
               java.util.Objects.equals(city, that.city) &&
               java.util.Objects.equals(state, that.state) &&
               java.util.Objects.equals(zipCode, that.zipCode) &&
               java.util.Objects.equals(country, that.country) &&
               java.util.Objects.equals(motherName, that.motherName) &&
               java.util.Objects.equals(fatherName, that.fatherName);
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(phone, mobile, address, city, state, zipCode, country, motherName, fatherName);
    }
    
    @Override
    public String toString() {
        return String.format("PersonalInfo{phone='%s', mobile='%s', city='%s', state='%s'}", 
                phone, mobile, city, state);
    }
}



