package com.amoaful.apartment_management.apartment_application.records.lease;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * Record for API Lease Create Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record LeaseCreateRequest(
		
		@NotNull(message = "Identifier of tenant must not be null")
		UUID tenantId,

		@NotNull(message = "Identifier of apartment unit must not be null")
		UUID apartmentUnitId,
		
		@NotBlank(message = "Lease number must not be blank")
		String leaseNumber,
		
		@NotNull(message = "Start date for lease must not be null")
		LocalDate startDate,
		
		@NotNull(message = "End date for lease must not be null")
		LocalDate endDate,
		
		@NotNull(message = "Monthly rent for lease must not be null")
		@Positive(message = "Monthly rent value for lease must be non-negative")
		BigDecimal monthlyRent,
		
		@NotNull(message = "Security deposit for lease must not be null")
		@PositiveOrZero(message = "Security deposit value for lease must be at least zero")
		BigDecimal securityDeposit,
		
		@Max(value = 31, message = "Payment-due-day value for lease must not exceed 31")
		@Min(value = 1, message = "Payment due day must for lease be at least 1")
		Integer paymentDueDay,
		
		@NotBlank(message = "Lease status type must not be blank")
		String leaseStatus,
		
		LocalDate terminationDate,
		
		@Size(max=1200, message = "Lease termination reason must not exceed 1200 characters")
		String terminationReason
) {}
