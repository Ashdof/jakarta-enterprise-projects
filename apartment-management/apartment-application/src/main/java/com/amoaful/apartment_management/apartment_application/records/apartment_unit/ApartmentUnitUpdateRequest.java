package com.amoaful.apartment_management.apartment_application.records.apartment_unit;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Record for API Apartment Unit Update Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record ApartmentUnitUpdateRequest(
		
		@NotNull(message = "Apartment unit identifier must not be null")
		UUID id,

		String unitNumber,

		String apartmentUnitType,

		@Positive(message = "Apartment unit floor number value must be non-negative")
		Integer floorNumber,

		@Positive(message = "Apartment unit bedroom count value must be non-negative")
		Integer bedroomCount,

		@Positive(message = "Apartment unit bathroom count value must be non-negative")
		Integer bathroomCount,

		@Positive(message = "Apartment unit floor area value must be non-negative")
		BigDecimal floorArea,

		@Positive(message = "Apartment unit monthly rent value must be non-negative")
		BigDecimal monthlyRent,

		String unitStatusType,
		
		@Size(max=1200, message = "Apartment unit description must not exceed 1200 characters")
		String description,

		boolean active,

		@NotNull(message = "Identifier of user must not be null")
		UUID updatedBy
) {}
