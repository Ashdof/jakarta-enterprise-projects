package com.amoaful.apartment_management.apartment_infrastructure.merge.impl;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Tenant;
import com.amoaful.apartment_management.apartment_infrastructure.entity.TenantEntity;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

/**
 * Implementation of {@link EntityMergerAssistant} Interface for {@link TenantEntity}
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class TenantEntityMergerAssistant implements EntityMergerAssistant<TenantEntity, Tenant> {

	private static final Logger LOGGER = LoggerFactory.getLogger(TenantEntityMergerAssistant.class);

	@Override
	public void merge(TenantEntity target, Tenant source, EntityManager entityManager) {
		if (ParseUtil.isStrictNullOrBlank(source) || ParseUtil.isStrictNullOrBlank(target)) {
			LOGGER.error("The source or target tenant entity object to merge is invalid.");
			throw new IllegalArgumentException("Something went wrong. Please contact support.");
        }
		
		if (!ParseUtil.isNullOrBlank(source.getLastname()) && !Objects.equals(source.getLastname(),  target.getLastname())) {
			target.setLastname(source.getLastname());
			LOGGER.info("Update lastname of tenant entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getFirstname()) && !Objects.equals(source.getFirstname(),  target.getFirstname())) {
			target.setFirstname(source.getFirstname());
			LOGGER.info("Update firstname of tenant entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getEmailAddress()) && !Objects.equals(source.getEmailAddress(),  target.getEmailAddress())) {
			target.setEmailAddress(source.getEmailAddress());
			LOGGER.info("Update email address of tenant entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getPhoneNumber()) && !Objects.equals(source.getPhoneNumber(),  target.getPhoneNumber())) {
			target.setPhoneNumber(source.getPhoneNumber());
			LOGGER.info("Update phone numer of tenant entity");
		}
		
		if (source.getIdType() != null && !Objects.equals(source.getIdType(), target.getIdType())) {
			target.setIdType(source.getIdType());
			LOGGER.info("Update national identity type of tenant entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getIdNumber()) && !Objects.equals(source.getIdNumber(),  target.getIdNumber())) {
			target.setIdNumber(source.getIdNumber());
			LOGGER.info("Update national identity card numer of tenant entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getEmergencyName()) && !Objects.equals(source.getEmergencyName(),  target.getEmergencyName())) {
			target.setEmergencyName(source.getEmergencyName());
			LOGGER.info("Update emergency name of tenant entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getEmergencyContact()) && !Objects.equals(source.getEmergencyContact(),  target.getEmergencyContact())) {
			target.setEmergencyContact(source.getEmergencyContact());
			LOGGER.info("Update emergency contact of tenant entity");
		}
		
		if (source.getStatusType() != null && !Objects.equals(source.getStatusType(), target.getStatusType())) {
			target.setStatusType(source.getStatusType());
			LOGGER.info("Update status type of tenant entity");
		}
		
		if (source.isActive() != null && !Objects.equals(source.isActive(),  target.isActive())) {
			target.setActive(source.isActive());
			LOGGER.info("Update active status of tenant entity");
		}
		
		if (source.getUpdatedAt() != null && !Objects.equals(source.getUpdatedAt(),  target.getUpdatedAt())) {
			target.setUpdatedAt(source.getUpdatedAt());
			LOGGER.info("Update updated-at of tenant entity");
		}
		
		if (source.getUpdatedBy() != null && !Objects.equals(source.getUpdatedBy(),  target.getUpdatedBy())) {
			target.setUpdatedBy(source.getUpdatedBy());
			LOGGER.info("Update updated-by of tenant entity");
		}
	}
}
