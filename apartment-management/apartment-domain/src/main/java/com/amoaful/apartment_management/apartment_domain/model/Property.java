package com.amoaful.apartment_management.apartment_domain.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;

/**
 * Entity to Model a Property in Business Context
 * 
 * @author Emmanuel Enchill
 */
public class Property implements Identity {

	private UUID id;
	private String code;
	private String name;
	private ApartmentType type;
	private String address;
	private String country;
	private String region;
	private String city;
	private Integer totalFloors;
	private String description;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private boolean active;
	private UUID createdBy;
	private UUID updatedBy;

	public Property() {}
	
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

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public void setCreatedBy(UUID createdBy) {
		this.createdBy = createdBy;
	}

	public void setUpdatedBy(UUID updatedBy) {
		this.updatedBy = updatedBy;
	}

	/* ================== AUXILIARY METHODS ================== */

	@Override
    public boolean equals(Object o) {
        if (!(o instanceof Property that)) return false;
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
        return "\n[Property]\n" +
                "Code: " + this.code + "\n" +
                "Name: " + this.name + "\n" +
                "Apartment type: " + this.type.getLabel() + "\n" +
                "Address: " + this.address + "\n" +
                "Country: " + this.country + "\n" +
                "Region: " + this.region + "\n" +
                "City: " + this.city + "\n" +
                "Total floors: " + this.totalFloors + "\n" + 
                "In business: " + (this.active ? "Yes" : "No") + 
                "Created at: " + this.createdAt;
    }

	/* ================== BUILDER ================== */
	
	private Property(PropertyBuilder builder) {
		this.code = builder.code;
		this.name = builder.name;
		this.type = builder.type;
		this.address = builder.address;
		this.country = builder.country;
		this.region = builder.region;
		this.city = builder.city;
		this.totalFloors = builder.totalFloors;
		this.description = builder.description;
		this.active = builder.active;
		this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
		this.updatedAt = builder.updatedAt != null ? builder.updatedAt : LocalDateTime.now();
		this.id = builder.id != null ? builder.id : UUID.randomUUID();
		this.createdBy = builder.createdBy;
		this.updatedBy = builder.updatedBy;
	}

	public static PropertyBuilder entityBuilder(String code, String name, ApartmentType type, String address, String country, 
			String region, String city, Integer totalFloors) {
		return new PropertyBuilder(code, name, type, address, country, region, city, totalFloors);
	}

	public static class PropertyBuilder {
		
		// Required parameters
		private final String code;
		private final String name;
		private final ApartmentType type;
		private final String address;
		private final String country;
		private final String region;
		private final String city;
		private final Integer totalFloors;
		
		// Optional parameters
		private String description;
		private LocalDateTime createdAt;
		private LocalDateTime updatedAt;
		private boolean active;
		private UUID id;
		private UUID createdBy;
		private UUID updatedBy;
		
		public PropertyBuilder(String code, String name, ApartmentType type, String address, String country, 
				String region, String city, Integer totalFloors) {
			this.code = Objects.requireNonNull(code, "The code of property must not be null");
			this.name = Objects.requireNonNull(name, "The name of property must not be null");
			this.type = Objects.requireNonNull(type, "The apartment type of property must not be null");
			this.address = Objects.requireNonNull(address, "The address of property must not be null");
			this.country = Objects.requireNonNull(country, "The country of property must not be null");
			this.region = Objects.requireNonNull(region, "The region of property must not be null");
			this.city = Objects.requireNonNull(city, "The city of property must not be null");
			this.totalFloors = Objects.requireNonNull(totalFloors, "The total number of floors of property must not be null");
		}
		
		/* ========== OPTIONAL PROPERTIES ========== */
		
		public PropertyBuilder description(String description) {
			this.description = description;
			return this;
		}
		
		public PropertyBuilder active(boolean active) {
			this.active = active;
			return this;
		}
		
		public PropertyBuilder createdAt(LocalDateTime createdAt) {
			this.createdAt = createdAt; 
			return this;
		}
		
		public PropertyBuilder createdBy(UUID createdBy) {
			this.createdBy = createdBy;
			return this;
		}

		public PropertyBuilder updatedAt(LocalDateTime updatedAt) {
			this.updatedAt = updatedAt; 
			return this;
		}
		
		public PropertyBuilder updatedBy(UUID updatedBy) {
			this.updatedBy = updatedBy;
			return this;
		}
		
		public PropertyBuilder id(UUID id) {
			this.id = id; 
			return this;
		}

		public Property build() {
			return new Property(this);
		}
	}
}
