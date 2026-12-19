package com.amoaful.apartment_management.apartment_domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.status.LeaseStatusType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * Lease Class in Domain Context
 * 
 * @author Emmanuel Enchill
 */
public class Lease implements Identity {

	private UUID id;
	private Tenant tenant;
	private ApartmentUnit apartmentUnit;
	private String leaseNumber;
	private LocalDate startDate;
	private LocalDate endDate;
	private BigDecimal monthlyRent;
	private BigDecimal securityDeposit;
	private Integer paymentDueDay;
	private LeaseStatusType leaseStatus;
	private LocalDate terminationDate;
	private String terminationReason;
	private boolean active;
	private UUID createdBy;
	private LocalDateTime createdAt;
	private UUID updatedBy;
	private LocalDateTime updatedAt;
	
	public Lease() {}
	
	/* ================== GETTERS ================== */

	public UUID getId() {
		return id;
	}

	public Tenant getTenant() {
		return tenant;
	}

	public ApartmentUnit getApartmentUnit() {
		return apartmentUnit;
	}

	public String getLeaseNumber() {
		return leaseNumber;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public BigDecimal getMonthlyRent() {
		return monthlyRent;
	}

	public BigDecimal getSecurityDeposit() {
		return securityDeposit;
	}

	public Integer getPaymentDueDay() {
		return paymentDueDay;
	}

	public LeaseStatusType getLeaseStatus() {
		return leaseStatus;
	}
	
	public LocalDate getTerminationDate() {
		return terminationDate;
	}
	
	public String getTerminationReason() {
		return terminationReason;
	}

	public boolean isActive() {
		return active;
	}

	public UUID getCreatedBy() {
		return createdBy;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public UUID getUpdatedBy() {
		return updatedBy;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	
	/* ================== SETTERS ================== */

	public void setId(UUID id) {
		this.id = id;
	}

	public void setTenant(Tenant tenant) {
		this.tenant = tenant;
	}

	public void setApartmentUnit(ApartmentUnit apartmentUnit) {
		this.apartmentUnit = apartmentUnit;
	}

	public void setLeaseNumber(String leaseNumber) {
		this.leaseNumber = leaseNumber;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public void setMonthlyRent(BigDecimal monthlyRent) {
		this.monthlyRent = monthlyRent;
	}

	public void setSecurityDeposit(BigDecimal securityDeposit) {
		this.securityDeposit = securityDeposit;
	}

	public void setPaymentDueDay(Integer paymentDueDay) {
		this.paymentDueDay = paymentDueDay;
	}

	public void setLeaseStatus(LeaseStatusType leaseStatus) {
		this.leaseStatus = leaseStatus;
	}
	
	public void setTerminationDate(LocalDate terminationDate) {
		this.terminationDate = terminationDate;
	}
	
	public void setTerminationReason(String terminationReason) {
		this.terminationReason = terminationReason;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public void setCreatedBy(UUID createdBy) {
		this.createdBy = createdBy;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedBy(UUID updatedBy) {
		this.updatedBy = updatedBy;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	/* ================== AUXILIARY METHODS ================== */

	@Override
    public boolean equals(Object o) {
        if (!(o instanceof Lease that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return this.describe();
    }

    public String describe() {
        return "\n[Lease]\n" +
                "Tenant: " + this.tenant.getFullname() + "\n" +
                "Apartment unit: " + this.apartmentUnit.getUnitNumber() + "\n" +
                "Lease number: " + this.leaseNumber + "\n" +
                "Start date: " + this.startDate + "\n" +
                "End date: " + this.endDate + "\n" +
                "Status: " + this.leaseStatus.getLabel() + "\n" +
                "Date terminated: " + (this.terminationDate == null ? "N/A" : this.terminationDate) + "\n" +
                "Termination reason: " + (ParseUtil.isNullOrBlank(this.terminationReason) ? "N/A" : this.terminationReason) + "\n" +
                "Created at: " + this.createdAt;
    }

	/* ================== BUILDER ================== */
    
    private Lease(LeaseBuilder builder) {
    	this.id = builder.id != null ? builder.id : UUID.randomUUID();
    	this.tenant = builder.tenant;
    	this.apartmentUnit = builder.apartmentUnit;
    	this.leaseNumber = builder.leaseNumber;
    	this.startDate = builder.startDate;
    	this.endDate = builder.endDate;
    	this.monthlyRent = builder.monthlyRent;
    	this.securityDeposit = builder.securityDeposit;
    	this.paymentDueDay = builder.paymentDueDay;
    	this.leaseStatus = builder.leaseStatus;
    	this.terminationDate = builder.terminationDate;
    	this.terminationReason = builder.terminationReason;
    	this.active = builder.active;
    	this.createdBy = builder.createdBy;
    	this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
    	this.updatedBy = builder.updatedBy;
    	this.updatedAt = builder.updatedAt != null ? builder.updatedAt : LocalDateTime.now();
    }
    
    public static LeaseBuilder builder(Tenant tenant, ApartmentUnit apartmentUnit, String leaseNumber, LocalDate startDate, LocalDate endDate, 
			BigDecimal monthlyRent, BigDecimal securityDeposit, Integer paymentDueDay, LeaseStatusType leaseStatus) {
    	return new LeaseBuilder(tenant, apartmentUnit, leaseNumber, startDate, endDate, monthlyRent, securityDeposit, paymentDueDay, 
    			leaseStatus);
    }
    
    public static class LeaseBuilder {
    	
    	// Required fields
    	private final Tenant tenant;
    	private final ApartmentUnit apartmentUnit;
    	private final String leaseNumber;
    	private final LocalDate startDate;
    	private final LocalDate endDate;
    	private final BigDecimal monthlyRent;
    	private final BigDecimal securityDeposit;
    	private final Integer paymentDueDay;
    	private final LeaseStatusType leaseStatus;
    	
    	// Optional fields
    	private UUID id;
    	private LocalDate terminationDate;
    	private String terminationReason;
    	private boolean active;
    	private UUID createdBy;
    	private LocalDateTime createdAt;
    	private UUID updatedBy;
    	private LocalDateTime updatedAt;
    	
    	public LeaseBuilder(Tenant tenant, ApartmentUnit apartmentUnit, String leaseNumber, LocalDate startDate, LocalDate endDate, 
    			BigDecimal monthlyRent, BigDecimal securityDeposit, Integer paymentDueDay, LeaseStatusType leaseStatus) {
    		this.tenant = Objects.requireNonNull(tenant, "Tenant of lease must not be null");
    		this.apartmentUnit = Objects.requireNonNull(apartmentUnit, "Apartment unit in lease must not be null");
    		this.leaseNumber = Objects.requireNonNull(leaseNumber, "Lease number must not be null");
    		this.startDate = Objects.requireNonNull(startDate, "Lease start date must not be null");
    		this.endDate = Objects.requireNonNull(endDate, "Lease end date must not be null");
    		this.monthlyRent = Objects.requireNonNull(monthlyRent, "Lease monthly rent must not be null");
    		this.securityDeposit = Objects.requireNonNull(securityDeposit, "Lease security deposit must not be null");
    		this.paymentDueDay = Objects.requireNonNull(paymentDueDay, "Lease payment due day must not be null");
    		this.leaseStatus = Objects.requireNonNull(leaseStatus, "Lease status must not be null");
    	}
    	
    	/* ========== OPTIONAL PROPERTIES ========== */
    	
    	public LeaseBuilder terminationDate(LocalDate terminationDate) {
    		this.terminationDate = terminationDate;
    		return this;
    	}
    	
    	public LeaseBuilder terminationReason(String terminationReason) {
    		this.terminationReason = terminationReason;
    		return this;
    	}

    	public LeaseBuilder id(UUID id) {
    		this.id = id;
    		return this;
    	}

    	public LeaseBuilder active(boolean active) {
    		this.active = active;
    		return this;
    	}

    	public LeaseBuilder createdBy(UUID createdBy) {
    		this.createdBy = createdBy;
    		return this;
    	}

    	public LeaseBuilder createdAt(LocalDateTime createdAt) {
    		this.createdAt = createdAt;
    		return this;
    	}

    	public LeaseBuilder updatedBy(UUID updatedBy) {
    		this.updatedBy = updatedBy;
    		return this;
    	}

    	public LeaseBuilder updatedAt(LocalDateTime updatedAt) {
    		this.updatedAt = updatedAt;
    		return this;
    	}
    	
    	public Lease build() {
    		return new Lease(this);
    	}
    }
}
