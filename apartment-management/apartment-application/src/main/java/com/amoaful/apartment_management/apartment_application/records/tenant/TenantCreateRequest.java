package com.amoaful.apartment_management.apartment_application.records.tenant;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Record for API Tenant Create Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record TenantCreateRequest(
		
		@NotBlank(message = "Last name of tenant must not be blank")
		@Size(max=255, message = "Last name of tenant must not exceed 255 characters")
		String lastname,
		
		@NotBlank(message = "Last name of tenant must not be blank")
		@Size(max=255, message = "Last name must not exceed 255 characters")
		String firstname,
		
		@NotBlank(message = "Email address of tenant must not be blank")
		@Email
		String emailAddress,
		
		@NotBlank(message = "Phone number of tenant must not be blank")
		String phoneNumber,
		
		@NotBlank(message = "National identity card type of tenant must not be blank")
		String nationalIdType,
		
		@NotBlank(message = "National identity card number of tenant must not be blank")
		String nationalIdNumber,
		
		@NotBlank(message = "Name of ememergency person of tenant must not be blank")
		@Size(max=500, message = "Name of ememergency person of tenant must not exceed 500 characters")
		String emergencyName,
		
		@NotBlank(message = "Phone number of ememergency person of tenant must not be blank")
		String emergencyContact,

		@NotBlank(message = "Status type of tenant must not be blank")
		String statusType
) {}
