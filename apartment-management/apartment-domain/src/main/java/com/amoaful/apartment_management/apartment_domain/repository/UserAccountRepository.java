package com.amoaful.apartment_management.apartment_domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_domain.model.UserAccount;

/**
 * Repository Interface for {@link UserAccount} Entity
 * 
 * @author Emmanuel Enchill
 */
public interface UserAccountRepository {
	UserAccount persist(UserAccount entity);
	UserAccount modify(UserAccount entity);

	List<UserAccount> retrieveAll();

	Optional<UserAccount> retrieveById(UUID id);
	Optional<UserAccount> retrieveByEmail(String email);

	Optional<UUID> retrieveIdByEmail(String email);
}
