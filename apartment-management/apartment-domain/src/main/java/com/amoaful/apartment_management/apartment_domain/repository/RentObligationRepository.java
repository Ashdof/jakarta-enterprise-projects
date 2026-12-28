package com.amoaful.apartment_management.apartment_domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.RentObligation;
import com.amoaful.apartment_management.apartment_shared.enums.status.RentStatusType;

/**
 * Repository Interface for {@link RentObligation} Entity
 * 
 * @author Emmanuel Enchill
 */
public interface RentObligationRepository {
	RentObligation persist(RentObligation entity);
	RentObligation modify(RentObligation entity);
	
	List<RentObligation> retrieveAll();
	List<RentObligation> retrieveAllByLease(UUID leaseId);
	List<RentObligation> retrieveAllByStatus(RentStatusType type);

	Optional<RentObligation> retrieveById(UUID id);
}
