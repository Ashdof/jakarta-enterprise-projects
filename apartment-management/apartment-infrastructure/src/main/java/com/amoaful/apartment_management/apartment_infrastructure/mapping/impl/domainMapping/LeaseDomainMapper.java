package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.domainMapping;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.ApartmentUnit;
import com.amoaful.apartment_management.apartment_domain.model.Lease;
import com.amoaful.apartment_management.apartment_domain.model.Tenant;
import com.amoaful.apartment_management.apartment_infrastructure.entity.LeaseEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link DomainMapper} for Mapping {@link LeaseEntity} to 
 * {@link Lease} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class LeaseDomainMapper implements DomainMapper<Lease, LeaseEntity> {

	private static final Logger LOGGER = LoggerFactory.getLogger(LeaseDomainMapper.class);

	private final TenantDomainMapper tenantMapper;
	private final ApartmentUnitDomainMapper unitMapper;
	
	@Inject
	public LeaseDomainMapper(TenantDomainMapper tenantMapper, ApartmentUnitDomainMapper unitMapper) {
		this.tenantMapper = Objects.requireNonNull(tenantMapper, "Domain mapper for tenant must not be null");
		this.unitMapper = Objects.requireNonNull(unitMapper, "Domain mapper for apartment unit must not be null");
	}
	
	@Override
	public Lease toDomain(LeaseEntity entity) {
		LOGGER.info("Map a single persistence lease entity object to its domain context object");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The persistence lease entity object to map to its domain context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		Tenant tenant = tenantMapper.toDomain(entity.getTenant());
		ApartmentUnit apartmentUnit = unitMapper.toDomain(entity.getApartmentUnit());

		Lease obj = Lease.builder(
					tenant, 
					apartmentUnit, 
					entity.getNumber(), 
					entity.getStartDate(), 
					entity.getEndDate(), 
					entity.getMonthlyRent(), 
					entity.getSecurityDeposit(), 
					entity.getPaymentDueDay(), 
					entity.getLeaseStatus())
				.terminationDate(entity.getTerminationDate())
				.terminationReason(entity.getTerminationReason())
				.id(entity.getId())
				.active(entity.isActive())
				.createdAt(entity.getCreatedAt())
				.createdBy(entity.getCreatedBy())
				.updatedAt(entity.getUpdatedAt())
				.updatedBy(entity.getUpdatedBy())
				.build();

		LOGGER.info("Mapped a single persistence lease entity object to its domain context object");
		return obj;
	}

	@Override
	public List<Lease> toDomainList(List<LeaseEntity> entityList) {
		LOGGER.info("Map collection of persistence lease entity objects to their domain context objects.");
		
		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The persistence lease entity objects to map to their domain context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<Lease> objList = entityList.stream()
				.filter(Objects::nonNull)
				.map(entity -> {
					Tenant tenant = tenantMapper.toDomain(entity.getTenant());
					ApartmentUnit apartmentUnit = unitMapper.toDomain(entity.getApartmentUnit());
					Lease obj = Lease.builder(
							tenant, 
							apartmentUnit, 
							entity.getNumber(), 
							entity.getStartDate(), 
							entity.getEndDate(), 
							entity.getMonthlyRent(), 
							entity.getSecurityDeposit(), 
							entity.getPaymentDueDay(), 
							entity.getLeaseStatus())
						.terminationDate(entity.getTerminationDate())
						.terminationReason(entity.getTerminationReason())
						.id(entity.getId())
						.active(entity.isActive())
						.createdAt(entity.getCreatedAt())
						.createdBy(entity.getCreatedBy())
						.updatedAt(entity.getUpdatedAt())
						.updatedBy(entity.getUpdatedBy())
						.build();
					return obj;
				}).toList();

		LOGGER.info("Mapped collection of persistence lease entity objects to their domain context objects.");
		return objList;
	}
}
