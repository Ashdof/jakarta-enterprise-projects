package com.amoaful.apartment_management.apartment_application.records.user;

import java.util.UUID;

/**
 * Record for API User Account Summary Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record UserAccountSummaryResponse(
		UUID id,
		String fullname,
		String emailAddress,
		String phoneNumber
) {}
