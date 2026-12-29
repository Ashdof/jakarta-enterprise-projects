package com.amoaful.apartment_management.apartment_application.records.apartment_unit;

import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentUnitType;

/**
 * Record for API Apartment Unit Summary Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record ApartmentUnitSummaryResponse(
		UUID id,
	    String unitNumber,
	    Integer floorNumber,
	    Integer bedroomCount,
	    Integer bathroomCount,
	    ApartmentUnitType unitType,
	    UUID propertyId,
	    String propertyName,
	    ApartmentType propertyType
) {}
