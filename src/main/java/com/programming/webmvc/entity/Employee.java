package com.programming.webmvc.entity;

import com.programming.webmvc.custom.PrimeNumber;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Employee name is required")
    private String name;

    @Email(message = "Invalid email")
    @Column(unique = true)
    private String email;

    @Positive(message = "Salary must be positive")
    private Double salary;

    @Digits(integer = 8, fraction = 2, message = "Salary format invalid")
    private BigDecimal preciseSalary;

    @Past(message = "Birth date must be in the past")
    @Column(name = "birth_date")
    private LocalDate birthDate;

    @PastOrPresent(message = "Last login cannot be in the future")
    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Future(message = "Contract end date must be in the future")
    @Column(name = "contract_end_date")
    private LocalDate contractEndDate;

    @FutureOrPresent(message = "Review date cannot be in the past")
    @Column(name = "next_review_date")
    private LocalDate nextReviewDate;

    @AssertTrue(message = "Terms must be accepted")
    @Column(name = "terms_accepted")
    private boolean termsAccepted = false;

    @AssertFalse(message = "Employee cannot be inactive")
    @Column(name = "is_inactive")
    private boolean inactive = false;

    @Negative(message = "Overdraft must be negative")
    private Double overdraft;

    @NegativeOrZero(message = "Tax adjustment must be zero or negative")
    @Column(name = "tax_adjustment")
    private Double taxAdjustment;

    @PositiveOrZero(message = "Leave balance cannot be negative")
    @Column(name = "leave_balance")
    private Integer leaveBalance;

    @Size(min = 8, max = 20, message = "Password must be 8-20 characters")
    private String password;

    @Pattern(regexp = "^EMP[0-9]{3}$", message = "Employee code must be EMP followed by 3 digits")
    @Column(unique = true)
    private String employeeCode;

    @NotEmpty(message = "At least one role is required")
    @ElementCollection
    private List<String> roles;

    @NotBlank(message = "Emergency contact name is required")
    private String emergencyContactName;

    @Length(min = 10, max = 15, message = "Invalid contact number length")
    private String emergencyContactNumber;

    @Range(min = 18, max = 70, message = "Age must be between 18 and 70")
    private Integer age;

    @CreditCardNumber(message = "Invalid credit card number")
    private String creditCardNumber;

    @URL(message = "Invalid personal website URL")
    private String personalWebsite;

    @Null(message = "Activation code must be null for persisted employee")
    @Transient
    private String activationCode;

    @DecimalMin(value = "0.0", inclusive = true, message = "Score cannot be negative")
    @DecimalMax(value = "5.0", inclusive = true, message = "Score cannot exceed 5.0")
    private Double performanceScore;

    @PrimeNumber
    private Integer primeId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public BigDecimal getPreciseSalary() {
        return preciseSalary;
    }

    public void setPreciseSalary(BigDecimal preciseSalary) {
        this.preciseSalary = preciseSalary;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }

    public LocalDate getContractEndDate() {
        return contractEndDate;
    }

    public void setContractEndDate(LocalDate contractEndDate) {
        this.contractEndDate = contractEndDate;
    }

    public LocalDate getNextReviewDate() {
        return nextReviewDate;
    }

    public void setNextReviewDate(LocalDate nextReviewDate) {
        this.nextReviewDate = nextReviewDate;
    }

    public boolean isTermsAccepted() {
        return termsAccepted;
    }

    public void setTermsAccepted(boolean termsAccepted) {
        this.termsAccepted = termsAccepted;
    }

    public boolean isInactive() {
        return inactive;
    }

    public void setInactive(boolean inactive) {
        this.inactive = inactive;
    }

    public Double getOverdraft() {
        return overdraft;
    }

    public void setOverdraft(Double overdraft) {
        this.overdraft = overdraft;
    }

    public Double getTaxAdjustment() {
        return taxAdjustment;
    }

    public void setTaxAdjustment(Double taxAdjustment) {
        this.taxAdjustment = taxAdjustment;
    }

    public Integer getLeaveBalance() {
        return leaveBalance;
    }

    public void setLeaveBalance(Integer leaveBalance) {
        this.leaveBalance = leaveBalance;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public String getEmergencyContactName() {
        return emergencyContactName;
    }

    public void setEmergencyContactName(String emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }

    public String getEmergencyContactNumber() {
        return emergencyContactNumber;
    }

    public void setEmergencyContactNumber(String emergencyContactNumber) {
        this.emergencyContactNumber = emergencyContactNumber;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getCreditCardNumber() {
        return creditCardNumber;
    }

    public void setCreditCardNumber(String creditCardNumber) {
        this.creditCardNumber = creditCardNumber;
    }

    public String getPersonalWebsite() {
        return personalWebsite;
    }

    public void setPersonalWebsite(String personalWebsite) {
        this.personalWebsite = personalWebsite;
    }

    public String getActivationCode() {
        return activationCode;
    }

    public void setActivationCode(String activationCode) {
        this.activationCode = activationCode;
    }

    public Double getPerformanceScore() {
        return performanceScore;
    }

    public void setPerformanceScore(Double performanceScore) {
        this.performanceScore = performanceScore;
    }

    public Integer getPrimeId() {
        return primeId;
    }

    public void setPrimeId(Integer primeId) {
        this.primeId = primeId;
    }
}