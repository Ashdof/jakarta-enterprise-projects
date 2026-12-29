package com.amoaful.apartment_management.apartment_application.records.lease;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Record for API Lease Summary Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record LeaseSummaryResponse(
		UUID id,
		String leaseNumber,
		LocalDate startDate,
		LocalDate endDate,
		BigDecimal monthlyRent,
		BigDecimal securityDeposit,
		Integer paymentDueDay,
		String leaseStatus,
		UUID tenantId,
		String tenantName,
		UUID apartmentUnitId,
		String apartmentUnitNumber
) {}
