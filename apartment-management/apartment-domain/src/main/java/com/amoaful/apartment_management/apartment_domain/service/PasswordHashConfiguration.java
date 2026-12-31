package com.amoaful.apartment_management.apartment_domain.service;

/**
 * Interface for Password Hashing Configuration
 * 
 * @author Emmanuel Enchill
 */
public interface PasswordHashConfiguration {
	void initialize();
	String generate(char[] password);
	boolean verify(char[] password, String encodedHash);
}
