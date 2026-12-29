package com.amoaful.apartment_management.apartment_application.records.tenant;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

/**
 * Record for API Tenant Update Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record TenantUpdateRequest(

		@Size(max=255, message = "Last name of tenant must not exceed 255 characters")
		String lastname,
		
		@Size(max=255, message = "Last name must not exceed 255 characters")
		String firstname,
		
		@Email
		String emailAddress,
		
		String phoneNumber,
		
		String nationalIdType,
		
		String nationalIdNumber,
		
		@Size(max=500, message = "Name of ememergency person of tenant must not exceed 500 characters")
		String emergencyName,

		String emergencyContact,

		String statusType,
		
		Boolean active
) {}
