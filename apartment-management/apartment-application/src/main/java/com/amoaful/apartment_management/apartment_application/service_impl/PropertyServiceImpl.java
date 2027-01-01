package com.amoaful.apartment_management.apartment_application.service_impl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_application.mapper.RequestMapper;
import com.amoaful.apartment_management.apartment_application.mapper.ResponseMapper;
import com.amoaful.apartment_management.apartment_application.records.property.PropertyCreateRequest;
import com.amoaful.apartment_management.apartment_application.records.property.PropertyResponse;
import com.amoaful.apartment_management.apartment_application.records.property.PropertyUpdateRequest;
import com.amoaful.apartment_management.apartment_application.service.CurrentUserProvider;
import com.amoaful.apartment_management.apartment_application.service.PropertyService;
import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_domain.repository.PropertyRepository;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link PropertyService} Interface
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class PropertyServiceImpl implements PropertyService {

	private final PropertyRepository repository;
	private final CurrentUserProvider userProvider;
	
	private final RequestMapper<Property, PropertyCreateRequest> createMapper;
	private final RequestMapper<Property, PropertyUpdateRequest> updateMapper;
	private final ResponseMapper<Property, PropertyResponse> responseMapper;
	
	@Inject
	public PropertyServiceImpl(PropertyRepository repository, CurrentUserProvider userProvider, RequestMapper<Property, PropertyCreateRequest> createMapper, 
			RequestMapper<Property, PropertyUpdateRequest> updateMapper, ResponseMapper<Property, PropertyResponse> responseMapper) {

		this.repository = Objects.requireNonNull(repository, "Repository for property cannot be null");
		this.userProvider = Objects.requireNonNull(userProvider, "Current user provider utility cannot be null");
		
		this.createMapper = Objects.requireNonNull(createMapper, "Create mapper for property cannot be null");
		this.updateMapper = Objects.requireNonNull(updateMapper, "Update mapper for property cannot be null");
		this.responseMapper = Objects.requireNonNull(responseMapper, "Response mapper for property cannot be null");
	}
	
	public PropertyServiceImpl() {
		this.repository = null;
		this.userProvider = null;
		this.createMapper = null;
		this.updateMapper = null;
		this.responseMapper = null;
	}

	@Override
	public PropertyResponse save(PropertyCreateRequest request) {
		Property property = createMapper.toEntity(request);
		UUID userId = userProvider.getCurrentUserId();
		property.setCreatedBy(userId);
		Property entity = this.repository.persist(property);
		return responseMapper.toResponse(entity);
	}

	@Override
	public PropertyResponse update(PropertyUpdateRequest request) {
		Property property = updateMapper.toEntity(request);
		UUID userId = userProvider.getCurrentUserId();
		property.setUpdatedBy(userId);
		Property entity = this.repository.modify(property);
		return responseMapper.toResponse(entity);
	}

	@Override
	public List<PropertyResponse> fetchAll() {
		return this.repository.retrieveAll().stream()
				.filter(Objects::nonNull)
				.map(responseMapper::toResponse)
				.toList();
	}

	@Override
	public List<PropertyResponse> fetchAllByType(ApartmentType type) {
		return this.repository.retrieveAllByType(type).stream()
				.filter(Objects::nonNull)
				.map(responseMapper::toResponse)
				.toList();
	}

	@Override
	public PropertyResponse fetchAllBy(UUID id) {
		return this.repository.retrieveById(id)
				.filter(Objects::nonNull)
				.map(responseMapper::toResponse)
				.orElse(null);
	}
}
