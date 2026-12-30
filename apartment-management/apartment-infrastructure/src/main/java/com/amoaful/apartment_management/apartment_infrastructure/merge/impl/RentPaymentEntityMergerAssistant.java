package com.amoaful.apartment_management.apartment_infrastructure.merge.impl;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.RentPayment;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentObligationEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentPaymentEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.UserAccountEntity;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

/**
 * Implementation of {@link EntityMergerAssistant} Interface for {@link RentPaymentEntity} 
 * 
 * @author Emmanuel Encnhill
 */
@ApplicationScoped
public class RentPaymentEntityMergerAssistant implements EntityMergerAssistant<RentPaymentEntity, RentPayment> {

	private static final Logger LOGGER = LoggerFactory.getLogger(RentPaymentEntityMergerAssistant.class);

	@Override
	public void merge(RentPaymentEntity target, RentPayment source, EntityManager entityManager) {
		if (ParseUtil.isStrictNullOrBlank(source) || ParseUtil.isStrictNullOrBlank(target)) {
			LOGGER.error("The source or target rent payment entity object to merge is invalid.");
			throw new IllegalArgumentException("Something went wrong. Please contact support.");
        }
		
		if (!ParseUtil.isNullOrBlank(source.getReference()) && !Objects.equals(source.getReference(),  target.getReference())) {
			target.setReference(source.getReference());
			LOGGER.info("Update reference of rent payment entity");
		}
		
		if (source.getAmountPaid() != null && !Objects.equals(source.getAmountPaid(), target.getAmountPaid())) {
			target.setAmountPaid(source.getAmountPaid());
			LOGGER.info("Update amount paid of rent payment entity");
		}
		
		if (source.getDatePaid() != null && !Objects.equals(source.getDatePaid(), target.getDatePaid())) {
			target.setDatePaid(source.getDatePaid());
			LOGGER.info("Update date of rent payment entity");
		}
		
		if (source.getPaymentMethod() != null && !Objects.equals(source.getPaymentMethod(), target.getPaymentMethod())) {
			target.setPaymentMethod(source.getPaymentMethod());
			LOGGER.info("Update payment method of rent payment entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getNotes()) && !Objects.equals(source.getNotes(),  target.getNotes())) {
			target.setNotes(source.getNotes());
			LOGGER.info("Update notes of rent payment entity");
		}
		
		if (source.isActive() != null && !Objects.equals(source.isActive(),  target.isActive())) {
			target.setActive(source.isActive());
			LOGGER.info("Update active status of rent payment entity");
		}
		
		if (source.getUpdatedAt() != null && !Objects.equals(source.getUpdatedAt(),  target.getUpdatedAt())) {
			target.setUpdatedAt(source.getUpdatedAt());
			LOGGER.info("Update updated-at of rent payment entity");
		}
		
		if (source.getUpdatedBy() != null && !Objects.equals(source.getUpdatedBy(),  target.getUpdatedBy())) {
			target.setUpdatedBy(source.getUpdatedBy());
			LOGGER.info("Update updated-by of rent payment entity");
		}

		// Composed entities
		if (Persistence.getPersistenceUtil().isLoaded(source.getObligation()) && !ParseUtil.isStrictNullOrBlank(source.getObligation())) {
			RentObligationEntity entity = entityManager.find(RentObligationEntity.class, source.getObligation().getId());
			if (!Objects.equals(entity.getId(), target.getObligation().getId())) {
				target.setObligation(entity);
				LOGGER.info("Update composed rent obligation object of rent payment entity");
			}
		}
		if (Persistence.getPersistenceUtil().isLoaded(source.getRecordedBy()) && !ParseUtil.isStrictNullOrBlank(source.getRecordedBy())) {
			UserAccountEntity entity = entityManager.find(UserAccountEntity.class, source.getRecordedBy().getId());
			if (!Objects.equals(entity.getId(), target.getObligation().getId())) {
				target.setRecordedBy(entity);
				LOGGER.info("Update composed user account object of rent payment entity");
			}
		}
	}
}
