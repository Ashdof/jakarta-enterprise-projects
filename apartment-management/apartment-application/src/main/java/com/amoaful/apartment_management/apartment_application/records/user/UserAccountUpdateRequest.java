package com.amoaful.apartment_management.apartment_application.records.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

/**
 * Record for API User Account Update Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record UserAccountUpdateRequest(

		@Size(max=255, message = "Last name of user must not exceed 255 characters")
		String lastname,

		@Size(max=255, message = "Last name of user must not exceed 255 characters")
		String firstname,

		@Email
		String emailAddress,

		String phoneNumber,

		String userRole
) {}
