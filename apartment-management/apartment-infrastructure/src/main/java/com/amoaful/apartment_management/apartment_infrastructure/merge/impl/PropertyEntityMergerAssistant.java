package com.amoaful.apartment_management.apartment_infrastructure.merge.impl;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

/**
 * Implementation of {@link EntityMergerAssistant} Interface for {@link PropertyEntity} Entity
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped 
public class PropertyEntityMergerAssistant implements EntityMergerAssistant<PropertyEntity, Property> {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(PropertyEntityMergerAssistant.class);

	@Override
	public void merge(PropertyEntity target, Property source, EntityManager entityManager) {
		if (ParseUtil.isStrictNullOrBlank(source) || ParseUtil.isStrictNullOrBlank(target)) {
			LOGGER.error("The source or target property entity object to merge is invalid.");
			throw new IllegalArgumentException("Something went wrong. Please contact support.");
        }
		
		if (!ParseUtil.isNullOrBlank(source.getCode()) && !Objects.equals(source.getCode(),  target.getCode())) {
			target.setCode(source.getCode());
			LOGGER.info("Update code of property entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getName()) && !Objects.equals(source.getName(),  target.getName())) {
			target.setName(source.getName());
			LOGGER.info("Update name of property entity");
		}
		
		if (source.getType() != null && !Objects.equals(source.getType(),  target.getType())) {
			target.setType(source.getType());
			LOGGER.info("Update apartment type of property entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getAddress()) && !Objects.equals(source.getAddress(),  target.getAddress())) {
			target.setAddress(source.getAddress());
			LOGGER.info("Update address of property entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getCountry()) && !Objects.equals(source.getCountry(),  target.getCountry())) {
			target.setCountry(source.getCountry());
			LOGGER.info("Update country of property entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getRegion()) && !Objects.equals(source.getRegion(),  target.getRegion())) {
			target.setRegion(source.getRegion());
			LOGGER.info("Update region of property entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getCity()) && !Objects.equals(source.getCity(),  target.getCity())) {
			target.setCity(source.getCity());
			LOGGER.info("Update city of property entity");
		}
		
		if (source.getTotalFloors() != null && !Objects.equals(source.getTotalFloors(),  target.getTotalFloors())) {
			target.setTotalFloors(source.getTotalFloors());
			LOGGER.info("Update total floors of property entity");
		}

		if (!ParseUtil.isNullOrBlank(source.getDescription()) && !Objects.equals(source.getDescription(),  target.getDescription())) {
			target.setDescription(source.getDescription());
			LOGGER.info("Update description of property entity");
		}
		
		if (source.isActive() != null && !Objects.equals(source.isActive(),  target.isActive())) {
			target.setActive(source.isActive());
			LOGGER.info("Update active status of property entity");
		}
		
		if (source.getUpdatedBy() != null && !Objects.equals(source.getUpdatedBy(),  target.getUpdatedBy())) {
			target.setUpdatedBy(source.getUpdatedBy());
			LOGGER.info("Update updated-by of property entity");
		}
	}

}
