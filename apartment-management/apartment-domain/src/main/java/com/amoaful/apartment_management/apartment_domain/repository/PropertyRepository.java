package com.amoaful.apartment_management.apartment_domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;

/**
 * Repository Interface for {@link Property} Entity
 * 
 * @author Emmanuel Enchill
 */
public interface PropertyRepository {
	Property persist(Property entity);
	Property modify(Property entity);

	List<Property> retrieveAll();
	List<Property> retrieveAllByType(ApartmentType type);

	Optional<Property> retrieveById(UUID id);
}
