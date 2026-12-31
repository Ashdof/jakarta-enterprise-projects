package com.amoaful.apartment_management.apartment_infrastructure.security;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.authentication.mechanism.http.CustomFormAuthenticationMechanismDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.LoginToContinue;

/**
 * Configuration for Jakarta Security
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
@CustomFormAuthenticationMechanismDefinition(
		loginToContinue = @LoginToContinue(
				loginPage = "/login",
				errorPage = "/login?error=true"
		)
)
public class JakartaSecurityConfiguration {
}
