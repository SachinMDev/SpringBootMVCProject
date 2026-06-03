package com.programming.webmvc.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Department title is mandatory")
    @Column(nullable = false)
    private String title;

    @NotNull(message = "isActive must be specified")
    @Column(name = "is_active")
    private Boolean isActive = true;

    @PastOrPresent(message = "createdAt cannot be in the future")
    @Column(name = "created_at", updatable = false)
    private Date createdAt;

    @AssertTrue(message = "Department must comply with company policies")
    @Transient
    private boolean policyCompliant = true;

    @AssertFalse(message = "Department cannot be marked as deleted")
    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 10, message = "Rating must be at most 10")
    private Integer rating;

    @DecimalMin(value = "0.0", inclusive = true, message = "Budget % cannot be negative")
    @DecimalMax(value = "100.0", inclusive = true, message = "Budget % cannot exceed 100")
    @Column(name = "budget_percentage")
    private Double budgetPercentage;

    @Negative(message = "Debt amount must be negative")
    private Double debtAmount;

    @NegativeOrZero(message = "Discount must be zero or negative")
    private Double discount;

    @Positive(message = "Department version must be positive")
    private Integer version;

    @PositiveOrZero(message = "Sub-department count cannot be negative")
    @Column(name = "sub_dept_count")
    private Integer subDepartmentCount;

    @Size(min = 4, max = 10, message = "Department code must be 4-10 characters")
    private String departmentCode;

    @Digits(integer = 5, fraction = 2, message = "Invalid numeric format for floor area")
    @Column(name = "floor_area")
    private BigDecimal floorArea;

    @Past(message = "Establishment date must be in the past")
    @Column(name = "established_date")
    private LocalDate establishedDate;

    @Future(message = "Certification expiry date must be in the future")
    @Column(name = "cert_expiry_date")
    private LocalDate certificationExpiryDate;

    @FutureOrPresent(message = "Next audit date cannot be in the past")
    @Column(name = "next_audit_date")
    private LocalDate nextAuditDate;

    @Pattern(regexp = "^DEPT-[A-Z]{3}$", message = "Department ID must follow pattern DEPT-XXX")
    @Column(name = "dept_external_id")
    private String externalId;

    @Email(message = "Invalid email format")
    private String contactEmail;

    @NotEmpty(message = "At least one tag is required")
    @ElementCollection
    private List<String> tags;

    @Length(min = 5, max = 100, message = "Address must be between 5 and 100 characters")
    private String address;

    @Range(min = 18, max = 500, message = "Employee count must be between 18 and 500")
    @Column(name = "employee_count")
    private Integer employeeCount;

    @CreditCardNumber(message = "Invalid credit card number")
    private String companyCreditCard;

    @URL(message = "Invalid URL format")
    private String website;

    @Null(message = "Temporary token must be null for new department")
    @Transient
    private String temporaryToken;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isPolicyCompliant() {
        return policyCompliant;
    }

    public void setPolicyCompliant(boolean policyCompliant) {
        this.policyCompliant = policyCompliant;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public Double getBudgetPercentage() {
        return budgetPercentage;
    }

    public void setBudgetPercentage(Double budgetPercentage) {
        this.budgetPercentage = budgetPercentage;
    }

    public Double getDebtAmount() {
        return debtAmount;
    }

    public void setDebtAmount(Double debtAmount) {
        this.debtAmount = debtAmount;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public Integer getSubDepartmentCount() {
        return subDepartmentCount;
    }

    public void setSubDepartmentCount(Integer subDepartmentCount) {
        this.subDepartmentCount = subDepartmentCount;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public BigDecimal  getFloorArea() {
        return floorArea;
    }

    public void setFloorArea(BigDecimal floorArea) {
        this.floorArea = floorArea;
    }

    public LocalDate getEstablishedDate() {
        return establishedDate;
    }

    public void setEstablishedDate(LocalDate establishedDate) {
        this.establishedDate = establishedDate;
    }

    public LocalDate getCertificationExpiryDate() {
        return certificationExpiryDate;
    }

    public void setCertificationExpiryDate(LocalDate certificationExpiryDate) {
        this.certificationExpiryDate = certificationExpiryDate;
    }

    public LocalDate getNextAuditDate() {
        return nextAuditDate;
    }

    public void setNextAuditDate(LocalDate nextAuditDate) {
        this.nextAuditDate = nextAuditDate;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getEmployeeCount() {
        return employeeCount;
    }

    public void setEmployeeCount(Integer employeeCount) {
        this.employeeCount = employeeCount;
    }

    public String getCompanyCreditCard() {
        return companyCreditCard;
    }

    public void setCompanyCreditCard(String companyCreditCard) {
        this.companyCreditCard = companyCreditCard;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getTemporaryToken() {
        return temporaryToken;
    }

    public void setTemporaryToken(String temporaryToken) {
        this.temporaryToken = temporaryToken;
    }
}