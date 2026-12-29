package com.amoaful.apartment_management.apartment_application.records.lease;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_application.records.apartment_unit.ApartmentUnitSummaryResponse;
import com.amoaful.apartment_management.apartment_application.records.tenant.TenantSummaryResponse;
import com.amoaful.apartment_management.apartment_shared.enums.status.LeaseStatusType;

/**
 * Record for API Lease Response Data Transfer Object
 * 
 * @author Emmanuel Enchill
 */
public record LeaseResponse(
		UUID id,
		TenantSummaryResponse tenantSummary,
		ApartmentUnitSummaryResponse apartmentSummary,
		String leaseNumber,
		LocalDate startDate,
		LocalDate endDate,
		BigDecimal monthlyRent,
		BigDecimal securityDeposit,
		Integer paymentDueDay,
		LeaseStatusType leaseStatus,
		LocalDate terminationDate,
		String terminationReason,
		LocalDate dateCreated,
		LocalTime timeCreated,
		LocalDate dateUpdated,
		LocalTime timeUpdated,
		boolean active,
		UUID createdBy,
		UUID updatedBy
) {}
