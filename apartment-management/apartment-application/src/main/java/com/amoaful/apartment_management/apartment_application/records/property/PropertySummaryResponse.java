package com.amoaful.apartment_management.apartment_application.records.property;

import java.util.UUID;

/**
 * Record for API Property Summary Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record PropertySummaryResponse(
		UUID id,
		String code,
		String name,
		String propertyType,
		String address,
		String country,
		String region,
		String city,
		Integer totalFloors
) {}
