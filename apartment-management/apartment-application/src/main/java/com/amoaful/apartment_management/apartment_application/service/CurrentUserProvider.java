package com.amoaful.apartment_management.apartment_application.service;

import java.util.UUID;

/**
 * Service for Providing the Identifier of the Currently Logged-in User
 * 
 * @author Emmanuel Enchill
 */
public interface CurrentUserProvider {
	UUID getCurrentUserId();
}
