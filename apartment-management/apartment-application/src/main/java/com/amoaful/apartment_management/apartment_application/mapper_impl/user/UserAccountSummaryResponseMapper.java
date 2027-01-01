package com.amoaful.apartment_management.apartment_application.mapper_impl.user;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_application.mapper.ResponseMapper;
import com.amoaful.apartment_management.apartment_application.records.user.UserAccountSummaryResponse;
import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link ResponseMapper} Interface for Mapping {@link UserAccount} Domain Entity to 
 * {@link UserAccountSummaryResponse} Record
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class UserAccountSummaryResponseMapper implements ResponseMapper<UserAccount, UserAccountSummaryResponse> {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountSummaryResponseMapper.class);

	@Override
	public UserAccountSummaryResponse toResponse(UserAccount entity) {
		LOGGER.info("Map a user account domain entity to user account summary response record");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The user account domain entity to map to user account summary response record object is null");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		UserAccountSummaryResponse response = new UserAccountSummaryResponse(
				entity.getId(), 
				entity.getFullname(), 
				entity.getEmailAddress(), 
				entity.getPhoneNumber()
		);
		
		LOGGER.info("Mapped a user account domain entity to user account summary response record");
		return response;
	}

	@Override
	public List<UserAccountSummaryResponse> toResponseList(List<UserAccount> entityList) {
		LOGGER.info("Map a collection of domain entity objects to collection of user account summary response records");
		
		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The collection of user account domain entity objects to map to collection of user account summary response record objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<UserAccountSummaryResponse> responseList = entityList.stream()
				.filter(Objects::nonNull)
				.map(entity -> {
					return new UserAccountSummaryResponse(
							entity.getId(), 
							entity.getFullname(), 
							entity.getEmailAddress(), 
							entity.getPhoneNumber()
					);
				}).toList();
		
		LOGGER.info("Mapped collection of user account domain entity objects to collection of user account summary response record objects");
		return responseList;
	}
}
