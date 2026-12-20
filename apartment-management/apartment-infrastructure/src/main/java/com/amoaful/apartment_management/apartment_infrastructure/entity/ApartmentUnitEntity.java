package com.amoaful.apartment_management.apartment_infrastructure.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentUnitType;
import com.amoaful.apartment_management.apartment_shared.enums.status.UnitStatusType;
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
 * Entity to Model a Apartment Unit in Persistence Context 
 * 
 * @author Emmanuel Enchill
 */
@Entity
@Table(name = "apartment_unit_table")
public class ApartmentUnitEntity implements Identity {

	@NotNull(message = "Apartment unit identifier must not be null")
	@Column(name="id", nullable=false, updatable=false, unique=true)
	private UUID id;
	
	@NotNull(message = "Apartment unit number must not be null")
	@Column(name="unit_number", nullable=false, unique=true)
	private String unitNumber;

	@NotNull(message = "Apartment unit type must not be null")
	@Enumerated(EnumType.STRING)
	@Column(name="unit_type", nullable=false)
	private ApartmentUnitType unitType;

	@NotNull(message = "Apartment unit floor number must not be null")
	@Positive(message = "Apartment unit floor number must be a positive value")
	@Column(name="floor_number", nullable=false)
	private Integer floorNumber;
	
	@NotNull(message = "Apartment unit bedroom count must not be null")
	@Positive(message = "Apartment unit bedroom count must be a positive value")
	@Column(name="bedroom_count", nullable=false)
	private Integer bedroomCount;
	
	@NotNull(message = "Apartment unit bathroom number must not be null")
	@Positive(message = "Apartment unit bathroom number must be a positive value")
	@Column(name="bathroom_count", nullable=false)
	private Integer bathroomCount;
	
	@NotNull(message = "Apartment unit floor area must not be null")
	@Positive(message = "Apartment unit floor area must be a positive value")
	@Column(name="floor_area", nullable=false)
	private BigDecimal floorArea;
	
	@NotNull(message = "Apartment unit monthly rent must not be null")
	@Positive(message = "Apartment unit monthly rent must be a positive value")
	@Column(name="monthly_rent", nullable=false)
	private BigDecimal monthlyRent;
	
	@NotNull(message = "Apartment unit status must not be null")
	@Enumerated(EnumType.STRING)
	@Column(name="unit_status", nullable=false)
	private UnitStatusType statusType;

	@Column(name="description", columnDefinition = "TEXT")
	private String description;
	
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
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="property_id", nullable=false)
	private Property property;
	
	@OneToMany(mappedBy = "apartmentUnit")
	private List<LeaseEntity> leaseList = new ArrayList<>();
	
	public ApartmentUnitEntity() {}
	
	/* ================== GETTERS ================== */

	public UUID getId() {
		return id;
	}

	public Property getProperty() {
		return property;
	}

	public String getUnitNumber() {
		return unitNumber;
	}

	public ApartmentUnitType getUnitType() {
		return unitType;
	}

	public Integer getFloorNumber() {
		return floorNumber;
	}

	public Integer getBedroomCount() {
		return bedroomCount;
	}

	public Integer getBathroomCount() {
		return bathroomCount;
	}

	public BigDecimal getFloorArea() {
		return floorArea;
	}

	public BigDecimal getMonthlyRent() {
		return monthlyRent;
	}

	public UnitStatusType getStatusType() {
		return statusType;
	}

	public String getDescription() {
		return description;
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
	
	public List<LeaseEntity> getLeaseList() {
		if (ParseUtil.isNullOrBlank(leaseList)) {
			leaseList = new ArrayList<>();
		}
		return leaseList;
	}

	/* ================== SETTERS ================== */

	public void setId(UUID id) {
		this.id = id;
	}

	public void setProperty(Property property) {
		this.property = property;
	}

	public void setUnitNumber(String unitNumber) {
		this.unitNumber = unitNumber;
	}

	public void setUnitType(ApartmentUnitType unitType) {
		this.unitType = unitType;
	}

	public void setFloorNumber(Integer floorNumber) {
		this.floorNumber = floorNumber;
	}

	public void setBedroomCount(Integer bedroomCount) {
		this.bedroomCount = bedroomCount;
	}

	public void setBathroomCount(Integer bathroomCount) {
		this.bathroomCount = bathroomCount;
	}

	public void setFloorArea(BigDecimal floorArea) {
		this.floorArea = floorArea;
	}

	public void setMonthlyRent(BigDecimal monthlyRent) {
		this.monthlyRent = monthlyRent;
	}

	public void setStatusType(UnitStatusType statusType) {
		this.statusType = statusType;
	}

	public void setDescription(String description) {
		this.description = description;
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

	protected void setLeaseList(List<LeaseEntity> leaseList) {
		this.leaseList = leaseList;
	}
	
	/* ================== COLLECTION MANAGEMENT ================== */
	
	public void addLease(LeaseEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (leaseList.contains(entity)) {
			return;
		}
		leaseList.add(entity);
	}
	
	public void removeLease(LeaseEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (!leaseList.contains(entity)) {
			return;
		}
		leaseList.remove(entity);
	}
}
