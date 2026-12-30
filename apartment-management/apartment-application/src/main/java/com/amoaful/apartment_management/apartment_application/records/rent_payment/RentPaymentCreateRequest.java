package com.amoaful.apartment_management.apartment_application.records.rent_payment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Record for API Rent Payment Create Request Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record RentPaymentCreateRequest(
		
		@NotNull(message = "Identifier of rent obligation must not be null")
		UUID obligationId,
		
		@NotBlank(message = "Reference for rent payment must not be blank")
		@Size(max=255, message = "Reference for rent payment must not exceed 255 characters")
		String reference,
		
		@NotNull(message = "Amount paid for rent must not be null")
		@Positive(message = "Amount paid value for rent must be non-negative")
		BigDecimal amountPaid,
		
		@NotNull(message = "Date for rent payment must not be null")
		LocalDate datePaid,
		
		@NotBlank(message = "Payment method for rent payment must not be blank")
		String paymentMethod,
		
		@NotBlank(message = "Rent payment notes must not be blank")
		@Size(max=500, message = "Rent payment notes must not exceed 500 characters")
		String notes
) {}
