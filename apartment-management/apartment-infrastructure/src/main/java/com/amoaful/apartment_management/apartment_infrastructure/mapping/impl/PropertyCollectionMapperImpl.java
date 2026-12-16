package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.PropertyCollectionMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link PropertyCollectionMapper} Interface
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped 
public class PropertyCollectionMapperImpl implements PropertyCollectionMapper {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(PropertyCollectionMapperImpl.class);

	@Override
	public List<Property> toDomainList(List<PropertyEntity> entityList) {
		LOGGER.info("Map collection of persistence property entities to their domain entities");

		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The persistence property entities to map to their domain context entities are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}

		List<Property> objList = entityList.stream()
				.map(entity -> {
					return Property.entityBuilder(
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
				}).toList();
		
		LOGGER.info("Mapped collection of persistence property entities to their domain entities");
		return objList;
	}

	@Override
	public List<PropertyEntity> toEntityList(List<Property> entityList) {
		LOGGER.info("Map collection of domain property entities to their persistence entities");
		
		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The domain property entities to map to their persistence context entities are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<PropertyEntity> objList = entityList.stream()
				.map(entity -> {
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

					return obj;
				}).toList();

		LOGGER.info("Mapped collection of domain property entities to their persistence entities");
		return objList;
	}

}
