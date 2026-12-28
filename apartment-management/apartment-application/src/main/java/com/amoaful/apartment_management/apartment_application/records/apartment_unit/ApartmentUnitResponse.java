package com.amoaful.apartment_management.apartment_application.records.apartment_unit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentUnitType;
import com.amoaful.apartment_management.apartment_shared.enums.status.UnitStatusType;

/**
 * Record for API Apartment Unit Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record ApartmentUnitResponse(
		UUID id,
		Property property,
		String unitNumber,
		ApartmentUnitType unitType,
		Integer floorNumber,
		Integer bedroomCount,
		Integer bathroomCount,
		BigDecimal floorArea,
		BigDecimal monthlyRent,
		UnitStatusType statusType,
		String description,
		LocalDate dateCreated,
		LocalTime timeCreated,
		LocalDate dateUpdated,
		LocalTime timeUpdated,
		boolean active,
		UUID createdBy,
		UUID updatedBy
) {}
