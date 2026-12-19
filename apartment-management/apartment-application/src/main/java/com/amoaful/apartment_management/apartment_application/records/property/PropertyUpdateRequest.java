package com.amoaful.apartment_management.apartment_application.records.property;

import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Record for API Property Update Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record PropertyUpdateRequest(
		
		@NotNull(message = "Property identifier must not be null")
		UUID id,
		
		@Size(max=255, message = "Property code must not exceed 255 characters")
		String code, 
		
		@Size(max=500, message = "Property name must not exceed 500 characters")
		String name,
		
		@Size(max=60, message = "Property apartment type must not exceed 60 characters")
		String type,

		@Size(max=500, message = "Property address must not exceed 500 characters")
		String address,
		
		@Size(max=255, message = "Property country of location must not exceed 255 characters")
		String country,
		
		@Size(max=255, message = "Property region of location must not exceed 255 characters")
		String region,
		
		@Size(max=255, message = "City of property location must not exceed 255 characters")
		String city,
		
		@Positive(message = "Property total floors value must be non-negative")
		Integer totalFloors,
		
		@Size(max=1200, message = "Property description must not exceed 1200 characters")
		String description,
		
		boolean active,

		@NotNull(message = "Identifier of user must not be null")
		UUID updatedBy
) {}
