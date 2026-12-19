package com.amoaful.apartment_management.apartment_domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.Objects;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.status.RentStatusType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;

/**
 * Rent Obligation Class in Domain Context
 * 
 * @author Emmanuel Enchill
 */
public class RentObligation implements Identity {

	private UUID id;
	private Lease lease;
	private String referenceNumber;
	private YearMonth billingPeriod;
	private BigDecimal amountDue;
	private LocalDate dueDate;
	private RentStatusType rentStatus;
	private boolean active;
	private UUID createdBy;
	private LocalDateTime createdAt;
	private UUID updatedBy;
	private LocalDateTime updatedAt;
	
	public RentObligation() {}
	
	/* ================== GETTERS ================== */

	public UUID getId() {
		return id;
	}

	public Lease getLease() {
		return lease;
	}

	public String getReferenceNumber() {
		return referenceNumber;
	}

	public YearMonth getBillingPeriod() {
		return billingPeriod;
	}

	public BigDecimal getAmountDue() {
		return amountDue;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public RentStatusType getRentStatus() {
		return rentStatus;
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
	
	/* ================== GETTERS ================== */

	public void setId(UUID id) {
		this.id = id;
	}

	public void setLease(Lease lease) {
		this.lease = lease;
	}

	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	public void setBillingPeriod(YearMonth billingPeriod) {
		this.billingPeriod = billingPeriod;
	}

	public void setAmountDue(BigDecimal amountDue) {
		this.amountDue = amountDue;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public void setRentStatus(RentStatusType rentStatus) {
		this.rentStatus = rentStatus;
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
        if (!(o instanceof RentObligation that)) return false;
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
        return "\n[RentObligation]\n" +
                "Reference number: " + this.referenceNumber + "\n" +
                "Lease: " + this.lease.getLeaseNumber() + "\n" +
                "Billing period: " + this.billingPeriod + "\n" +
                "Amount due: " + this.amountDue + "\n" +
                "Due date: " + this.dueDate + "\n" +
                "Status: " + this.rentStatus.getLabel() + "\n" +
                "Created at: " + this.createdAt;
    }

	/* ================== BUILDER ================== */
    
    private RentObligation(RentObligationBuilder builder) {
    	this.id = builder.id != null ? builder.id : UUID.randomUUID();
    	this.referenceNumber = builder.referenceNumber;
    	this.lease = builder.lease;
    	this.billingPeriod = builder.billingPeriod;
    	this.amountDue = builder.amountDue;
    	this.dueDate = builder.dueDate;
    	this.rentStatus = builder.rentStatus;
    	this.active = builder.active;
    	this.createdBy = builder.createdBy;
    	this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
    	this.updatedBy = builder.updatedBy;
    	this.updatedAt = builder.updatedAt != null ? builder.updatedAt : LocalDateTime.now();
    }
    
    public static RentObligationBuilder builder(String referenceNumber, Lease lease, YearMonth billingPeriod, BigDecimal amountDue, LocalDate dueDate, 
			RentStatusType rentStatus) {
    	return new RentObligationBuilder(referenceNumber, lease, billingPeriod, amountDue, dueDate, rentStatus);
    }

    public static class RentObligationBuilder {
    	
    	// Required fields
    	private final Lease lease;
    	private final String referenceNumber;
    	private final YearMonth billingPeriod;
    	private final BigDecimal amountDue;
    	private final LocalDate dueDate;
    	private final RentStatusType rentStatus;
    	
    	// Optional fields
    	private UUID id;
    	private boolean active;
    	private UUID createdBy;
    	private LocalDateTime createdAt;
    	private UUID updatedBy;
    	private LocalDateTime updatedAt;
    	
    	public RentObligationBuilder(String referenceNumber, Lease lease, YearMonth billingPeriod, BigDecimal amountDue, LocalDate dueDate, 
    			RentStatusType rentStatus) {
    		this.referenceNumber = Objects.requireNonNull(referenceNumber, "Reference number for rent obligation must not be null");
    		this.lease = Objects.requireNonNull(lease, "Lease of rent obligation must not be null");
    		this.billingPeriod = Objects.requireNonNull(billingPeriod, "Billing period for rent obligation must not be null");
    		this.amountDue = Objects.requireNonNull(amountDue, "Amount due for rent obligation must not be null");
    		this.dueDate = Objects.requireNonNull(dueDate, "Due date for rent obligation must not be null");
    		this.rentStatus = Objects.requireNonNull(rentStatus, "Status for rent obligation must not be null");
    	}
    	
    	/* ========== OPTIONAL PROPERTIES ========== */

    	public RentObligationBuilder id(UUID id) {
    		this.id = id;
    		return this;
    	}

    	public RentObligationBuilder active(boolean active) {
    		this.active = active;
    		return this;
    	}

    	public RentObligationBuilder createdBy(UUID createdBy) {
    		this.createdBy = createdBy;
    		return this;
    	}

    	public RentObligationBuilder createdAt(LocalDateTime createdAt) {
    		this.createdAt = createdAt;
    		return this;
    	}

    	public RentObligationBuilder updatedBy(UUID updatedBy) {
    		this.updatedBy = updatedBy;
    		return this;
    	}

    	public RentObligationBuilder updatedAt(LocalDateTime updatedAt) {
    		this.updatedAt = updatedAt;
    		return this;
    	}
    	
    	public RentObligation build() {
    		return new RentObligation(this);
    	}
    }
}
