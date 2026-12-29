package com.amoaful.apartment_management.apartment_application.records.property;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

/**
 * Record for API Property Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record PropertyResponse(
		UUID id,
		String code,
		String name,
		String propertyType,
		String address,
		String country,
		String region,
		String city,
		Integer totalFloors,
		String description,
		LocalDate dateCreated,
		LocalTime timeCreated,
		LocalDate dateUpdated,
		LocalTime timeUpdated,
		boolean active,
		UUID createdBy,
		UUID updatedBy
) {}
