package com.amoaful.apartment_management.apartment_application.records.rent_payment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Record for API Rent Payment Update Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record RentPaymentUpdateRequest(

		@NotNull(message = "Identifier of rent obligation must not be null")
		UUID obligationId,

		@Size(max=255, message = "Reference for rent payment must not exceed 255 characters")
		String reference,

		@Positive(message = "Amount paid value for rent must be non-negative")
		BigDecimal amountPaid,

		LocalDate datePaid,

		String paymentMethod,

		@Size(max=500, message = "Rent payment notes must not exceed 500 characters")
		String notes,

		Boolean active
) {}
