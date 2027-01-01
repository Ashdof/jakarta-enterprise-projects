package com.amoaful.apartment_management.apartment_application.mapper_impl.user;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_application.mapper.ResponseMapper;
import com.amoaful.apartment_management.apartment_application.records.user.UserAccountResponse;
import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link ResponseMapper} Interface for Mapping {@link UserAccount} Domain Entity to 
 * {@link UserAccountResponse} Record
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class UserAccountResponseMapper implements ResponseMapper<UserAccount, UserAccountResponse> {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountResponseMapper.class);

	@Override
	public UserAccountResponse toResponse(UserAccount entity) {
		LOGGER.info("Map a user account domain entity to user account response record");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The user account domain entity to map to user account response record object is null");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		LocalDate dateCreated = null, dateUpdated = null, dateLoggedIn = null;
		LocalTime timeCreated = null, timeUpdated = null, timeLoggedIn = null;

		if (entity.getCreatedAt() != null) {
			dateCreated = entity.getCreatedAt().toLocalDate();
			timeCreated = entity.getCreatedAt().toLocalTime();
		}
		
		if (entity.getUpdatedAt() != null) {
			dateUpdated = entity.getUpdatedAt().toLocalDate();
			timeUpdated = entity.getUpdatedAt().toLocalTime();
		}
		
		if (entity.getLastLoggedinAt() != null) {
			dateLoggedIn = entity.getLastLoggedinAt().toLocalDate();
			timeLoggedIn = entity.getLastLoggedinAt().toLocalTime();
		}
		
		UserAccountResponse response = new UserAccountResponse(
				entity.getId(), entity.getLastname(), entity.getFirstname(), entity.getEmailAddress(), entity.getPhoneNumber(),
				entity.getStatus().getLabel(), entity.getUserRole().getRole().getLabel(), dateLoggedIn, timeLoggedIn, dateCreated, 
				timeCreated, dateUpdated, timeUpdated, entity.isActive(), entity.getCreatedBy(), entity.getUpdatedBy()
		);

		LOGGER.info("Mapped a user account domain entity to user account response record");
		return response;
	}

	@Override
	public List<UserAccountResponse> toResponseList(List<UserAccount> entityList) {
		LOGGER.info("Map a collection of domain entity objects to collection of user account response records");
		
		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The collection of user account domain entity objects to map to collection of user account response record objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<UserAccountResponse> responseList = entityList.stream()
				.filter(Objects::nonNull)
				.map(entity -> {
					LocalDate dateCreated = null, dateUpdated = null, dateLoggedIn = null;
					LocalTime timeCreated = null, timeUpdated = null, timeLoggedIn = null;

					if (entity.getCreatedAt() != null) {
						dateCreated = entity.getCreatedAt().toLocalDate();
						timeCreated = entity.getCreatedAt().toLocalTime();
					}
					
					if (entity.getUpdatedAt() != null) {
						dateUpdated = entity.getUpdatedAt().toLocalDate();
						timeUpdated = entity.getUpdatedAt().toLocalTime();
					}
					
					if (entity.getLastLoggedinAt() != null) {
						dateLoggedIn = entity.getLastLoggedinAt().toLocalDate();
						timeLoggedIn = entity.getLastLoggedinAt().toLocalTime();
					}

					return new UserAccountResponse(
							entity.getId(), entity.getLastname(), entity.getFirstname(), entity.getEmailAddress(), entity.getPhoneNumber(),
							entity.getStatus().getLabel(), entity.getUserRole().getRole().getLabel(), dateLoggedIn, timeLoggedIn, dateCreated, 
							timeCreated, dateUpdated, timeUpdated, entity.isActive(), entity.getCreatedBy(), entity.getUpdatedBy()
					);
				}).toList();
		
		LOGGER.info("Mapped collection of user account domain entity objects to collection of user account response record objects");
		return responseList;
	}
}
