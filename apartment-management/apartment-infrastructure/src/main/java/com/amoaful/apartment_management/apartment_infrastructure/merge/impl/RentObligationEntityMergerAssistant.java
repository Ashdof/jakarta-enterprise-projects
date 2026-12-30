package com.amoaful.apartment_management.apartment_infrastructure.merge.impl;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.RentObligation;
import com.amoaful.apartment_management.apartment_infrastructure.entity.LeaseEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentObligationEntity;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

/**
 * Implementation of {@link EntityMergerAssistant} Interface for {@link RentObligationEntity}
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class RentObligationEntityMergerAssistant implements EntityMergerAssistant<RentObligationEntity, RentObligation> {

	private static final Logger LOGGER = LoggerFactory.getLogger(RentObligationEntityMergerAssistant.class);

	@Override
	public void merge(RentObligationEntity target, RentObligation source, EntityManager entityManager) {
		if (ParseUtil.isStrictNullOrBlank(source) || ParseUtil.isStrictNullOrBlank(target)) {
			LOGGER.error("The source or target rent obligation entity object to merge is invalid.");
			throw new IllegalArgumentException("Something went wrong. Please contact support.");
        }
		
		if (!ParseUtil.isNullOrBlank(source.getReferenceNumber()) && !Objects.equals(source.getReferenceNumber(),  target.getReferenceNumber())) {
			target.setReferenceNumber(source.getReferenceNumber());
			LOGGER.info("Update reference number of rent obligation entity");
		}
		
		if (source.getBillingPeriod() != null && !Objects.equals(source.getBillingPeriod(), target.getBillingPeriod())) {
			target.setBillingPeriod(source.getBillingPeriod());
			LOGGER.info("Update billing period of rent obligation entity");
		}
		
		if (source.getAmountDue() != null && !Objects.equals(source.getAmountDue(), target.getAmountDue())) {
			target.setAmountDue(source.getAmountDue());
			LOGGER.info("Update amount due of rent obligation entity");
		}
		
		if (source.getDueDate() != null && !Objects.equals(source.getDueDate(), target.getDueDate())) {
			target.setDueDate(source.getDueDate());
			LOGGER.info("Update due date of rent obligation entity");
		}
		
		if (source.getRentStatus() != null && !Objects.equals(source.getRentStatus(), target.getRentStatus())) {
			target.setRentStatus(source.getRentStatus());
			LOGGER.info("Update status type of rent obligation entity");
		}
		
		if (source.isActive() != null && !Objects.equals(source.isActive(),  target.isActive())) {
			target.setActive(source.isActive());
			LOGGER.info("Update active status of rent obligation entity");
		}
		
		if (source.getUpdatedAt() != null && !Objects.equals(source.getUpdatedAt(),  target.getUpdatedAt())) {
			target.setUpdatedAt(source.getUpdatedAt());
			LOGGER.info("Update updated-at of rent obligation entity");
		}
		
		if (source.getUpdatedBy() != null && !Objects.equals(source.getUpdatedBy(),  target.getUpdatedBy())) {
			target.setUpdatedBy(source.getUpdatedBy());
			LOGGER.info("Update updated-by of rent obligation entity");
		}
		
		// Composed entities
		if (Persistence.getPersistenceUtil().isLoaded(source.getLease()) && !ParseUtil.isStrictNullOrBlank(source.getLease())) {
			LeaseEntity entity = entityManager.find(LeaseEntity.class, source.getLease().getId());
			if (!Objects.equals(entity.getId(), target.getLease().getId())) {
				target.setLease(entity);
				LOGGER.info("Update composed lease object of rent obligation entity");
			}
		}
	}
}
