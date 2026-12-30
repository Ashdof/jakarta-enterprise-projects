package com.amoaful.apartment_management.apartment_application.records.rent_payment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_application.records.rent_obligation.RentObligationSummaryResponse;
import com.amoaful.apartment_management.apartment_application.records.user.UserAccountSummaryResponse;

/**
 * Record for API Rent Payment Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record RentPaymentResponse(
		UUID id,
		RentObligationSummaryResponse obligationSummary,
		String reference,
		BigDecimal amountPaid,
		LocalDate datePaid,
		String paymentMethod,
		UserAccountSummaryResponse recordedBy,
		String notes,
		LocalDate dateCreated,
		LocalTime timeCreated,
		LocalDate dateUpdated,
		LocalTime timeUpdated,
		boolean active,
		UUID createdBy,
		UUID updatedBy
) {}
