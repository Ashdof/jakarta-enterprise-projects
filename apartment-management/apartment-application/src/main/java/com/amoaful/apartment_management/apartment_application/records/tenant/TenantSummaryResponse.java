package com.amoaful.apartment_management.apartment_application.records.tenant;

import java.util.UUID;

/**
 * Record for API Tenant Summary Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record TenantSummaryResponse(
		UUID id,
	    String firstName,
	    String lastName,
	    String emailAddress,
	    String phoneNumber,
	    String statusType
) {}
