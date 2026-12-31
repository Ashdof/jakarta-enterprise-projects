package com.amoaful.apartment_management.apartment_infrastructure.security;

import java.util.Objects;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_domain.repository.UserAccountRepository;
import com.amoaful.apartment_management.apartment_domain.service.PasswordHashConfiguration;
import com.amoaful.apartment_management.apartment_shared.enums.status.UserAccountStatusType;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.security.enterprise.credential.Credential;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.security.enterprise.identitystore.CredentialValidationResult;
import jakarta.security.enterprise.identitystore.IdentityStore;

/**
 * Implementation of {@link IdentityStore} for User Authentication Credential Validation
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class DatabaseIdentityStore implements IdentityStore {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseIdentityStore.class);

	private final PasswordHashConfiguration passwordConfig;
	private final UserAccountRepository repository;
	
	@Inject
	public DatabaseIdentityStore(PasswordHashConfiguration passwordConfig, UserAccountRepository reposity) {
		this.passwordConfig = Objects.requireNonNull(passwordConfig, "Configuration for password encoding must not be null");
		this.repository = Objects.requireNonNull(reposity, "Repository for user account must not be null");
	}
	
	public DatabaseIdentityStore() {
		this.passwordConfig = null;
		this.repository = null;
	}

	@Override
	public CredentialValidationResult validate(Credential credential) {
		LOGGER.info("Validating user credentials");
		
		if (!(credential instanceof UsernamePasswordCredential emailPassword)) {
			LOGGER.info("Validating user credentials failed. Credential is not a valid authentication object");
			return CredentialValidationResult.NOT_VALIDATED_RESULT;
		}

		var email = emailPassword.getCaller();
		if (ParseUtil.isNullOrBlank(email)) {
			LOGGER.info("Validating user credentials failed. Email address from credential object is invalid.");
			return CredentialValidationResult.INVALID_RESULT;
		}

		UserAccount user = repository.retrieveByEmail(email).orElse(null);
		if (ParseUtil.isStrictNullOrBlank(user)) {
			LOGGER.info("Validating user credentials failed due to invalid user object.");
			return CredentialValidationResult.INVALID_RESULT;
		}

		if (user.getStatus() != UserAccountStatusType.ACTIVE) {
			LOGGER.info("Validating user credentials failed. User account is currently inactive.");
			return CredentialValidationResult.INVALID_RESULT;
		}
		
		var password = emailPassword.getPassword().getValue();
		if (ParseUtil.isNullOrBlank(String.valueOf(password))) {
			LOGGER.info("Validating user credentials failed. Password from credential object is invalid.");
			return CredentialValidationResult.INVALID_RESULT;
		}
		
		if (!(passwordConfig.verify(password, user.getPassword()))) {
			LOGGER.info("Validating user credentials failed due to mismatched passwords.");
			return CredentialValidationResult.INVALID_RESULT;
		}

		LOGGER.info("Validated user credentials");

		return new CredentialValidationResult(
				email,
				Set.of(user.getUserRole().getRole().name())
		);
	}

	@Override
    public Set<ValidationType> validationTypes() {
        return Set.of(ValidationType.VALIDATE);
    }
}
