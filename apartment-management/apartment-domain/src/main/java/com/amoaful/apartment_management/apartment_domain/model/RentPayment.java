package com.amoaful.apartment_management.apartment_domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.other.PaymentMethodType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;

/**
 * Rent Payment Class in Domain Context
 * 
 * @author Emmanuel Enchill
 */
public class RentPayment implements Identity {

	private UUID id;
	private RentObligation obligation;
	private String reference;
	private BigDecimal amountPaid;
	private LocalDate datePaid;
	private PaymentMethodType paymentMethod;
	private UserAccount recordedBy;
	private String notes;
	private boolean active;
	private UUID createdBy;
	private LocalDateTime createdAt;
	private UUID updatedBy;
	private LocalDateTime updatedAt;
	
	public RentPayment() {}
	
	/* ================== GETTERS ================== */

	public UUID getId() {
		return id;
	}

	public RentObligation getObligation() {
		return obligation;
	}

	public String getReference() {
		return reference;
	}

	public BigDecimal getAmountPaid() {
		return amountPaid;
	}

	public LocalDate getDatePaid() {
		return datePaid;
	}

	public PaymentMethodType getPaymentMethod() {
		return paymentMethod;
	}

	public UserAccount getRecordedBy() {
		return recordedBy;
	}

	public String getNotes() {
		return notes;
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

	public void setObligation(RentObligation obligation) {
		this.obligation = obligation;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public void setAmountPaid(BigDecimal amountPaid) {
		this.amountPaid = amountPaid;
	}

	public void setDatePaid(LocalDate datePaid) {
		this.datePaid = datePaid;
	}

	public void setPaymentMethod(PaymentMethodType paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public void setRecordedBy(UserAccount recordedBy) {
		this.recordedBy = recordedBy;
	}

	public void setNotes(String notes) {
		this.notes = notes;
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
        if (!(o instanceof RentPayment that)) return false;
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
        return "\n[RentPayment]\n" +
                "Reference: " + this.reference + "\n" +
                "Rent obligation: " + this.obligation.getReferenceNumber() + "\n" +
                "Amount paid: " + this.amountPaid + "\n" +
                "Date paid: " + this.datePaid + "\n" +
                "Recorded by: " + this.recordedBy + "\n" +
                "Created at: " + this.createdAt;
    }

	/* ================== BUILDER ================== */
    
    private RentPayment(RentPaymentBuilder builder) {
    	this.id = builder.id != null ? builder.id : UUID.randomUUID();
    	this.obligation = builder.obligation;
    	this.reference = builder.reference;
    	this.amountPaid = builder.amountPaid;
    	this.datePaid = builder.datePaid;
    	this.paymentMethod = builder.paymentMethod;
    	this.recordedBy = builder.recordedBy;
    	this.notes = builder.notes;
    	this.active = builder.active;
    	this.createdBy = builder.createdBy;
    	this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
    	this.updatedBy = builder.updatedBy;
    	this.updatedAt = builder.updatedAt != null ? builder.updatedAt : LocalDateTime.now();
    }
    
    public static RentPaymentBuilder builder(RentObligation obligation, String reference, BigDecimal amountPaid, LocalDate datePaid, 
			PaymentMethodType paymentMethod, UserAccount recordedBy, String notes) {
    	return new RentPaymentBuilder(obligation, reference, amountPaid, datePaid, paymentMethod, recordedBy, notes);
    }

    public static class RentPaymentBuilder {

    	// Required fields
    	private final RentObligation obligation;
    	private final String reference;
    	private final BigDecimal amountPaid;
    	private final LocalDate datePaid;
    	private final PaymentMethodType paymentMethod;
    	private final UserAccount recordedBy;
    	private final String notes;
    	
    	// Optional fields
    	private UUID id;
    	private boolean active;
    	private UUID createdBy;
    	private LocalDateTime createdAt;
    	private UUID updatedBy;
    	private LocalDateTime updatedAt;
    	
    	public RentPaymentBuilder(RentObligation obligation, String reference, BigDecimal amountPaid, LocalDate datePaid, 
    			PaymentMethodType paymentMethod, UserAccount recordedBy, String notes) {
    		this.obligation = Objects.requireNonNull(obligation, "Rent obligation for rent payment must not be null");
    		this.reference = Objects.requireNonNull(reference, "Rent payment reference must not be null");
    		this.amountPaid = Objects.requireNonNull(amountPaid, "Rent amount paid must not be null");
    		this.datePaid = Objects.requireNonNull(datePaid, "Rent date of payment must not be null");
    		this.paymentMethod = Objects.requireNonNull(paymentMethod, "Rent payment method must not be null");
    		this.recordedBy = Objects.requireNonNull(recordedBy, "Recorder for rent payment must not be null");
    		this.notes = Objects.requireNonNull(notes, "Rent payment notes must not be null");
    	}
    	
    	/* ========== OPTIONAL PROPERTIES ========== */

    	public RentPaymentBuilder id(UUID id) {
    		this.id = id;
    		return this;
    	}

    	public RentPaymentBuilder active(boolean active) {
    		this.active = active;
    		return this;
    	}

    	public RentPaymentBuilder createdBy(UUID createdBy) {
    		this.createdBy = createdBy;
    		return this;
    	}

    	public RentPaymentBuilder createdAt(LocalDateTime createdAt) {
    		this.createdAt = createdAt;
    		return this;
    	}

    	public RentPaymentBuilder updatedBy(UUID updatedBy) {
    		this.updatedBy = updatedBy;
    		return this;
    	}

    	public RentPaymentBuilder updatedAt(LocalDateTime updatedAt) {
    		this.updatedAt = updatedAt;
    		return this;
    	}
    	
    	public RentPayment build() {
        	return new RentPayment(this);
        }
    }
}
