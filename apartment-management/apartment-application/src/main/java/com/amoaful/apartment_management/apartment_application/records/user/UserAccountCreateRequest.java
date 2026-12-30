package com.amoaful.apartment_management.apartment_application.records.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Record for API User Account Create Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record UserAccountCreateRequest(
		
		@NotBlank(message = "Last name of user must not be blank")
		@Size(max=255, message = "Last name of user must not exceed 255 characters")
		String lastname,
		
		@NotBlank(message = "Last name of user must not be blank")
		@Size(max=255, message = "Last name of user must not exceed 255 characters")
		String firstname,
		
		@NotBlank(message = "Email address of user must not be blank")
		@Email
		String emailAddress,
		
		@NotBlank(message = "Phone number of user must not be blank")
		String phoneNumber,
		
		@NotBlank(message = "Password of user must not be blank")
		@Min(value=8, message = "Password of user must be at least 8 characters")
		String password,

		@NotBlank(message = "Role of user must not be blank")
		String userRole
) {}
