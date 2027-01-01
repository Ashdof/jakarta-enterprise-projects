package com.amoaful.apartment_management.apartment_application.mapper_impl.user;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_application.mapper.RequestMapper;
import com.amoaful.apartment_management.apartment_application.records.user.UserAccountUpdateRequest;
import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_shared.enums.access.UserRole;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link RequestMapper} for Mapping {@link UserAccountUpdateRequest} Record to 
 * {@link UserAccount} Entity
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class UserAccountUpdateRequestMapper implements RequestMapper<UserAccount, UserAccountUpdateRequest> {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountUpdateRequestMapper.class);

	@Override
	public UserAccount toEntity(UserAccountUpdateRequest request) {
		LOGGER.info("Map a user-account-update-request record to domain entity");
		
		if (request == null) {
			LOGGER.error("The user-account-update-request record to map to domain entity is null");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		UserAccount entity = new UserAccount();
		
		if (!ParseUtil.isNullOrBlank(request.lastname())) {
			String lastname = request.lastname().trim().toLowerCase(Locale.ROOT);
			entity.setLastname(lastname);
		}
		
		if (!ParseUtil.isNullOrBlank(request.firstname())) {
			String firstname = request.firstname().trim().toLowerCase(Locale.ROOT);
			entity.setFirstname(firstname);
		}
		
		if (!ParseUtil.isNullOrBlank(request.emailAddress())) {
			String email = request.emailAddress().trim().toLowerCase(Locale.ROOT);
			entity.setEmailAddress(email);
		}
		
		if (!ParseUtil.isNullOrBlank(request.phoneNumber())) {
			String phone = request.phoneNumber().trim();
			entity.setPhoneNumber(phone);
		}

		if (!ParseUtil.isNullOrBlank(request.userRole())) {
			String type = request.userRole().trim().toLowerCase(Locale.ROOT);
			UserRole userRole = UserRole.fromRole(type)
					.orElseThrow(() -> {
						LOGGER.error("No user role type available for the provided type: " + type);
						throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
					});
			entity.setUserRole(userRole);
		}

		LOGGER.info("Mapped a user-account-update-request record to domain entity");
		return entity;
	}

	@Override
	public List<UserAccount> toEntityList(List<UserAccountUpdateRequest> requestList) {
		return null;
	}
}
