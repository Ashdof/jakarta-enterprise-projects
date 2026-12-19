package com.amoaful.apartment_management.apartment_application.records.property;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;

/**
 * Record for API Property Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record PropertyResponse(
		UUID id,
		String code,
		String name,
		ApartmentType type,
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
