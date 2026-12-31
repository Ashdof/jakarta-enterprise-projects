package com.amoaful.apartment_management.apartment_application.service_impl;

import java.util.Objects;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_application.service.CurrentUserProvider;
import com.amoaful.apartment_management.apartment_domain.repository.UserAccountRepository;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.security.enterprise.SecurityContext;

/**
 * Implementation of {@link CurrentUserProvider} Interface
 * 
 * @author Emmanuel Enchill
 */
@RequestScoped
public class CurrentUserProviderImpl implements CurrentUserProvider {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(CurrentUserProviderImpl.class);

	private final SecurityContext securityContext;
	private final UserAccountRepository repository;
	
	@Inject
	public CurrentUserProviderImpl(SecurityContext securityContext, UserAccountRepository repository) {
		this.securityContext = Objects.requireNonNull(securityContext, "Jakarta security context must not be null");
		this.repository = Objects.requireNonNull(repository, "Repository for user account must not be null");
	}
	
	@Override
	public UUID getCurrentUserId() {
		LOGGER.info("Get the identity of the currently logged-in user account object");
		
		var principal = securityContext.getCallerPrincipal();
		if (principal == null) {
			LOGGER.info("Getting the identity of the currently logged-in user account object failed due to invalid caller principal "
					+ "from jakarta security context");
			throw new IllegalStateException("No authenticated user found");
		}
		
		String email = principal.getName();
		if (ParseUtil.isNullOrBlank(email)) {
			LOGGER.info("Getting the identity of the currently logged-in user account object failed due to invalid email address from "
					+ "jakarta security context principal object");
			throw new IllegalStateException("No authenticated user found");
		}
		
		UUID userId = repository.retrieveIdByEmail(email).orElse(null);
		if (userId == null) {
			LOGGER.info("Getting the identity of the currently logged-in user account object failed due to invalid user object identity");
			throw new IllegalStateException("No authenticated user found");
		}

		LOGGER.info("Got the identity of the currently logged-in user account object");
		return userId;
	}
}
