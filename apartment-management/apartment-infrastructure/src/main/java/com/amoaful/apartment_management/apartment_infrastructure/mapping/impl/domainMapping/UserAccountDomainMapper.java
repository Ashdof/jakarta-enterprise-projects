package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.domainMapping;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_infrastructure.entity.UserAccountEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link DomainMapper} Interface for Mapping {@link UserAccountEntity} 
 * to {@link UserAccount} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class UserAccountDomainMapper implements DomainMapper<UserAccount, UserAccountEntity> {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountDomainMapper.class);

	@Override
	public UserAccount toDomain(UserAccountEntity entity) {
		LOGGER.info("Map a single persistence user account entity object to its domain context object");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The persistence user account entity object to map to its domain context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		UserAccount obj = UserAccount.builder(
					entity.getLastname(), 
					entity.getFirstname(), 
					entity.getEmailAddress(), 
					entity.getPassword(), 
					entity.getPhoneNumber(), 
					entity.getStatus(), 
					entity.getUserRole(), 
					entity.getLastLoggedinAt())
				.id(entity.getId())
				.active(entity.isActive())
				.createdAt(entity.getCreatedAt())
				.createdBy(entity.getCreatedBy())
				.updatedAt(entity.getUpdatedAt())
				.updatedBy(entity.getUpdatedBy())
				.build();
		
		LOGGER.info("Mapped a single persistence user account entity object to its domain context object");
		return obj;
	}

	@Override
	public List<UserAccount> toDomainList(List<UserAccountEntity> entityList) {
		LOGGER.info("Map a collection of persistence user account entity objects to their domain context objects");

		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The persistence user account entity object to map to its domain context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<UserAccount> objList = entityList.stream()
				.filter(Objects::nonNull)
				.map(entity -> {
					UserAccount obj = UserAccount.builder(
							entity.getLastname(), 
							entity.getFirstname(), 
							entity.getEmailAddress(), 
							entity.getPassword(), 
							entity.getPhoneNumber(), 
							entity.getStatus(), 
							entity.getUserRole(), 
							entity.getLastLoggedinAt())
						.id(entity.getId())
						.active(entity.isActive())
						.createdAt(entity.getCreatedAt())
						.createdBy(entity.getCreatedBy())
						.updatedAt(entity.getUpdatedAt())
						.updatedBy(entity.getUpdatedBy())
						.build();
					return obj;
				}).toList();
		
		LOGGER.info("Mapped a collection of persistence user account entity objects to its domain context objects");
		return objList;
	}
}
