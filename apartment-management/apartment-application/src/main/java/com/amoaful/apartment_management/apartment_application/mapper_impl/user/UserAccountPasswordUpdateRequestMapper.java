package com.amoaful.apartment_management.apartment_application.mapper_impl.user;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_application.mapper.RequestMapper;
import com.amoaful.apartment_management.apartment_application.records.user.UserAccountPasswordUpdateRequest;
import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link RequestMapper} Interface for Mapping {@link UserAccountPasswordUpdateRequest} Record to
 * {@link UserAccount} Entity 
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class UserAccountPasswordUpdateRequestMapper implements RequestMapper<UserAccount, UserAccountPasswordUpdateRequest> {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountPasswordUpdateRequestMapper.class);

	@Override
	public UserAccount toEntity(UserAccountPasswordUpdateRequest request) {
		LOGGER.info("Map a user-account-password-update-request record to domain entity");
		
		if (request == null) {
			LOGGER.error("The user-account-password-update-request record to map to domain entity is null");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		UserAccount entity = new UserAccount();
		
		if (!ParseUtil.isNullOrBlank(request.emailAddress())) {
			String email = request.emailAddress().trim().toLowerCase(Locale.ROOT);
			entity.setEmailAddress(email);
		}
		
		if (!ParseUtil.isNullOrBlank(request.newPassword())) {
			String password = request.newPassword().trim();
			entity.setPassword(password);
		}

		LOGGER.info("Mapped a user-account-password-update-request record to domain entity");
		return entity;
	}

	@Override
	public List<UserAccount> toEntityList(List<UserAccountPasswordUpdateRequest> requestList) {
		// TODO Auto-generated method stub
		return null;
	}

}
