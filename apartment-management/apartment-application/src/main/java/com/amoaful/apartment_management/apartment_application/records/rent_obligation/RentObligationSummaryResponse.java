package com.amoaful.apartment_management.apartment_application.records.rent_obligation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;

/**
 * Record for API Rent Obligation Summary Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record RentObligationSummaryResponse(
		UUID id,
		UUID leaseId,
		String leaseNumber,
		String referenceNumber,
		YearMonth billingPeriod,
		BigDecimal amountDue,
		LocalDate dueDate,
		String rentStatus
) {}
