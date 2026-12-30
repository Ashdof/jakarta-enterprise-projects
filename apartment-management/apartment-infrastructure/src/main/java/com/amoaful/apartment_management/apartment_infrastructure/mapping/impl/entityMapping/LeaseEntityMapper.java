package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.entityMapping;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Lease;
import com.amoaful.apartment_management.apartment_infrastructure.entity.ApartmentUnitEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.LeaseEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.TenantEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link EntityMapper} Interface for Mapping {@link LeaseEntity} to 
 * {@link Lease} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class LeaseEntityMapper implements EntityMapper<LeaseEntity, Lease> {

	private static final Logger LOGGER = LoggerFactory.getLogger(LeaseEntityMapper.class);
	
	private final TenantEntityMapper tenantMapper;
	private final ApartmentUnitEntityMapper apartmentUnitMapper;
	
	@Inject
	public LeaseEntityMapper(TenantEntityMapper tenantMapper, ApartmentUnitEntityMapper apartmentUnitMapper) {
		this.tenantMapper = Objects.requireNonNull(tenantMapper, "Entity mapper for tenant must not be null");
		this.apartmentUnitMapper = Objects.requireNonNull(apartmentUnitMapper, "Entity mapper for apartment unit must not be null");
	}

	@Override
	public LeaseEntity toEntity(Lease domain) {
		LOGGER.info("Map a single lease domain object to its persistence context object");
		
		if (ParseUtil.isStrictNullOrBlank(domain)) {
			LOGGER.error("The lease domain object to map to its persistence context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		LeaseEntity entity = new LeaseEntity();
		
		entity.setId(domain.getId());

		if (domain.isActive() != null) {
			entity.setActive(domain.isActive());
		}
		
		if (!ParseUtil.isStrictNullOrBlank(domain.getTenant())) {
			TenantEntity tenant = tenantMapper.toEntity(domain.getTenant());
			entity.setTenant(tenant);
		}
		
		if (!ParseUtil.isStrictNullOrBlank(domain.getApartmentUnit())) {
			ApartmentUnitEntity apartmentUnit = apartmentUnitMapper.toEntity(domain.getApartmentUnit());
			entity.setApartmentUnit(apartmentUnit);
		}
		
		if (!ParseUtil.isNullOrBlank(domain.getLeaseNumber())) {
			entity.setNumber(domain.getLeaseNumber());
		}
		if (domain.getStartDate() != null) {
			entity.setStartDate(domain.getStartDate());
		}
		if (domain.getEndDate() != null) {
			entity.setEndDate(domain.getEndDate());
		}
		if (domain.getMonthlyRent() != null) {
			entity.setMonthlyRent(domain.getMonthlyRent());
		}
		if (domain.getSecurityDeposit() != null) {
			entity.setSecurityDeposit(domain.getSecurityDeposit());
		}
		if (domain.getPaymentDueDay() != null) {
			entity.setPaymentDueDay(domain.getPaymentDueDay());
		}
		if (domain.getLeaseStatus() != null) {
			entity.setLeaseStatus(domain.getLeaseStatus());
		}
		if (domain.getTerminationDate() != null) {
			entity.setTerminationDate(domain.getTerminationDate());
		}
		if (!ParseUtil.isNullOrBlank(domain.getTerminationReason())) {
			entity.setTerminationReason(domain.getTerminationReason());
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

		LOGGER.info("Mapped a single lease domain object to its persistence context object");
		return entity;
	}

	@Override
	public List<LeaseEntity> toEntityList(List<Lease> domainList) {
		LOGGER.info("Map a collection of lease domain objects to their persistence context objects");

		if (ParseUtil.isNullOrBlank(domainList)) {
			LOGGER.error("The lease domain objects to map to their persistence context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<LeaseEntity> entityList = domainList.stream()
				.map(domain -> {
					LeaseEntity entity = new LeaseEntity();
					
					entity.setId(domain.getId());
					entity.setActive(domain.isActive());
					
					if (!ParseUtil.isStrictNullOrBlank(domain.getTenant())) {
						TenantEntity tenant = tenantMapper.toEntity(domain.getTenant());
						entity.setTenant(tenant);
					}
					
					if (!ParseUtil.isStrictNullOrBlank(domain.getApartmentUnit())) {
						ApartmentUnitEntity apartmentUnit = apartmentUnitMapper.toEntity(domain.getApartmentUnit());
						entity.setApartmentUnit(apartmentUnit);
					}
					
					if (!ParseUtil.isNullOrBlank(domain.getLeaseNumber())) {
						entity.setNumber(domain.getLeaseNumber());
					}
					if (domain.getStartDate() != null) {
						entity.setStartDate(domain.getStartDate());
					}
					if (domain.getEndDate() != null) {
						entity.setEndDate(domain.getEndDate());
					}
					if (domain.getMonthlyRent() != null) {
						entity.setMonthlyRent(domain.getMonthlyRent());
					}
					if (domain.getSecurityDeposit() != null) {
						entity.setSecurityDeposit(domain.getSecurityDeposit());
					}
					if (domain.getPaymentDueDay() != null) {
						entity.setPaymentDueDay(domain.getPaymentDueDay());
					}
					if (domain.getLeaseStatus() != null) {
						entity.setLeaseStatus(domain.getLeaseStatus());
					}
					if (domain.getTerminationDate() != null) {
						entity.setTerminationDate(domain.getTerminationDate());
					}
					if (!ParseUtil.isNullOrBlank(domain.getTerminationReason())) {
						entity.setTerminationReason(domain.getTerminationReason());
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

		LOGGER.info("Mapped a collection of lease domain objects to their persistence context objects");
		return entityList;
	}
}
