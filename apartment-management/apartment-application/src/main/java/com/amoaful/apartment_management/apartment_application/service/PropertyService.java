package com.amoaful.apartment_management.apartment_application.service;

import java.util.List;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_application.records.property.PropertyCreateRequest;
import com.amoaful.apartment_management.apartment_application.records.property.PropertyResponse;
import com.amoaful.apartment_management.apartment_application.records.property.PropertyUpdateRequest;
import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;

/**
 * Service Interface for {@link Property} Object
 * 
 * @author Emmanuel Enchill
 */
public interface PropertyService {
	PropertyResponse save(PropertyCreateRequest request);
	PropertyResponse update(PropertyUpdateRequest request);

	List<PropertyResponse> fetchAll();
	List<PropertyResponse> fetchAllByType(ApartmentType type);

	PropertyResponse fetchAllBy(UUID id);
}
