package com.amoaful.apartment_management.apartment_application.records.property;

import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.ApartmentType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Record for API Property Create Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record PropertyCreateRequest(
		
		@NotBlank
		@Size(max=255, message = "Property code must not exceed 255 characters")
		String code, 
		
		@NotBlank
		@Size(max=500, message = "Property name must not exceed 500 characters")
		String name,
		
		@NotBlank
		@Size(max=60, message = "Property apartment type must not exceed 60 characters")
		ApartmentType type,

		@NotBlank
		@Size(max=500, message = "Property address must not exceed 500 characters")
		String address,
		
		@NotBlank
		@Size(max=255, message = "Property country of location must not exceed 255 characters")
		String country,
		
		@NotBlank
		@Size(max=255, message = "Property region of location must not exceed 255 characters")
		String region,
		
		@NotBlank
		@Size(max=255, message = "City of property location must not exceed 255 characters")
		String city,
		
		@NotNull
		@Positive(message = "Property total floors value must be non-negative")
		Integer totalFloors,
		
		@Size(max=1200, message = "Property description must not exceed 1200 characters")
		String description,
		
		@NotNull(message = "Identifier of user must not be null")
		UUID createdBy
) {}
