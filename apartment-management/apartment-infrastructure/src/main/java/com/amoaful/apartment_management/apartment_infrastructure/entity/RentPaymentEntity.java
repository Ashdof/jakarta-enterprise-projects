package com.amoaful.apartment_management.apartment_infrastructure.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.RentObligation;
import com.amoaful.apartment_management.apartment_shared.enums.other.PaymentMethodType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Entity to Model a Rent Obligation in Persistence Context 
 * 
 * @author Emmanuel Enchill
 */
@Entity
@Table(name = "rent_payment_table")
public class RentPaymentEntity implements Identity {

	@NotNull(message = "Rent payment identifier must not be null")
	@Column(name="id", nullable=false, updatable=false, unique=true)
	private UUID id;
	
	@NotNull(message = "Reference for rent payment must not be null")
	@Column(name="last_name", nullable=false)
	private String reference;
	
	@NotNull(message = "Amount paid for rent payment must not be null")
	@Positive(message = "Amount paid for rent payment must be a positive value")
	@Column(name="amount_paid", nullable=false)
	private BigDecimal amountPaid;
	
	@NotNull(message = "Date paid for rent payment must not be null")
	@Column(name="date_paid", nullable=false)
	private LocalDate datePaid;
	
	@NotNull(message = "Payment method type for rent payment must not be null")
	@Enumerated(EnumType.STRING)
	@Column(name="payment_method", nullable=false)
	private PaymentMethodType paymentMethod;

	@NotNull(message = "Notes for rent payment must not be null")
	@Column(name="notes", nullable=false, columnDefinition = "TEXT")
	private String notes;
	
	@Column(name="is_active", nullable=false)
	private boolean active;
	
	@Column(name="created_by")
	private UUID createdBy;
	
	@Column(name="created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;
	
	@Column(name="updated_by")
	private UUID updatedBy;
	
	@Column(name="updated_at", nullable = false)
	private LocalDateTime updatedAt;
	
	@Version
	@Column(name = "version", nullable = false)
	private Long version;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "rent_obligation_id", nullable = false)
	private RentObligation obligation;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_account_id", nullable = false)
	private UserAccountEntity recordedBy;
	
	public RentPaymentEntity() {}
	
	/* ================== GETTERS ================== */

	public UUID getId() {
		return id;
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

	public RentObligation getObligation() {
		return obligation;
	}

	public UserAccountEntity getRecordedBy() {
		return recordedBy;
	}
	
	/* ================== SETTERS ================== */

	public void setId(UUID id) {
		this.id = id;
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

	public void setObligation(RentObligation obligation) {
		this.obligation = obligation;
	}

	public void setRecordedBy(UserAccountEntity recordedBy) {
		this.recordedBy = recordedBy;
	}
	
}
