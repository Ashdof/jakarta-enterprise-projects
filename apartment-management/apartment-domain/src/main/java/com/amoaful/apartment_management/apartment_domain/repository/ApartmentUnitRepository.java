package com.amoaful.apartment_management.apartment_domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.ApartmentUnit;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentUnitType;

/**
 * Repository Interface for {@link ApartmentUnit} Entity
 * 
 * @author Emmanuel Enchill
 */
public interface ApartmentUnitRepository {
	ApartmentUnit persist(ApartmentUnit entity);
	ApartmentUnit modify(ApartmentUnit entity);
	
	List<ApartmentUnit> retrieveAll();
	List<ApartmentUnit> retrieveAllByProperty(UUID propertyId);
	List<ApartmentUnit> retrieveAllByApartmentUnitType(ApartmentUnitType type);

	Optional<ApartmentUnit> retrieveById(UUID id);
}
