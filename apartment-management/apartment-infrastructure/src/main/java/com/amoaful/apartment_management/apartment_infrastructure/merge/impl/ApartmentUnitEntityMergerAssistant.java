package com.amoaful.apartment_management.apartment_infrastructure.merge.impl;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.ApartmentUnit;
import com.amoaful.apartment_management.apartment_infrastructure.entity.ApartmentUnitEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

/**
 * Implementation of {@link EntityMergerAssistant} Interface for {@link ApartmentUnitEntity}
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class ApartmentUnitEntityMergerAssistant implements EntityMergerAssistant<ApartmentUnitEntity, ApartmentUnit> {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApartmentUnitEntityMergerAssistant.class);

	@Override
	public void merge(ApartmentUnitEntity target, ApartmentUnit source, EntityManager entityManager) {
		if (ParseUtil.isStrictNullOrBlank(source) || ParseUtil.isStrictNullOrBlank(target)) {
			LOGGER.error("The source or target apartment unit entity object to merge is invalid.");
			throw new IllegalArgumentException("Something went wrong. Please contact support.");
        }
		
		if (!ParseUtil.isNullOrBlank(source.getUnitNumber()) && !Objects.equals(source.getUnitNumber(),  target.getUnitNumber())) {
			target.setUnitNumber(source.getUnitNumber());
			LOGGER.info("Update unit number of apartment unit entity");
		}
		
		if (source.getUnitType() != null && !Objects.equals(source.getUnitType(), target.getUnitType())) {
			target.setUnitType(source.getUnitType());
			LOGGER.info("Update apartment unit type of apartment unit entity");
		}
		
		if (source.getFloorNumber() != null && !Objects.equals(source.getFloorNumber(), target.getFloorNumber())) {
			target.setFloorNumber(source.getFloorNumber());
			LOGGER.info("Update floor number of apartment unit entity");
		}
		
		if (source.getBedroomCount() != null && !Objects.equals(source.getBedroomCount(), target.getBedroomCount())) {
			target.setBedroomCount(source.getBedroomCount());
			LOGGER.info("Update bedroom count of apartment unit entity");
		}
		
		if (source.getBathroomCount() != null && !Objects.equals(source.getBathroomCount(), target.getBathroomCount())) {
			target.setBathroomCount(source.getBathroomCount());
			LOGGER.info("Update bathroom count of apartment unit entity");
		}
		
		if (source.getFloorArea() != null && !Objects.equals(source.getFloorArea(), target.getFloorArea())) {
			target.setFloorArea(source.getFloorArea());
			LOGGER.info("Update floor area of apartment unit entity");
		}
		
		if (source.getMonthlyRent() != null && !Objects.equals(source.getMonthlyRent(), target.getMonthlyRent())) {
			target.setMonthlyRent(source.getMonthlyRent());
			LOGGER.info("Update monthly rent of apartment unit entity");
		}
		
		if (source.getStatusType () != null && !Objects.equals(source.getStatusType (), target.getStatusType ())) {
			target.setStatusType (source.getStatusType ());
			LOGGER.info("Update status type of apartment unit entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getDescription()) && !Objects.equals(source.getDescription(),  target.getDescription())) {
			target.setDescription(source.getDescription());
			LOGGER.info("Update description of apartment unit entity");
		}
		
		if (source.isActive() != null && !Objects.equals(source.isActive(),  target.isActive())) {
			target.setActive(source.isActive());
			LOGGER.info("Update active status of apartment unit entity");
		}
		
		if (source.getUpdatedAt() != null && !Objects.equals(source.getUpdatedAt(),  target.getUpdatedAt())) {
			target.setUpdatedAt(source.getUpdatedAt());
			LOGGER.info("Update updated-at of apartment unit entity");
		}
		
		if (source.getUpdatedBy() != null && !Objects.equals(source.getUpdatedBy(),  target.getUpdatedBy())) {
			target.setUpdatedBy(source.getUpdatedBy());
			LOGGER.info("Update updated-by of apartment unit entity");
		}
		
		// Composed Entity
		if (Persistence.getPersistenceUtil().isLoaded(source.getProperty()) && !ParseUtil.isStrictNullOrBlank(source.getProperty())) {
			PropertyEntity prop = entityManager.find(PropertyEntity.class, source.getProperty().getId());
			if (!Objects.equals(target.getProperty().getId(), prop.getId())) {
				target.setProperty(prop);
				LOGGER.info("Update composed property object of apartment unit entity");
			}
		}
	}
}
