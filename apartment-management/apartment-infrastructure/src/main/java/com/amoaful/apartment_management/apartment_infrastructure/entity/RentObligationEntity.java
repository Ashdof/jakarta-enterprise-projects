package com.amoaful.apartment_management.apartment_infrastructure.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.Lease;
import com.amoaful.apartment_management.apartment_shared.enums.status.RentStatusType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "rent_obligation_table")
public class RentObligationEntity implements Identity {

	@NotNull(message = "Rent obligation identifier must not be null")
	@Column(name="id", nullable=false, updatable=false, unique=true)
	private UUID id;
	
	@NotNull(message = "Reference number for rent obligation must not be null and must be unique")
	@Column(name="reference_number", nullable=false, unique=true)
	private String referenceNumber;
	
	@NotNull(message = "Billing period for rent obligation must not be null")
	@Column(name="billing_period", nullable=false)
	private YearMonth billingPeriod;
	
	@NotNull(message = "Amount due for rent obligation must not be null")
	@Positive(message = "Amount due for rent obligation must be a positive value")
	@Column(name="amount_due", nullable=false)
	private BigDecimal amountDue;
	
	@NotNull(message = "Due date for rent obligation must not be null")
	@Column(name="due_date", nullable=false)
	private LocalDate dueDate;
	
	@NotNull(message = "Status type for rent obligation must not be null")
	@Enumerated(EnumType.STRING)
	@Column(name="lease_status", nullable=false)
	private RentStatusType rentStatus;
	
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
	@JoinColumn(name="lease_id", nullable=false)
	private Lease lease;
	
	@OneToMany(mappedBy = "obligation")
	public List<RentPaymentEntity> rentPaymentList = new ArrayList<>();

	public RentObligationEntity() {}
	
	/* ================== GETTERS ================== */

	public UUID getId() {
		return id;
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

	public Lease getLease() {
		return lease;
	}
	
	public List<RentPaymentEntity> getRentPaymentList() {
		if (ParseUtil.isNullOrBlank(rentPaymentList)) {
			rentPaymentList = new ArrayList<>();
		}
		return rentPaymentList;
	}
	
	/* ================== SETTERS ================== */

	public void setId(UUID id) {
		this.id = id;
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

	public void setLease(Lease lease) {
		this.lease = lease;
	}

	protected void setRentPaymentList(List<RentPaymentEntity> rentPaymentList) {
		this.rentPaymentList = rentPaymentList;
	}
	
	/* ================== COLLECTION MANAGEMENT ================== */

	public void addRentPayment(RentPaymentEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (rentPaymentList.contains(entity)) {
			return;
		}
		rentPaymentList.add(entity);
	}

	public void removeRentPayment(RentPaymentEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (!rentPaymentList.contains(entity)) {
			return;
		}
		rentPaymentList.remove(entity);
	}
}
