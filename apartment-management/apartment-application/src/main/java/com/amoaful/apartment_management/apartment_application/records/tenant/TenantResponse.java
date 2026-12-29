package com.amoaful.apartment_management.apartment_application.records.tenant;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

/**
 * Record for API Tenant Complete Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record TenantResponse(
		UUID id,
		String lastname,
		String firstname,
		String emailAddress,
		String phoneNumber,
		String nationalIdType,
		String nationalIdNumber,
		String emergencyName,
		String emergencyContact,
		String statusType,
		LocalDate dateCreated,
		LocalTime timeCreated,
		LocalDate dateUpdated,
		LocalTime timeUpdated,
		boolean active,
		UUID createdBy,
		UUID updatedBy
) {}
