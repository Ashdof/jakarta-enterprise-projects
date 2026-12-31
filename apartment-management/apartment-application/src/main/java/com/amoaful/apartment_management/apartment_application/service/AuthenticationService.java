package com.amoaful.apartment_management.apartment_application.service;

import com.amoaful.apartment_management.apartment_application.records.user.UserAccountLoginRequest;

import jakarta.security.enterprise.AuthenticationStatus;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Service Interface for Authenticating Users
 * 
 * @author Emmanuel Enchill
 */
public interface AuthenticationService {
	AuthenticationStatus authenticate(UserAccountLoginRequest request, HttpServletRequest httpRequest, HttpServletResponse httpResponse);
	void logout(HttpServletRequest httpRequest);
}
