package com.amoaful.apartment_management.apartment_infrastructure.security;

import java.util.Map;
import java.util.Objects;

import com.amoaful.apartment_management.apartment_domain.service.PasswordHashConfiguration;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;

/**
 * Implementation of {@link PasswordHashConfiguration} Interface
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class PasswordHashConfigurationImpl implements PasswordHashConfiguration {

	private final Pbkdf2PasswordHash passwordHash;
	
	@Inject
	public PasswordHashConfigurationImpl(Pbkdf2PasswordHash passwordHash) {
		this.passwordHash = Objects.requireNonNull(passwordHash, "Jakarta Pbkdf2PasswordHash must not be null");
	}
	
	public PasswordHashConfigurationImpl() {
		this.passwordHash = null;
	}

	@Override
	@PostConstruct
	public void initialize() {
		passwordHash.initialize(Map.of(
				"Pbkdf2PasswordHash.Algorithm", "PBKDF2WithHmacSHA256",
				"Pbkdf2PasswordHash.Iterations", "600000",
				"Pbkdf2PasswordHash.SaltSizeBytes", "32",
				"Pbkdf2PasswordHash.KeySizeBytes", "32"
			)
		);
	}
	
	@Override
	public String generate(char[] password) {
        return passwordHash.generate(password);
    }

	@Override
    public boolean verify(char[] password, String encodedHash) {
        return passwordHash.verify(password, encodedHash);
    }
}
