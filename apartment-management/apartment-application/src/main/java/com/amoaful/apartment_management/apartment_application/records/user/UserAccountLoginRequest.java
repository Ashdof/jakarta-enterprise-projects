package com.amoaful.apartment_management.apartment_application.records.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * Record for API User Account Login Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record UserAccountLoginRequest(

		@NotBlank(message = "Email address of user must not be blank")
		@Email
		String emailAddress,

		@NotBlank(message = "Password of user must not be blank")
		@Min(value=8, message = "Password of user must be at least 8 characters")
		String password
) {}
