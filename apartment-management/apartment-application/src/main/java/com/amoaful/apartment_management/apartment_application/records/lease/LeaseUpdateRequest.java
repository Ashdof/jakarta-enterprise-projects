package com.amoaful.apartment_management.apartment_application.records.lease;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * Record for API Lease Update Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record LeaseUpdateRequest(

		String leaseNumber,

		LocalDate startDate,

		LocalDate endDate,

		@Positive(message = "Monthly rent value for lease must be non-negative")
		BigDecimal monthlyRent,

		@PositiveOrZero(message = "Security deposit value for lease must be at least zero")
		BigDecimal securityDeposit,

		@Max(value = 31, message = "Payment-due-day value for lease must not exceed 31")
		@Min(value = 1, message = "Payment due day must for lease be at least 1")
		Integer paymentDueDay,

		String leaseStatus,

		LocalDate terminationDate,
		
		@Size(max=1200, message = "Lease termination reason must not exceed 1200 characters")
		String terminationReason,

		Boolean active
) {}
