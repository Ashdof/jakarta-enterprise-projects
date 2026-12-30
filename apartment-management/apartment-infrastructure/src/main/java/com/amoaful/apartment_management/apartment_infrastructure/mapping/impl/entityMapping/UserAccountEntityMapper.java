package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.entityMapping;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_infrastructure.entity.UserAccountEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link EntityMapper} Mapper Interface for Mapping {@link UserAccountEntity} 
 * to {@link UserAccount} Object
 * 
 *  @author Emmanuel Enchill
 */
@ApplicationScoped
public class UserAccountEntityMapper implements EntityMapper<UserAccountEntity, UserAccount> {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountEntityMapper.class);

	@Override
	public UserAccountEntity toEntity(UserAccount domain) {
		LOGGER.info("Map a single user account domain object to its persistence context object");
		
		if (ParseUtil.isStrictNullOrBlank(domain)) {
			LOGGER.error("The user account domain object to map to its persistence context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		UserAccountEntity entity = new UserAccountEntity();
		
		entity.setId(domain.getId());

		if (domain.isActive() != null) {
			entity.setActive(domain.isActive());
		}
		
		if (!ParseUtil.isNullOrBlank(domain.getLastname())) {
			entity.setLastname(domain.getLastname());
		}
		if (!ParseUtil.isNullOrBlank(domain.getFirstname())) {
			entity.setFirstname(domain.getFirstname());
		}
		if (!ParseUtil.isNullOrBlank(domain.getEmailAddress())) {
			entity.setEmailAddress(domain.getEmailAddress());
		}
		if (!ParseUtil.isNullOrBlank(domain.getPhoneNumber())) {
			entity.setPhoneNumber(domain.getPhoneNumber());
		}
		if (!ParseUtil.isNullOrBlank(domain.getPassword())) {
			entity.setPassword(domain.getPassword());
		}
		if (domain.getUserRole() != null) {
			entity.setUserRole(domain.getUserRole());
		}
		if (domain.getStatus() != null) {
			entity.setStatus(domain.getStatus());
		}
		if (domain.getCreatedAt() != null) {
			entity.setCreatedAt(domain.getCreatedAt());
		}
		if (domain.getUpdatedAt() != null) {
			entity.setUpdatedAt(domain.getUpdatedAt());
		}
		if (domain.getCreatedBy() != null) {
			entity.setCreatedBy(domain.getCreatedBy());
		}
		if (domain.getUpdatedBy() != null) {
			entity.setUpdatedBy(domain.getUpdatedBy());
		}

		LOGGER.info("Mapped a single user account domain object to its persistence context object");
		return entity;
	}

	@Override
	public List<UserAccountEntity> toEntityList(List<UserAccount> domainList) {
		LOGGER.info("Map a collection of user account domain objects to their persistence context objects");

		if (ParseUtil.isNullOrBlank(domainList)) {
			LOGGER.error("The user account domain objects to map to their persistence context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<UserAccountEntity> entityList = domainList.stream()
				.map(domain -> {
					UserAccountEntity entity = new UserAccountEntity();
					
					entity.setId(domain.getId());
					entity.setActive(domain.isActive());
					
					if (!ParseUtil.isNullOrBlank(domain.getLastname())) {
						entity.setLastname(domain.getLastname());
					}
					if (!ParseUtil.isNullOrBlank(domain.getFirstname())) {
						entity.setFirstname(domain.getFirstname());
					}
					if (!ParseUtil.isNullOrBlank(domain.getEmailAddress())) {
						entity.setEmailAddress(domain.getEmailAddress());
					}
					if (!ParseUtil.isNullOrBlank(domain.getPhoneNumber())) {
						entity.setPhoneNumber(domain.getPhoneNumber());
					}
					if (!ParseUtil.isNullOrBlank(domain.getPassword())) {
						entity.setPassword(domain.getPassword());
					}
					if (domain.getUserRole() != null) {
						entity.setUserRole(domain.getUserRole());
					}
					if (domain.getStatus() != null) {
						entity.setStatus(domain.getStatus());
					}
					if (domain.getCreatedAt() != null) {
						entity.setCreatedAt(domain.getCreatedAt());
					}
					if (domain.getUpdatedAt() != null) {
						entity.setUpdatedAt(domain.getUpdatedAt());
					}
					if (domain.getCreatedBy() != null) {
						entity.setCreatedBy(domain.getCreatedBy());
					}
					if (domain.getUpdatedBy() != null) {
						entity.setUpdatedBy(domain.getUpdatedBy());
					}
					return entity;
				}).toList();

		LOGGER.info("Mapped a collection of user account domain objects to their persistence context objects");
		return entityList;
	}
}
