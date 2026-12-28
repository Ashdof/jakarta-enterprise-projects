package com.amoaful.apartment_management.apartment_application.records.apartment_unit;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Record for API Apartment Unit Create Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record ApartmentUnitCreateRequest(
		
		@NotNull(message = "Identifier of property must not be null")
		UUID propertyId,
		
		@NotBlank(message = "Apartment unit number must not be blank")
		String unitNumber,

		@NotBlank(message = "Apartment unit type must not be blank")
		String apartmentUnitType,

		@NotNull
		@Positive(message = "Apartment unit floor number value must be non-negative")
		Integer floorNumber,
		
		@NotNull
		@Positive(message = "Apartment unit bedroom count value must be non-negative")
		Integer bedroomCount,
		
		@NotNull
		@Positive(message = "Apartment unit bathroom count value must be non-negative")
		Integer bathroomCount,
		
		@NotNull
		@Positive(message = "Apartment unit floor area value must be non-negative")
		BigDecimal floorArea,

		@NotNull
		@Positive(message = "Apartment unit monthly rent value must be non-negative")
		BigDecimal monthlyRent,

		@NotBlank(message = "Apartment unit status type must not be blank")
		String unitStatusType,
		
		@Size(max=1200, message = "Apartment unit description must not exceed 1200 characters")
		String description,

		@NotNull(message = "Identifier of user must not be null")
		UUID createdBy
) {}
