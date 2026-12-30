package com.amoaful.apartment_management.apartment_infrastructure.merge.impl;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Lease;
import com.amoaful.apartment_management.apartment_infrastructure.entity.ApartmentUnitEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.LeaseEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.TenantEntity;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

/**
 * Implementation of {@link EntityMergerAssistant} Interface for {@link LeaseEntity}
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class LeaseEntityMergerAssistant implements EntityMergerAssistant<LeaseEntity, Lease> {

	private static final Logger LOGGER = LoggerFactory.getLogger(LeaseEntityMergerAssistant.class);

	@Override
	public void merge(LeaseEntity target, Lease source, EntityManager entityManager) {
		if (ParseUtil.isStrictNullOrBlank(source) || ParseUtil.isStrictNullOrBlank(target)) {
			LOGGER.error("The source or target lease entity object to merge is invalid.");
			throw new IllegalArgumentException("Something went wrong. Please contact support.");
        }
		
		if (!ParseUtil.isNullOrBlank(source.getLeaseNumber()) && !Objects.equals(source.getLeaseNumber(),  target.getNumber())) {
			target.setNumber(source.getLeaseNumber());
			LOGGER.info("Update number of lease entity");
		}
		
		if (source.getStartDate() != null && !Objects.equals(source.getStartDate(), target.getStartDate())) {
			target.setStartDate(source.getStartDate());
			LOGGER.info("Update start date of lease entity");
		}
		
		if (source.getEndDate() != null && !Objects.equals(source.getEndDate(), target.getEndDate())) {
			target.setEndDate(source.getEndDate());
			LOGGER.info("Update end date of lease entity");
		}
		
		if (source.getMonthlyRent() != null && !Objects.equals(source.getMonthlyRent(), target.getMonthlyRent())) {
			target.setMonthlyRent(source.getMonthlyRent());
			LOGGER.info("Update monthly rent of lease entity");
		}
		
		if (source.getSecurityDeposit() != null && !Objects.equals(source.getSecurityDeposit(), target.getSecurityDeposit())) {
			target.setSecurityDeposit(source.getSecurityDeposit());
			LOGGER.info("Update security deposit of lease entity");
		}
		
		if (source.getPaymentDueDay() != null && !Objects.equals(source.getPaymentDueDay(), target.getPaymentDueDay())) {
			target.setPaymentDueDay(source.getPaymentDueDay());
			LOGGER.info("Update payment due day of lease entity");
		}
		
		if (source.getLeaseStatus() != null && !Objects.equals(source.getLeaseStatus(), target.getLeaseStatus())) {
			target.setLeaseStatus(source.getLeaseStatus());
			LOGGER.info("Update status type of lease entity");
		}
		
		if (source.getTerminationDate() != null && !Objects.equals(source.getTerminationDate(), target.getTerminationDate())) {
			target.setTerminationDate(source.getTerminationDate());
			LOGGER.info("Update termination date of lease entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getTerminationReason()) && !Objects.equals(source.getTerminationReason(),  target.getTerminationReason())) {
			target.setTerminationReason(source.getTerminationReason());
			LOGGER.info("Update termination reason of lease entity");
		}
		
		if (source.isActive() != null && !Objects.equals(source.isActive(),  target.isActive())) {
			target.setActive(source.isActive());
			LOGGER.info("Update active status of lease entity");
		}
		
		if (source.getUpdatedAt() != null && !Objects.equals(source.getUpdatedAt(),  target.getUpdatedAt())) {
			target.setUpdatedAt(source.getUpdatedAt());
			LOGGER.info("Update updated-at of lease entity");
		}
		
		if (source.getUpdatedBy() != null && !Objects.equals(source.getUpdatedBy(),  target.getUpdatedBy())) {
			target.setUpdatedBy(source.getUpdatedBy());
			LOGGER.info("Update updated-by of lease entity");
		}

		// Composed entities
		if (Persistence.getPersistenceUtil().isLoaded(source.getTenant()) && !ParseUtil.isStrictNullOrBlank(source.getTenant())) {
			TenantEntity entity = entityManager.find(TenantEntity.class, source.getTenant().getId());
			if (!Objects.equals(entity.getId(), target.getTenant().getId())) {
				target.setTenant(entity);
				LOGGER.info("Update tenant of lease entity");
			}
		}
		
		if (Persistence.getPersistenceUtil().isLoaded(source.getApartmentUnit()) && !ParseUtil.isStrictNullOrBlank(source.getApartmentUnit())) {
			ApartmentUnitEntity entity = entityManager.find(ApartmentUnitEntity.class, source.getApartmentUnit().getId());
			if (!Objects.equals(entity.getId(), target.getTenant().getId())) {
				target.setApartmentUnit(entity);
				LOGGER.info("Update apartment unit of lease entity");
			}
		}
	}
}
