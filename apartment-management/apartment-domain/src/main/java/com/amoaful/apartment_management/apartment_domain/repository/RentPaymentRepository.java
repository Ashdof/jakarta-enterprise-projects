package com.amoaful.apartment_management.apartment_domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.RentPayment;

/**
 * Repository Interface for {@link RentPayment} Entity
 * 
 * @author Emmanuel Enchill
 */
public interface RentPaymentRepository {
	RentPayment persist(RentPayment entity);
	RentPayment modify(RentPayment entity);

	List<RentPayment> retrieveAll();
	List<RentPayment> retrieveAllByRentObligation(UUID obligationId);

	Optional<RentPayment> retrieveById(UUID id);
}
