package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.domainMapping;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link DomainMapper} Interface for Mapping {@link PropertyEntity} to 
 * {@link Property} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class PropertyDomainMapper implements DomainMapper<Property, PropertyEntity> {

	private static final Logger LOGGER = LoggerFactory.getLogger(PropertyDomainMapper.class);

	@Override
	public Property toDomain(PropertyEntity entity) {
		LOGGER.info("Map a single persistence property entity object to domain object");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The persistence property entity object to map to its domain context object is invalid");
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
				.createdAt(entity.getCreatedAt())
				.createdBy(entity.getCreatedBy())
				.updatedAt(entity.getUpdatedAt())
				.updatedBy(entity.getUpdatedBy())
				.description(entity.getDescription())
				.build();
		
		LOGGER.info("Mapped a single persistence property entity object to its domain object");
		return obj;
	}

	@Override
	public List<Property> toDomainList(List<PropertyEntity> entityList) {
		LOGGER.info("Map collection of persistence property entity objects to their domain objects");

		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The persistence property entity objects to map to their domain context objects are invalid");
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
						.createdAt(entity.getCreatedAt())
						.createdBy(entity.getCreatedBy())
						.updatedAt(entity.getUpdatedAt())
						.updatedBy(entity.getUpdatedBy())
						.description(entity.getDescription())
						.build();
				}).toList();
		
		LOGGER.info("Mapped collection of persistence property entity objects to their domain objects");
		return objList;
	}
}
