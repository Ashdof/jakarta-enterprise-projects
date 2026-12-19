package com.amoaful.apartment_management.apartment_application.mapper_impl;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_application.mapper.RequestMapper;
import com.amoaful.apartment_management.apartment_application.records.property.PropertyCreateRequest;
import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link RequestMapper} Interface for Mapping {@link PropertyCreateRequest} Record 
 * to {@link Property} Entity
 * 
 *  @author Emmanuel Enchill
 */
@ApplicationScoped
public class PropertyCreateRequestMapper implements RequestMapper<Property, PropertyCreateRequest> {

	private static final Logger LOGGER = LoggerFactory.getLogger(PropertyCreateRequestMapper.class);

	@Override
	public Property toEntity(PropertyCreateRequest request) {
		LOGGER.info("Map a property-create-request record to domain entity");
		
		if (request == null) {
			LOGGER.error("The property-create-request record to map to domain entity is null");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		String code = request.code().trim().toLowerCase(Locale.ROOT);
		String name = request.name().trim().toLowerCase(Locale.ROOT);
		
		String type = request.type().trim().toLowerCase(Locale.ROOT);
		ApartmentType propertyType = ApartmentType.fromLabel(type)
				.orElseThrow(() -> {
					LOGGER.error("No apartment type available for the provided type: " + type);
					throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
				});
		
		String address = request.address().trim().toLowerCase(Locale.ROOT);
		String country = request.country().trim().toLowerCase(Locale.ROOT);
		String region = request.region().trim().toLowerCase(Locale.ROOT);
		String city = request.city().trim().toLowerCase(Locale.ROOT);
		String description = ParseUtil.isNullOrBlank(request.description()) ? 
				"" : request.description().trim().toLowerCase(Locale.ROOT);

		Property entity = Property.entityBuilder(code, name, propertyType, address, country, region, city, request.totalFloors())
			.createdBy(request.createdBy())
			.description(description)
			.build();

		LOGGER.info("Mapped a property-create-request record to domain entity");
		return entity;
	}

	@Override
	public List<Property> toEntityList(List<PropertyCreateRequest> requestList) {
		LOGGER.info("Map collection of property-create-request record objects to collection of domain entity objects");
		
		if (ParseUtil.isNullOrBlank(requestList)) {
			LOGGER.error("The collection of property-create-request record objects to map to domain entity objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<Property> entityList = requestList.stream()
				.map(request -> {
					String code = request.code().trim().toLowerCase(Locale.ROOT);
					String name = request.name().trim().toLowerCase(Locale.ROOT);
					
					String type = request.type().trim().toLowerCase(Locale.ROOT);
					ApartmentType propertyType = ApartmentType.fromLabel(type)
							.orElseThrow(() -> {
								LOGGER.error("No apartment type available for the provided type: " + type);
								throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
							});
					
					String address = request.address().trim().toLowerCase(Locale.ROOT);
					String country = request.country().trim().toLowerCase(Locale.ROOT);
					String region = request.region().trim().toLowerCase(Locale.ROOT);
					String city = request.city().trim().toLowerCase(Locale.ROOT);
					String description = ParseUtil.isNullOrBlank(request.description()) ? 
							"" : request.description().trim().toLowerCase(Locale.ROOT);

					return Property.entityBuilder(code, name, propertyType, address, country, region, city, request.totalFloors())
						.createdBy(request.createdBy())
						.description(description)
						.build();
				}).toList();

		LOGGER.info("Mapped collection of property-create-request record objects to collection of domain entity objects");
		return entityList;
	}

}
