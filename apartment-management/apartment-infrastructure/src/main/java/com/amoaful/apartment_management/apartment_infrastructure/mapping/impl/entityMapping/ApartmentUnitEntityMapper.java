package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.entityMapping;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.ApartmentUnit;
import com.amoaful.apartment_management.apartment_infrastructure.entity.ApartmentUnitEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link EntityMaper} Interface for Mapping {@link ApartmentUnit} to 
 * {@link ApartmentUnitEntity} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class ApartmentUnitEntityMapper implements EntityMapper<ApartmentUnitEntity, ApartmentUnit> {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApartmentUnitEntityMapper.class);
	
	private final PropertyEntityMapper propertyMapper;
	
	@Inject
	public ApartmentUnitEntityMapper(PropertyEntityMapper propertyMapper) {
		this.propertyMapper = Objects.requireNonNull(propertyMapper, "Entity mapper for property must not be null");
	}

	@Override
	public ApartmentUnitEntity toEntity(ApartmentUnit domain) {
		LOGGER.info("Map a single apartment unit domain object to its persistence context object");
		
		if (ParseUtil.isStrictNullOrBlank(domain)) {
			LOGGER.error("The apartment unit domain object to map to its persistence context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		ApartmentUnitEntity entity = new ApartmentUnitEntity();
		
		entity.setId(domain.getId());
		
		if (domain.isActive() != null) {
			entity.setActive(domain.isActive());
		}

		if (!ParseUtil.isStrictNullOrBlank(domain.getProperty())) {
			PropertyEntity prop = propertyMapper.toEntity(domain.getProperty());
			entity.setProperty(prop);
		}
		
		if (domain.getUnitType() != null) {
			entity.setUnitType(domain.getUnitType());
		}
		
		if (!ParseUtil.isNullOrBlank(domain.getUnitNumber())) {
			entity.setUnitNumber(domain.getUnitNumber());
		}
		if (domain.getFloorNumber() != null) {
			entity.setFloorNumber(domain.getFloorNumber());
		}
		if (domain.getBedroomCount() != null) {
			entity.setBedroomCount(domain.getBedroomCount());
		}
		if (domain.getBathroomCount() != null) {
			entity.setBathroomCount(domain.getBathroomCount());
		}
		if (domain.getFloorArea() != null) {
			entity.setFloorArea(domain.getFloorArea());
		}
		if (domain.getMonthlyRent() != null) {
			entity.setMonthlyRent(domain.getMonthlyRent());
		}
		if (domain.getStatusType() != null) {
			entity.setStatusType(domain.getStatusType());
		}
		if (!ParseUtil.isNullOrBlank(domain.getDescription())) {
			entity.setDescription(domain.getDescription());
		}
		if (domain.getCreatedAt() != null) {
			entity.setCreatedAt(domain.getCreatedAt());
		}
		if (domain.getUpdatedAt() != null) {
			entity.setUpdatedAt(domain.getUpdatedAt());
		}
		if (domain.getCreatedBy() != null) {
			entity.setCreatedBy(domain.getCreatedBy());
		}
		if (domain.getUpdatedBy() != null) {
			entity.setUpdatedBy(domain.getUpdatedBy());
		}

		LOGGER.info("Mapped a single apartment unit domain object to its persistence context object");
		return entity;
	}

	@Override
	public List<ApartmentUnitEntity> toEntityList(List<ApartmentUnit> domainList) {
		LOGGER.info("Map a collection of apartment unit domain objects to their persistence context objects");

		if (ParseUtil.isNullOrBlank(domainList)) {
			LOGGER.error("The apartment unit domain objects to map to their persistence context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<ApartmentUnitEntity> entityList = domainList.stream()
				.map(domain -> {
					ApartmentUnitEntity entity = new ApartmentUnitEntity();
					
					entity.setId(domain.getId());
					entity.setActive(domain.isActive());
					
					if (!ParseUtil.isStrictNullOrBlank(domain.getProperty())) {
						PropertyEntity prop = propertyMapper.toEntity(domain.getProperty());
						entity.setProperty(prop);
					}
					
					if (domain.getUnitType() != null) {
						entity.setUnitType(domain.getUnitType());
					}
					
					if (!ParseUtil.isNullOrBlank(domain.getUnitNumber())) {
						entity.setUnitNumber(domain.getUnitNumber());
					}
					if (domain.getFloorNumber() != null) {
						entity.setFloorNumber(domain.getFloorNumber());
					}
					if (domain.getBedroomCount() != null) {
						entity.setBedroomCount(domain.getBedroomCount());
					}
					if (domain.getBathroomCount() != null) {
						entity.setBathroomCount(domain.getBathroomCount());
					}
					if (domain.getFloorArea() != null) {
						entity.setFloorArea(domain.getFloorArea());
					}
					if (domain.getMonthlyRent() != null) {
						entity.setMonthlyRent(domain.getMonthlyRent());
					}
					if (domain.getStatusType() != null) {
						entity.setStatusType(domain.getStatusType());
					}
					if (!ParseUtil.isNullOrBlank(domain.getDescription())) {
						entity.setDescription(domain.getDescription());
					}
					if (domain.getCreatedAt() != null) {
						entity.setCreatedAt(domain.getCreatedAt());
					}
					if (domain.getUpdatedAt() != null) {
						entity.setUpdatedAt(domain.getUpdatedAt());
					}
					if (domain.getCreatedBy() != null) {
						entity.setCreatedBy(domain.getCreatedBy());
					}
					if (domain.getUpdatedBy() != null) {
						entity.setUpdatedBy(domain.getUpdatedBy());
					}
					return entity;
				}).toList();

		LOGGER.info("Mapped a collection of apartment unit domain objects to their persistence context objects");
		return entityList;
	}
}
