package com.amoaful.apartment_management.apartment_application.mapper_impl.user;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_application.mapper.RequestMapper;
import com.amoaful.apartment_management.apartment_application.records.user.UserAccountCreateRequest;
import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_shared.enums.access.UserRole;
import com.amoaful.apartment_management.apartment_shared.enums.status.UserAccountStatusType;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link RequestMapper} Interface for Mapping {@link UserAccountCreateRequest} Record 
 * to {@link UserAccount} Entity
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class UserAccountCreateRequestMapper implements RequestMapper<UserAccount, UserAccountCreateRequest> {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountCreateRequestMapper.class);

	@Override
	public UserAccount toEntity(UserAccountCreateRequest request) {
		LOGGER.info("Map a user-account-create-request record to domain entity");
		
		if (request == null) {
			LOGGER.error("The user-account-create-request record to map to domain entity is null");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		String lastname = request.lastname().trim().toLowerCase(Locale.ROOT);
		String firstname = request.firstname().trim().toLowerCase(Locale.ROOT);
		String email = request.emailAddress().trim().toLowerCase(Locale.ROOT);
		String phone = request.phoneNumber().trim();
		String password = request.password().trim();
		
		String type = request.userRole().trim().toLowerCase(Locale.ROOT);
		UserRole userRole = UserRole.fromRole(type)
				.orElseThrow(() -> {
					LOGGER.error("No user role type available for the provided type: " + type);
					throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
				});
		
		UserAccount entity = UserAccount.builder(lastname, firstname, email, password, phone, UserAccountStatusType.ACTIVE, userRole, 
					LocalDateTime.now())
				.active(true)
				.build();

		LOGGER.info("Mapped a user-account-create-request record to domain entity");
		return entity;
	}

	@Override
	public List<UserAccount> toEntityList(List<UserAccountCreateRequest> requestList) {
		LOGGER.info("Map collection of user-account-create-request record objects to collection of domain entity objects");
		
		if (ParseUtil.isNullOrBlank(requestList)) {
			LOGGER.error("The collection of user-account-create-request record objects to map to domain entity objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<UserAccount> entityList = requestList.stream()
				.map(request -> {
					String lastname = request.lastname().trim().toLowerCase(Locale.ROOT);
					String firstname = request.firstname().trim().toLowerCase(Locale.ROOT);
					String email = request.emailAddress().trim().toLowerCase(Locale.ROOT);
					String phone = request.phoneNumber().trim();
					String password = request.password().trim();
					
					String type = request.userRole().trim().toLowerCase(Locale.ROOT);
					UserRole userRole = UserRole.fromRole(type)
							.orElseThrow(() -> {
								LOGGER.error("No user role type available for the provided type: " + type);
								throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
							});

					return UserAccount.builder(lastname, firstname, email, password, phone, UserAccountStatusType.ACTIVE, userRole, 
								LocalDateTime.now())
							.active(true)
							.build();
				}).toList();

		LOGGER.info("Mapped collection of user-account-create-request record objects to collection of domain entity objects");
		return entityList;
	}
}
