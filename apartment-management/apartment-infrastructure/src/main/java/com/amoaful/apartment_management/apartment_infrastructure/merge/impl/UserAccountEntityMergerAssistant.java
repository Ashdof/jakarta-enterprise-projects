package com.amoaful.apartment_management.apartment_infrastructure.merge.impl;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_infrastructure.entity.UserAccountEntity;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

/**
 * Implementation of {@link EntityMergerAssistant} Interface for {@link UserAccountEntity}
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class UserAccountEntityMergerAssistant implements EntityMergerAssistant<UserAccountEntity, UserAccount> {

	private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountEntityMergerAssistant.class);

	@Override
	public void merge(UserAccountEntity target, UserAccount source, EntityManager entityManager) {
		if (ParseUtil.isStrictNullOrBlank(source) || ParseUtil.isStrictNullOrBlank(target)) {
			LOGGER.error("The source or target user account entity object to merge is invalid.");
			throw new IllegalArgumentException("Something went wrong. Please contact support.");
        }
		
		if (!ParseUtil.isNullOrBlank(source.getLastname()) && !Objects.equals(source.getLastname(),  target.getLastname())) {
			target.setLastname(source.getLastname());
			LOGGER.info("Update lastname of user account entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getFirstname()) && !Objects.equals(source.getFirstname(),  target.getFirstname())) {
			target.setFirstname(source.getFirstname());
			LOGGER.info("Update firstname of user account entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getEmailAddress()) && !Objects.equals(source.getEmailAddress(),  target.getEmailAddress())) {
			target.setEmailAddress(source.getEmailAddress());
			LOGGER.info("Update email address of user account entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getPhoneNumber()) && !Objects.equals(source.getPhoneNumber(),  target.getPhoneNumber())) {
			target.setPhoneNumber(source.getPhoneNumber());
			LOGGER.info("Update phone numer of user account entity");
		}
		
		if (!ParseUtil.isNullOrBlank(source.getPassword()) && !Objects.equals(source.getPassword(),  target.getPassword())) {
			target.setPassword(source.getPassword());
			LOGGER.info("Update password of user account entity");
		}
		
		if (source.getUserRole() != null && !Objects.equals(source.getUserRole(), target.getUserRole())) {
			target.setUserRole(source.getUserRole());
			LOGGER.info("Update role type of user account entity");
		}
		
		if (source.getLastLoggedinAt() != null && !Objects.equals(source.getLastLoggedinAt(), target.getLastLoggedinAt())) {
			target.setLastLoggedinAt(source.getLastLoggedinAt());
			LOGGER.info("Update last logged-in period of user account entity");
		}
		
		if (source.isActive() != null && !Objects.equals(source.isActive(),  target.isActive())) {
			target.setActive(source.isActive());
			LOGGER.info("Update active status of user account entity");
		}
		
		if (source.getUpdatedAt() != null && !Objects.equals(source.getUpdatedAt(),  target.getUpdatedAt())) {
			target.setUpdatedAt(source.getUpdatedAt());
			LOGGER.info("Update updated-at of user account entity");
		}
		
		if (source.getUpdatedBy() != null && !Objects.equals(source.getUpdatedBy(),  target.getUpdatedBy())) {
			target.setUpdatedBy(source.getUpdatedBy());
			LOGGER.info("Update updated-by of user account entity");
		}
	}
}
