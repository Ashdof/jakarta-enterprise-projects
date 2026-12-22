package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.domainMapping;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.ApartmentUnit;
import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_infrastructure.entity.ApartmentUnitEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link DomainMapper} Interface for Mapping {@link ApartmentUnitEntity} to 
 * {@link ApartmentUnit} Object
 * 
 *  @author Emmanuel Enchill
 */
@ApplicationScoped
public class ApartmentUnitDomainMapper implements DomainMapper<ApartmentUnit, ApartmentUnitEntity> {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApartmentUnitDomainMapper.class);
	
	private final PropertyDomainMapper propertyMapper;
	
	@Inject
	public ApartmentUnitDomainMapper(PropertyDomainMapper propertyMapper) {
		this.propertyMapper = Objects.requireNonNull(propertyMapper, "Domain mapper for property must not be null");
	}

	@Override
	public ApartmentUnit toDomain(ApartmentUnitEntity entity) {
		LOGGER.info("Map a single persistence apartment unit entity object to its domain context object");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The persistence apartment unit entity object to map to its domain context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		Property property = propertyMapper.toDomain(entity.getProperty());

		ApartmentUnit obj = ApartmentUnit.entityBuilder(
					property, 
					entity.getUnitType(), 
					entity.getUnitNumber(), 
					entity.getFloorNumber(), 
					entity.getBedroomCount(), 
					entity.getBathroomCount(), 
					entity.getFloorArea(), 
					entity.getMonthlyRent(), 
					entity.getStatusType())
				.id(entity.getId())
				.active(entity.isActive())
				.createdAt(entity.getCreatedAt())
				.createdBy(entity.getCreatedBy())
				.updatedAt(entity.getUpdatedAt())
				.updatedBy(entity.getUpdatedBy())
				.description(entity.getDescription())
				.build();
		
		LOGGER.info("Mapped a single persistence apartment unit entity object to its domain context object");
		return obj;
	}

	@Override
	public List<ApartmentUnit> toDomainList(List<ApartmentUnitEntity> entityList) {
		LOGGER.info("Map collection of persistence apartment unit entity objects to their domain context objects.");

		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The persistence apartment unit entity objects to map to their domain context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}

		List<ApartmentUnit> objList = entityList.stream()
				.filter(Objects::nonNull)
				.map(entity -> {
					Property property = propertyMapper.toDomain(entity.getProperty());
					ApartmentUnit obj = ApartmentUnit.entityBuilder(
							property, 
							entity.getUnitType(), 
							entity.getUnitNumber(), 
							entity.getFloorNumber(), 
							entity.getBedroomCount(), 
							entity.getBathroomCount(), 
							entity.getFloorArea(), 
							entity.getMonthlyRent(), 
							entity.getStatusType())
						.id(entity.getId())
						.active(entity.isActive())
						.createdAt(entity.getCreatedAt())
						.createdBy(entity.getCreatedBy())
						.updatedAt(entity.getUpdatedAt())
						.updatedBy(entity.getUpdatedBy())
						.description(entity.getDescription())
						.build();
					return obj;
				}).toList();

		LOGGER.info("Mapped collection of persistence apartment unit entity objects to their domain context objects");
		return objList;
	}
}
