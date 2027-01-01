package com.amoaful.apartment_management.apartment_application.mapper_impl.property;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_application.mapper.ResponseMapper;
import com.amoaful.apartment_management.apartment_application.records.property.PropertyResponse;
import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link ResponseMapper} Interface for Mapping {@link Property} Domain Entity to 
 * {@link PropertyResponse} Record
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class PropertyResponseMapper implements ResponseMapper<Property, PropertyResponse> {

	private static final Logger LOGGER = LoggerFactory.getLogger(PropertyResponseMapper.class);

	@Override
	public PropertyResponse toResponse(Property entity) {
		LOGGER.info("Map a property domain entity to property-response record");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The property domain entity to map to property response record object is null");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		LocalDate dateCreated = null, dateUpdated = null;
		LocalTime timeCreated = null, timeUpdated = null;

		if (entity.getCreatedAt() != null) {
			dateCreated = entity.getCreatedAt().toLocalDate();
			timeCreated = entity.getCreatedAt().toLocalTime();
		}
		
		if (entity.getUpdatedAt() != null) {
			dateUpdated = entity.getUpdatedAt().toLocalDate();
			timeUpdated = entity.getUpdatedAt().toLocalTime();
		}

		PropertyResponse response = new PropertyResponse(
				entity.getId(), entity.getCode(), entity.getName(), entity.getType().getLabel(), entity.getAddress(), entity.getCountry(),
				entity.getRegion(), entity.getCity(), entity.getTotalFloors(), entity.getDescription(), dateCreated, timeCreated,
				dateUpdated, timeUpdated, entity.isActive(), entity.getCreatedBy(), entity.getUpdatedBy());
		
		LOGGER.info("Mapped a property domain entity to property-response record");
		return response;
	}

	@Override
	public List<PropertyResponse> toResponseList(List<Property> entityList) {
		LOGGER.info("Map a domain entity to property-response record");
		
		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The collection of property domain entity objects to map to collection of property response record objects is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<PropertyResponse> responseList = entityList.stream()
				.map(entity -> {
					LocalDate dateCreated = null, dateUpdated = null;
					LocalTime timeCreated = null, timeUpdated = null;

					if (entity.getCreatedAt() != null) {
						dateCreated = entity.getCreatedAt().toLocalDate();
						timeCreated = entity.getCreatedAt().toLocalTime();
					}

					if (entity.getUpdatedAt() != null) {
						dateUpdated = entity.getUpdatedAt().toLocalDate();
						timeUpdated = entity.getUpdatedAt().toLocalTime();
					}

					PropertyResponse response = new PropertyResponse(
							entity.getId(), entity.getCode(), entity.getName(), entity.getType().getLabel(), entity.getAddress(), entity.getCountry(),
							entity.getRegion(), entity.getCity(), entity.getTotalFloors(), entity.getDescription(), dateCreated, timeCreated,
							dateUpdated, timeUpdated, entity.isActive(), entity.getCreatedBy(), entity.getUpdatedBy());
					return response;
				}).toList();
		
		LOGGER.info("Mapped collection of property domain entity objects to collection of property-response record objects");
		return responseList;
	}
}
