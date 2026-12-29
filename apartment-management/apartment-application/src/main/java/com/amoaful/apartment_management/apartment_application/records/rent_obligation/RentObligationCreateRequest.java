package com.amoaful.apartment_management.apartment_application.records.rent_obligation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * Record for API Rent Obligation Create Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record RentObligationCreateRequest(

		@NotNull(message = "Identifier of lease for rent obligation must not be null")
		UUID leaseId,
		
		@NotBlank(message = "Reference number of rent obligation must not be blank")
		@Size(max=255, message = "Reference number of rent obligation must not exceed 255 characters")
		String referenceNumber,
		
		@NotNull(message = "Billing period of rent obligation must not be null")
		YearMonth billingPeriod,
		
		@NotNull(message = "Amount due of rent obligation must not be null")
		@PositiveOrZero(message = "Amount due value of rent obligation must be zero or positive")
		BigDecimal amountDue,
		
		@NotNull(message = "Due date of rent obligation must not be null")
		LocalDate dueDate,
		
		@NotNull(message = "Status of rent obligation must not be null")
		String rentStatus
) {}
