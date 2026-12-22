package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.domainMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Lease;
import com.amoaful.apartment_management.apartment_domain.model.Tenant;
import com.amoaful.apartment_management.apartment_infrastructure.entity.TenantEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link DomainMapper} for Mapping {@link TenantEntity} to 
 * {@link Tenant} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class TenantDomainMapper implements DomainMapper<Tenant, TenantEntity> {

	private static final Logger LOGGER = LoggerFactory.getLogger(TenantDomainMapper.class);

	private final LeaseDomainMapper leaseMapper;
	
	@Inject
	public TenantDomainMapper(LeaseDomainMapper leaseMapper) {
		this.leaseMapper = Objects.requireNonNull(leaseMapper, "Domain mapper for Lease must not be null");
	}
	
	@Override
	public Tenant toDomain(TenantEntity entity) {
		LOGGER.info("Map a single persistence tenant entity object to its domain context object");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The persistence tenant entity object to map to its domain context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<Lease> leaseList = new ArrayList<>();
		if (!ParseUtil.isNullOrBlank(entity.getLeaseList())) {
			leaseMapper.toDomainList(entity.getLeaseList());
		}
		
		Tenant obj = Tenant.builder(
					entity.getLastname(), 
					entity.getFirstname(), 
					entity.getEmailAddress(), 
					entity.getPhoneNumber(), 
					entity.getIdType(), 
					entity.getIdNumber(), 
					entity.getEmergencyName(), 
					entity.getEmergencyContact(), 
					entity.getStatusType())
				.leaseList(leaseList)
				.id(entity.getId())
				.active(entity.isActive())
				.createdAt(entity.getCreatedAt())
				.createdBy(entity.getCreatedBy())
				.updatedAt(entity.getUpdatedAt())
				.updatedBy(entity.getUpdatedBy())
				.build();

		LOGGER.info("Mapped a single persistence tenant entity object to its domain context object");
		return obj;
	}

	@Override
	public List<Tenant> toDomainList(List<TenantEntity> entityList) {
		LOGGER.info("Map collection of persistence tenant entity objects to their domain context objects.");
		
		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The persistence tenant entity objects to map to their domain context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}

		List<Tenant> objList = entityList.stream()
				.filter(Objects::nonNull)
				.map(entity -> {
					List<Lease> leaseList = new ArrayList<>();
					if (!ParseUtil.isNullOrBlank(entity.getLeaseList())) {
						leaseMapper.toDomainList(entity.getLeaseList());
					}
					
					Tenant obj = Tenant.builder(
								entity.getLastname(), 
								entity.getFirstname(), 
								entity.getEmailAddress(), 
								entity.getPhoneNumber(), 
								entity.getIdType(), 
								entity.getIdNumber(), 
								entity.getEmergencyName(), 
								entity.getEmergencyContact(), 
								entity.getStatusType())
							.leaseList(leaseList)
							.id(entity.getId())
							.active(entity.isActive())
							.createdAt(entity.getCreatedAt())
							.createdBy(entity.getCreatedBy())
							.updatedAt(entity.getUpdatedAt())
							.updatedBy(entity.getUpdatedBy())
							.build();
					return obj;
				}).toList();

		LOGGER.info("Mapped collection of persistence tenant entity objects to their domain context objects.");
		return objList;
	}
}
