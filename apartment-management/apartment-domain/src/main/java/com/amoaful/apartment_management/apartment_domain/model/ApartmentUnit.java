package com.amoaful.apartment_management.apartment_domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentUnitType;
import com.amoaful.apartment_management.apartment_shared.enums.status.UnitStatusType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;

/**
 * Appartment Unit Class in Domain Context
 * 
 * @author Emmanuel Enchill
 */
public class ApartmentUnit implements Identity {

	private UUID id;
	private Property property;
	private String unitNumber;
	private ApartmentUnitType unitType;
	private Integer floorNumber;
	private Integer bedroomCount;
	private Integer bathroomCount;
	private BigDecimal floorArea;
	private BigDecimal monthlyRent;
	private UnitStatusType statusType;
	private String description;
	private boolean active;
	private UUID createdBy;
	private LocalDateTime createdAt;
	private UUID updatedBy;
	private LocalDateTime updatedAt;
	
	public ApartmentUnit() {}
	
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
	
	/* ================== GETTERS ================== */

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
	
	/* ================== AUXILIARY METHODS ================== */

	@Override
    public boolean equals(Object o) {
        if (!(o instanceof ApartmentUnit that)) return false;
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
        return "\n[ApartmentUnit]\n" +
                "Property: " + this.property.getName() + "\n" +
                "Number: " + this.unitNumber + "\n" +
                "Unit type: " + this.unitType.getLabel() + "\n" +
                "Floor number: " + this.floorNumber + "\n" +
                "Bedroom count: " + this.bedroomCount + "\n" +
                "Bathroom count: " + this.bathroomCount + "\n" +
                "Floor area: " + this.floorArea + "\n" +
                "Monthly rent: " + this.monthlyRent + "\n" +
                "Status: " + this.statusType.getLabel() + "\n" + 
                "Occupied: " + (this.active ? "Yes" : "No") + 
                "Created at: " + this.createdAt;
    }

	/* ================== BUILDER ================== */
    
    private ApartmentUnit(ApartmentUnitBuilder builder) {
    	this.id = builder.id != null ? builder.id : UUID.randomUUID();
    	this.property = builder.property;
    	this.unitType = builder.unitType;
    	this.unitNumber = builder.unitNumber;
    	this.floorNumber = builder.floorNumber;
    	this.bedroomCount = builder.bedroomCount;
    	this.bathroomCount = builder.bathroomCount;
    	this.floorArea = builder.floorArea;
    	this.monthlyRent = builder.monthlyRent;
    	this.statusType = builder.statusType;
    	this.description = builder.description;
    	this.active = builder.active;
    	this.createdBy = builder.createdBy;
    	this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
    	this.updatedBy = builder.updatedBy;
    	this.updatedAt = builder.updatedAt != null ? builder.updatedAt : LocalDateTime.now();
    }

    public static ApartmentUnitBuilder entityBuilder(Property property, ApartmentUnitType unitType, String unitNumber, Integer floorNumber, 
			Integer bedroomCount, Integer bathroomCount, BigDecimal floorArea, BigDecimal monthlyRent, UnitStatusType statusType) {
    	return new ApartmentUnitBuilder(property, unitType, unitNumber, floorNumber, bedroomCount, bathroomCount, floorArea, monthlyRent, statusType);
    }
    
    public static class ApartmentUnitBuilder {
    	
    	// Required fields
    	private final Property property;
    	private final ApartmentUnitType unitType;
    	private final String unitNumber;
    	private final Integer floorNumber;
    	private final Integer bedroomCount;
    	private final Integer bathroomCount;
    	private final BigDecimal floorArea;
    	private final BigDecimal monthlyRent;
    	private final UnitStatusType statusType;
    	
    	// Optional fields
    	private UUID id;
    	private String description;
    	private boolean active;
    	private UUID createdBy;
    	private LocalDateTime createdAt;
    	private UUID updatedBy;
    	private LocalDateTime updatedAt;
    	
    	public ApartmentUnitBuilder(Property property, ApartmentUnitType unitType, String unitNumber, Integer floorNumber, 
    			Integer bedroomCount, Integer bathroomCount, BigDecimal floorArea, BigDecimal monthlyRent, UnitStatusType statusType) {
    		this.property = Objects.requireNonNull(property, "Property of apartment unit must not be null");
    		this.unitType = Objects.requireNonNull(unitType, "Apartment unit type must not be null");
    		this.unitNumber = Objects.requireNonNull(unitNumber, "Apartment unit number must not be null");
    		this.floorNumber = Objects.requireNonNull(floorNumber, "Apartment unit floor number must not be null");
    		this.bedroomCount = Objects.requireNonNull(bedroomCount, "Apartment unit bedroom count must not be null");
    		this.bathroomCount = Objects.requireNonNull(bathroomCount, "Apartment unit bathroom count must not be null");
    		this.floorArea = Objects.requireNonNull(floorArea, "Apartment unit floor area must not be null");
    		this.monthlyRent = Objects.requireNonNull(monthlyRent, "Apartment unit monthly rent must not be null");
    		this.statusType = Objects.requireNonNull(statusType, "Apartment unit status must not be null");
    	}
    	
    	/* ========== OPTIONAL PROPERTIES ========== */
    	
    	public ApartmentUnitBuilder id(UUID id) {
    		this.id = id;
    		return this;
    	}

    	public ApartmentUnitBuilder description(String description) {
    		this.description = description;
    		return this;
    	}

    	public ApartmentUnitBuilder active(boolean active) {
    		this.active = active;
    		return this;
    	}

    	public ApartmentUnitBuilder createdBy(UUID createdBy) {
    		this.createdBy = createdBy;
    		return this;
    	}

    	public ApartmentUnitBuilder createdAt(LocalDateTime createdAt) {
    		this.createdAt = createdAt;
    		return this;
    	}

    	public ApartmentUnitBuilder updatedBy(UUID updatedBy) {
    		this.updatedBy = updatedBy;
    		return this;
    	}

    	public ApartmentUnitBuilder updatedAt(LocalDateTime updatedAt) {
    		this.updatedAt = updatedAt;
    		return this;
    	}

    	public ApartmentUnit build() {
    		return new ApartmentUnit(this);
    	}
    }
}
