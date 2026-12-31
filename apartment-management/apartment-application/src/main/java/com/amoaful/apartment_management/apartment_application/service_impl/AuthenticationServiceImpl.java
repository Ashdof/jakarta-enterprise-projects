package com.amoaful.apartment_management.apartment_application.service_impl;

import java.util.Objects;

import com.amoaful.apartment_management.apartment_application.records.user.UserAccountLoginRequest;
import com.amoaful.apartment_management.apartment_application.service.AuthenticationService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.security.enterprise.AuthenticationStatus;
import jakarta.security.enterprise.SecurityContext;
import jakarta.security.enterprise.authentication.mechanism.http.AuthenticationParameters;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Implementation of {@link AuthenticationService} Interface
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class AuthenticationServiceImpl implements AuthenticationService {
	
	private final SecurityContext securityContext;
	
	@Inject
	public AuthenticationServiceImpl(SecurityContext securityContext) {
		this.securityContext = Objects.requireNonNull(securityContext, "Jakarta security context must not be null");
	}

	@Override
	public AuthenticationStatus authenticate(UserAccountLoginRequest request, HttpServletRequest httpRequest, 
			HttpServletResponse httpResponse) {

		var credential = new UsernamePasswordCredential(request.emailAddress(), request.password());
		return securityContext.authenticate(
				httpRequest, 
				httpResponse, 
				AuthenticationParameters.withParams().credential(credential)
		);
	}

	@Override
	public void logout(HttpServletRequest httpRequest) {
		try {
			httpRequest.logout();
		} catch (ServletException exception) {
			String message = "Attempt to terminate authentication failed." + "\n" + exception.getMessage() + "\n" + exception;
			throw new IllegalStateException(message);
		}
		
		var session = httpRequest.getSession(false);
		if (session != null) {
			session.invalidate();
		}
	}

}
