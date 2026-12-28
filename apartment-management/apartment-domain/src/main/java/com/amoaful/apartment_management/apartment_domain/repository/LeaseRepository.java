package com.amoaful.apartment_management.apartment_domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.Lease;

/**
 * Repository Interface for {@link Lease} Entity
 * 
 * @author Emmanuel Enchill 
 */
public interface LeaseRepository {
	Lease persist(Lease entity);
	Lease modify(Lease entity);
	
	List<Lease> retrieveAll();
	List<Lease> retrieveAllByTenant(UUID tenantId);

	Optional<Lease> retrieveById(UUID id);
}
