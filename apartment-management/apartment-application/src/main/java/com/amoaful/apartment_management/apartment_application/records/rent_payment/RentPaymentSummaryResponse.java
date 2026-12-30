package com.amoaful.apartment_management.apartment_application.records.rent_payment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Record for API Rent Payment Summary Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record RentPaymentSummaryResponse(
		UUID id,
		UUID obligationId,
		String obligationReference,
		String rentRreference,
		BigDecimal amountPaid,
		LocalDate datePaid
) {}
