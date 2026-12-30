package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.entityMapping;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Tenant;
import com.amoaful.apartment_management.apartment_infrastructure.entity.TenantEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link EntityMapper} Interface for Mapping {@link TenantEntity} 
 * to {@link Tenant} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class TenantEntityMapper implements EntityMapper<TenantEntity, Tenant> {

	private static final Logger LOGGER = LoggerFactory.getLogger(TenantEntityMapper.class);

	@Override
	public TenantEntity toEntity(Tenant domain) {
		LOGGER.info("Map a single tenant domain object to its persistence context object");

		if (ParseUtil.isStrictNullOrBlank(domain)) {
			LOGGER.error("The tenant domain object to map to its persistence context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		TenantEntity entity = new TenantEntity();
		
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
		if (domain.getIdType() != null) {
			entity.setIdType(domain.getIdType());
		}
		if (!ParseUtil.isNullOrBlank(domain.getIdNumber())) {
			entity.setIdNumber(domain.getIdNumber());
		}
		if (!ParseUtil.isNullOrBlank(domain.getEmergencyName())) {
			entity.setEmergencyName(domain.getEmergencyName());
		}
		if (!ParseUtil.isNullOrBlank(domain.getEmergencyContact())) {
			entity.setEmergencyContact(domain.getEmergencyContact());
		}
		if (domain.getStatusType() != null) {
			entity.setStatusType(domain.getStatusType());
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
		
		LOGGER.info("Mapped a single tenant domain object to its persistence context object");
		return entity;
	}

	@Override
	public List<TenantEntity> toEntityList(List<Tenant> domainList) {
		LOGGER.info("Map a collection of tenant domain objects to their persistence context objects");

		if (ParseUtil.isNullOrBlank(domainList)) {
			LOGGER.error("The tenant domain objects to map to their persistence context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<TenantEntity> entityList = domainList.stream()
				.map(domain -> {
					TenantEntity entity = new TenantEntity();
					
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
					if (domain.getIdType() != null) {
						entity.setIdType(domain.getIdType());
					}
					if (!ParseUtil.isNullOrBlank(domain.getIdNumber())) {
						entity.setIdNumber(domain.getIdNumber());
					}
					if (!ParseUtil.isNullOrBlank(domain.getEmergencyName())) {
						entity.setEmergencyName(domain.getEmergencyName());
					}
					if (!ParseUtil.isNullOrBlank(domain.getEmergencyContact())) {
						entity.setEmergencyContact(domain.getEmergencyContact());
					}
					if (domain.getStatusType() != null) {
						entity.setStatusType(domain.getStatusType());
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
		
		LOGGER.info("Mapped a collection of tenant domain objects to their persistence context objects");
		return entityList;
	}
}
