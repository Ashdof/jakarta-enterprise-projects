package com.amoaful.apartment_management.apartment_infrastructure.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.ApartmentUnit;
import com.amoaful.apartment_management.apartment_domain.model.Tenant;
import com.amoaful.apartment_management.apartment_shared.enums.status.LeaseStatusType;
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
 * Entity to Model a Lease in Persistence Context 
 * 
 * @author Emmanuel Enchill
 */
@Entity
@Table(name = "lease_table")
public class LeaseEntity implements Identity {

	@NotNull(message = "Lease identifier must not be null")
	@Column(name="id", nullable=false, updatable=false, unique=true)
	private UUID id;
	
	@NotNull(message = "Lease number must not be null and must be unique")
	@Column(name="number", nullable=false, unique=true)
	private String leaseNumber;
	
	@NotNull(message = "Lease start date must not be null")
	@Column(name="start_date", nullable=false)
	private LocalDate startDate;
	
	@NotNull(message = "Lease end date must not be null")
	@Column(name="end_date", nullable=false)
	private LocalDate endDate;
	
	@NotNull(message = "Lease monthly rent must not be null")
	@Positive(message = "Lease monthly rent must be a positive value")
	@Column(name="monthly_rent", nullable=false)
	private BigDecimal monthlyRent;
	
	@NotNull(message = "Lease security deposit must not be null")
	@Positive(message = "Lease security deposit must be a positive value")
	@Column(name="security_deposit", nullable=false)
	private BigDecimal securityDeposit;

	@NotNull(message = "Lease payment due-day must not be null")
	@Positive(message = "Lease payment due-day must be a positive value")
	@Column(name="payment_due_day", nullable=false)
	private Integer paymentDueDay;
	
	@NotNull(message = "Lease status type must not be null")
	@Enumerated(EnumType.STRING)
	@Column(name="lease_status", nullable=false)
	private LeaseStatusType leaseStatus;
	
	@Column(name="termination_date")
	private LocalDate terminationDate;
	
	@Column(name="termination_date", columnDefinition = "TEXT")
	private String terminationReason;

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
	@JoinColumn(name = "tenant_id", nullable = false)
	private Tenant tenant;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "apartment_unit_id", nullable = false)
	private ApartmentUnit apartmentUnit;
	
	@OneToMany(mappedBy = "lease")
	private List<RentObligationEntity> rentObligationList = new ArrayList<>();
	
	public LeaseEntity() {}
	
	/* ================== GETTERS ================== */

	public UUID getId() {
		return id;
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

	public Tenant getTenant() {
		return tenant;
	}

	public ApartmentUnit getApartmentUnit() {
		return apartmentUnit;
	}
	
	public List<RentObligationEntity> getRentObligationList() {
		if (ParseUtil.isNullOrBlank(rentObligationList)) {
			rentObligationList = new ArrayList<>();
		}
		return rentObligationList;
	}
	
	/* ================== SETTERS ================== */

	public void setId(UUID id) {
		this.id = id;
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

	public void setVersion(Long version) {
		this.version = version;
	}

	public void setTenant(Tenant tenant) {
		this.tenant = tenant;
	}

	public void setApartmentUnit(ApartmentUnit apartmentUnit) {
		this.apartmentUnit = apartmentUnit;
	}

	protected void setRentObligationList(List<RentObligationEntity> rentObligationList) {
		this.rentObligationList = rentObligationList;
	}
	
	/* ================== COLLECTION MANAGEMENT ================== */

	public void addRentObligation(RentObligationEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (rentObligationList.contains(entity)) {
			return;
		}
		rentObligationList.add(entity);
	}

	public void removeRentObligation(RentObligationEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (!rentObligationList.contains(entity)) {
			return;
		}
		rentObligationList.remove(entity);
	}
}
