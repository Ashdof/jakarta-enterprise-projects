package com.amoaful.apartment_management.apartment_application.records.user;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

/**
 * Record for API User Account Complete Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record UserAccountResponse(
		UUID id,
		String lastname,
		String firstname,
		String emailAddress,
		String phoneNumber,
		String accountStatus,
		String userRole,
		LocalDate dateLastLoggedin,
		LocalTime timeLoggedin,
		LocalDate dateCreated,
		LocalTime timeCreated,
		LocalDate dateUpdated,
		LocalTime timeUpdated,
		boolean active,
		UUID createdBy,
		UUID updatedBy
) {}
