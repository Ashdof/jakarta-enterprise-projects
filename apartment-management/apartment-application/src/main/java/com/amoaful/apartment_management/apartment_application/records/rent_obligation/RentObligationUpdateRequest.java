package com.amoaful.apartment_management.apartment_application.records.rent_obligation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * Record for API Rent Obligation Update Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record RentObligationUpdateRequest(

		@Size(max=255, message = "Reference number of rent obligation must not exceed 255 characters")
		String referenceNumber,

		YearMonth billingPeriod,

		@PositiveOrZero(message = "Amount due value of rent obligation must be zero or positive")
		BigDecimal amountDue,

		LocalDate dueDate,

		String rentStatus,
		
		Boolean active
) {}
