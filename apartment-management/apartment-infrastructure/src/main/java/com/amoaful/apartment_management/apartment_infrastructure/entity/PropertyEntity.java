package com.amoaful.apartment_management.apartment_infrastructure.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Entity to Model a Property in Persistence Context 
 * 
 * @author Emmanuel Enchill
 */
@Entity
@Table(name = "property_table")
public class PropertyEntity implements Identity {

	@NotNull(message = "Property identifier must not be null")
	@Column(name="id", nullable=false, updatable=false, unique=true)
	private UUID id;

	@NotNull(message = "Property code must not be null")
	@Size(max=255, message = "Property code must not exceed 255 characters")
	@Column(name="property_code", nullable=false, unique=true)
	private String code;
	
	@NotNull(message = "Property name must not be null")
	@Size(max=500, message = "Property name must not exceed 500 characters")
	@Column(name="property_name", nullable=false)
	private String name;
	
	@Enumerated(EnumType.STRING)
	@NotNull(message = "Property apartment type must not be null")
	@Size(max=60, message = "Property apartment type must not exceed 60 characters")
	@Column(name="property_type", nullable=false)
	private ApartmentType type;

	@NotNull(message = "Property address must not be null")
	@Size(max=500, message = "Property address must not exceed 500 characters")
	@Column(name="property_address", nullable=false)
	private String address;

	@NotNull(message = "Country of property location must not be null")
	@Size(max=255, message = "Property country of location must not exceed 255 characters")
	@Column(name="country", nullable=false)
	private String country;
	
	@NotNull(message = "Region of property location must bot be null")
	@Size(max=255, message = "Property region of location must not exceed 255 characters")
	@Column(name="region", nullable=false)
	private String region;
	
	@NotNull(message = "City of property location must not be null")
	@Size(max=255, message = "City of property location must not exceed 255 characters")
	@Column(name="city", nullable=false)
	private String city;
	
	@NotNull(message = "Total floors of property must not be null")
	@Min(value=0, message = "Number of floors of property must not be a negative value")
	@Column(name="total_floors", nullable=false)
	private Integer totalFloors;

	@Size(max=1200, message = "Property description must not exceed 1200 characters")
	@Column(name="property_description")
	private String description;

	@Column(name="is_active", nullable=false)
	private boolean active;

	@Column(name="created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@Column(name="updated_at", nullable = false)
	private LocalDateTime updatedAt;
	
	@Column(name="created_by")
	private UUID createdBy;
	
	@Column(name="updated_by")
	private UUID updatedBy;

	@Version
	@Column(name = "version", nullable = false)
	private Long version;
	
	@OneToMany(mappedBy="property")
	private List<ApartmentUnitEntity> apartmentUnits = new ArrayList<>();
	
	public PropertyEntity() {}
	
	/* ================== GETTERS ================== */

	@Override
	public UUID getId() {
		return id;
	}

	public String getCode() {
		return code;
	}

	public String getName() {
		return name;
	}

	public ApartmentType getType() {
		return type;
	}

	public String getAddress() {
		return address;
	}

	public String getCountry() {
		return country;
	}

	public String getRegion() {
		return region;
	}

	public String getCity() {
		return city;
	}

	public Integer getTotalFloors() {
		return totalFloors;
	}

	public String getDescription() {
		return description;
	}

	public boolean isActive() {
		return active;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	
	public UUID getCreatedBy() {
		return createdBy;
	}

	public UUID getUpdatedBy() {
		return updatedBy;
	}
	
	public List<ApartmentUnitEntity> getApartmentUnits() {
		if (ParseUtil.isNullOrBlank(apartmentUnits)) {
			apartmentUnits = new ArrayList<>();
		}
		return apartmentUnits;
	}
	
	/* ================== SETTERS ================== */

	public void setId(UUID id) {
		this.id = id;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setType(ApartmentType type) {
		this.type = type;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setTotalFloors(Integer totalFloors) {
		this.totalFloors = totalFloors;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	public void setCreatedBy(UUID createdBy) {
		this.createdBy = createdBy;
	}

	public void setUpdatedBy(UUID updatedBy) {
		this.updatedBy = updatedBy;
	}

	protected void setApartmentUnits(List<ApartmentUnitEntity> apartmentUnits) {
		this.apartmentUnits = apartmentUnits;
	}
	
	/* ================== COLLECTION MANAGEMENT ================== */
	
	public void addApartmentUnit(ApartmentUnitEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (apartmentUnits.contains(entity)) {
			return;
		}
		apartmentUnits.add(entity);
	}
	
	public void removeApartmentUnit(ApartmentUnitEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (!apartmentUnits.contains(entity)) {
			return;
		}
		apartmentUnits.remove(entity);
	}
}
