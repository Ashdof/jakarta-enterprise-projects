package com.amoaful.apartment_management.apartment_application.records.apartment_unit;

import java.util.UUID;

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
	    String apartmentUnitType,
	    UUID propertyId,
	    String propertyName,
	    String propertyType
) {}
