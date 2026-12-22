package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.domainMapping;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Lease;
import com.amoaful.apartment_management.apartment_domain.model.RentObligation;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentObligationEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link DomainMapper} Interface for Mapping {@link RentObligationEntity} 
 * to {@link RentObligation} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class RentObligationDomainMapper implements DomainMapper<RentObligation, RentObligationEntity> {

	private static final Logger LOGGER = LoggerFactory.getLogger(RentObligationDomainMapper.class);
	
	private final LeaseDomainMapper leaseMapper;
	
	@Inject
	public RentObligationDomainMapper(LeaseDomainMapper leaseMapper) {
		this.leaseMapper = Objects.requireNonNull(leaseMapper, "Domain mapper for lease must not be null");
	}

	@Override
	public RentObligation toDomain(RentObligationEntity entity) {
		LOGGER.info("Map a single persistence rent obligation entity object to its domain context object");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The persistence rent obligation object to map to its domain context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		Lease lease = leaseMapper.toDomain(entity.getLease());
		
		RentObligation obj = RentObligation.builder(
					entity.getReferenceNumber(), 
					lease, 
					entity.getBillingPeriod(), 
					entity.getAmountDue(), 
					entity.getDueDate(), 
					entity.getRentStatus())
				.id(entity.getId())
				.active(entity.isActive())
				.createdAt(entity.getCreatedAt())
				.createdBy(entity.getCreatedBy())
				.updatedAt(entity.getUpdatedAt())
				.updatedBy(entity.getUpdatedBy())
				.build();
		
		LOGGER.info("Map a single persistence rent obligation entity object to its domain context object");
		return obj;
	}

	@Override
	public List<RentObligation> toDomainList(List<RentObligationEntity> entityList) {
		LOGGER.info("Map a collection of persistence rent obligation entity objects to their domain context objects");
		
		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The persistence rent obligation objects to map to their domain context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<RentObligation> objList = entityList.stream()
				.filter(Objects::nonNull)
				.map(entity -> {
					Lease lease = leaseMapper.toDomain(entity.getLease());
					RentObligation obj = RentObligation.builder(
								entity.getReferenceNumber(), 
								lease, 
								entity.getBillingPeriod(), 
								entity.getAmountDue(), 
								entity.getDueDate(), 
								entity.getRentStatus())
							.id(entity.getId())
							.active(entity.isActive())
							.createdAt(entity.getCreatedAt())
							.createdBy(entity.getCreatedBy())
							.updatedAt(entity.getUpdatedAt())
							.updatedBy(entity.getUpdatedBy())
							.build();
					return obj;
				}).toList();
		
		LOGGER.info("Map a collection of persistence rent obligation entity objects to their domain context objects");
		return objList;
	}
}
