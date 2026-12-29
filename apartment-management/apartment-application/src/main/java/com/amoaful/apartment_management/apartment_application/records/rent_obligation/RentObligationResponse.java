package com.amoaful.apartment_management.apartment_application.records.rent_obligation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_application.records.lease.LeaseSummaryResponse;

/**
 * Record for API Rent Obligation Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record RentObligationResponse(
		UUID id,
		LeaseSummaryResponse leaseSummary,
		String referenceNumber,
		YearMonth billingPeriod,
		BigDecimal amountDue,
		LocalDate dueDate,
		String rentStatus,
		LocalDate dateCreated,
		LocalTime timeCreated,
		LocalDate dateUpdated,
		LocalTime timeUpdated,
		boolean active,
		UUID createdBy,
		UUID updatedBy
) {}
