package com.amoaful.apartment_management.apartment_application.mapper_impl;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_application.mapper.RequestMapper;
import com.amoaful.apartment_management.apartment_application.records.property.PropertyUpdateRequest;
import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link RequestMapper} Interface for Mapping {@link PropertyUpdateRequest} Record 
 * to {@link Property} Entity
 * 
 *  @author Emmanuel Enchill
 */
@ApplicationScoped
public class PropertyUpateRequestMapper implements RequestMapper<Property, PropertyUpdateRequest> {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(PropertyUpateRequestMapper.class);

	@Override
	public Property toEntity(PropertyUpdateRequest request) {
		LOGGER.info("Map a property-update-request record to domain entity");

		if (request == null) {
			LOGGER.error("The property-update-request record to map to domain entity is null");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		Property entity = new Property();
		
		if (!ParseUtil.isNullOrBlank(request.code())) {
			String code = request.code().trim().toLowerCase(Locale.ROOT);
			entity.setCode(code); 
		}
		
		if (!ParseUtil.isNullOrBlank(request.name())) {
			String name = request.name().trim().toLowerCase(Locale.ROOT);
			entity.setName(name);
		}
		
		if (!ParseUtil.isNullOrBlank(request.type())) {
			String type = request.type().trim().toLowerCase(Locale.ROOT);
			ApartmentType propertyType = ApartmentType.fromLabel(type)
					.orElseThrow(() -> {
						LOGGER.error("No apartment type available for the provided type: " + type);
						throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
					});
			entity.setType(propertyType);
		}
		
		if (!ParseUtil.isNullOrBlank(request.address())) {
			String address = request.address().trim().toLowerCase(Locale.ROOT);
			entity.setAddress(address);
		}
		
		if (!ParseUtil.isNullOrBlank(request.country())) {
			String country = request.country().trim().toLowerCase(Locale.ROOT);
			entity.setCountry(country);
		}
		
		if (!ParseUtil.isNullOrBlank(request.region())) {
			String region = request.region().trim().toLowerCase(Locale.ROOT);
			entity.setRegion(region);
		}
		
		if (!ParseUtil.isNullOrBlank(request.city())) {
			String city = request.city().trim().toLowerCase(Locale.ROOT);
			entity.setCity(city);
		}
		
		if (!ParseUtil.isNullOrBlank(request.description())) {
			String description = request.description().trim().toLowerCase(Locale.ROOT);
			entity.setDescription(description);
		}
		
		if (request.totalFloors() != null || request.totalFloors() > 0) {
			entity.setTotalFloors(request.totalFloors());
		}
		
		entity.setId(request.id());
		entity.setActive(request.active());
		entity.setUpdatedBy(request.updatedBy());

		LOGGER.info("Mapped a property-update-request record to domain entity");
		return entity;
	}

	@Override
	public List<Property> toEntityList(List<PropertyUpdateRequest> requestList) {
		LOGGER.info("Map collection of property-update-request record objects to collection of domain entity objects");
		
		if (ParseUtil.isNullOrBlank(requestList)) {
			LOGGER.error("The collection of property-update-request record objects to map to domain entity objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<Property> entityList = requestList.stream()
				.map(request -> {
					Property entity = new Property();

					if (!ParseUtil.isNullOrBlank(request.code())) {
						String code = request.code().trim().toLowerCase(Locale.ROOT);
						entity.setCode(code); 
					}
					
					if (!ParseUtil.isNullOrBlank(request.name())) {
						String name = request.name().trim().toLowerCase(Locale.ROOT);
						entity.setName(name);
					}
					
					if (!ParseUtil.isNullOrBlank(request.type())) {
						String type = request.type().trim().toLowerCase(Locale.ROOT);
						ApartmentType propertyType = ApartmentType.fromLabel(type)
								.orElseThrow(() -> {
									LOGGER.error("No apartment type available for the provided type: " + type);
									throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
								});
						entity.setType(propertyType);
					}
					
					if (!ParseUtil.isNullOrBlank(request.address())) {
						String address = request.address().trim().toLowerCase(Locale.ROOT);
						entity.setAddress(address);
					}
					
					if (!ParseUtil.isNullOrBlank(request.country())) {
						String country = request.country().trim().toLowerCase(Locale.ROOT);
						entity.setCountry(country);
					}
					
					if (!ParseUtil.isNullOrBlank(request.region())) {
						String region = request.region().trim().toLowerCase(Locale.ROOT);
						entity.setRegion(region);
					}
					
					if (!ParseUtil.isNullOrBlank(request.city())) {
						String city = request.city().trim().toLowerCase(Locale.ROOT);
						entity.setCity(city);
					}
					
					if (!ParseUtil.isNullOrBlank(request.description())) {
						String description = request.description().trim().toLowerCase(Locale.ROOT);
						entity.setDescription(description);
					}
					
					if (request.totalFloors() != null || request.totalFloors() > 0) {
						entity.setTotalFloors(request.totalFloors());
					}
					
					entity.setId(request.id());
					entity.setActive(request.active());
					entity.setUpdatedBy(request.updatedBy());
					return entity;
				}).toList();

		LOGGER.info("Mapped collection of property-upate-request record objects to collection of domain entity objects");
		return entityList;
	}

}
