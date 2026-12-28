package com.amoaful.apartment_management.apartment_domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.Tenant;

/**
 * Repository Interface for {@link Tenant} Entity
 * 
 * @author Emmanuel Enchill
 */
public interface TenantRepository {
	Tenant persist(Tenant entity);
	Tenant modify(Tenant entity);
	
	List<Tenant> retrieveAll();

	Optional<Tenant> retrieveById(UUID id);
}
