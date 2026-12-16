package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.PropertySingleMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link PropertySingleMapper} Interface
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class PropertySingleMapperImpl implements PropertySingleMapper {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(PropertySingleMapperImpl.class);

	@Override
	public Property toDomain(PropertyEntity entity) {
		LOGGER.info("Map a single persistence property entity to domain entity");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The property entity to map to its domain context entity is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}

		Property obj = Property.entityBuilder(
					entity.getCode(), 
					entity.getName(), 
					entity.getType(), 
					entity.getAddress(), 
					entity.getCountry(), 
					entity.getRegion(), 
					entity.getCity(), 
					entity.getTotalFloors())
				.active(entity.isActive())
				.createdBy(entity.getCreatedBy())
				.updatedBy(entity.getUpdatedBy())
				.description(entity.getDescription())
				.build();
		
		LOGGER.info("Mapped a single persistence property entity to its domain entity");
		return obj;
	}

	@Override
	public PropertyEntity toEntity(Property entity) {
		LOGGER.info("Map a single property domain entity to its persistence entity");

		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The property domain entity to map to its persistence context entity is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		PropertyEntity obj = new PropertyEntity();
		obj.setId(entity.getId());
		obj.setCode(entity.getCode());
		obj.setName(entity.getName());
		obj.setType(entity.getType());
		obj.setAddress(entity.getAddress());
		obj.setCountry(entity.getCountry());
		obj.setRegion(entity.getRegion());
		obj.setCity(entity.getCity());
		obj.setTotalFloors(entity.getTotalFloors());
		obj.setCreatedAt(entity.getCreatedAt());
		if (!ParseUtil.isNullOrBlank(entity.getDescription())) {
			obj.setDescription(entity.getDescription());
		}
		if (entity.getUpdatedAt() != null) {
			obj.setUpdatedAt(entity.getUpdatedAt());
		}
		if (entity.getCreatedBy() != null) {
			obj.setCreatedBy(entity.getCreatedBy());
		}
		if (entity.getUpdatedBy() != null) {
			obj.setUpdatedBy(entity.getUpdatedBy());
		}

		LOGGER.info("Mapped a single domain property persistence entity to its persistence entity");
		return obj;
	}

}
