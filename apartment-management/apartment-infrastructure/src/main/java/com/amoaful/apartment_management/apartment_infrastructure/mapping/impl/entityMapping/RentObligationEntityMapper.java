package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.entityMapping;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.RentObligation;
import com.amoaful.apartment_management.apartment_infrastructure.entity.LeaseEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentObligationEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link EntityMapper} Interface for Mapping {@link RentObligationEntity} to 
 * {@link RentObligation} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class RentObligationEntityMapper implements EntityMapper<RentObligationEntity, RentObligation> {

	private static final Logger LOGGER = LoggerFactory.getLogger(RentObligationEntityMapper.class);
	
	private final LeaseEntityMapper leaseMapper;
	
	@Inject
	public RentObligationEntityMapper(LeaseEntityMapper leaseMapper) {
		this.leaseMapper = Objects.requireNonNull(leaseMapper, "Entity mapper for lease cannot be null");
	}

	@Override
	public RentObligationEntity toEntity(RentObligation domain) {
		LOGGER.info("Map a single lease domain object to its persistence context object");
		
		if (ParseUtil.isStrictNullOrBlank(domain)) {
			LOGGER.error("The lease domain object to map to its persistence context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		RentObligationEntity entity = new RentObligationEntity();

		entity.setId(domain.getId());

		if (domain.isActive() != null) {
			entity.setActive(domain.isActive());
		}

		if (!ParseUtil.isStrictNullOrBlank(domain.getLease())) {
			LeaseEntity lease = leaseMapper.toEntity(domain.getLease());
			entity.setLease(lease);
		}
		
		if (!ParseUtil.isNullOrBlank(domain.getReferenceNumber())) {
			entity.setReferenceNumber(domain.getReferenceNumber());
		}
		if (domain.getBillingPeriod() != null) {
			entity.setBillingPeriod(domain.getBillingPeriod());
		}
		if (domain.getAmountDue() != null) {
			entity.setAmountDue(domain.getAmountDue());
		}
		if (domain.getDueDate() != null) {
			entity.setDueDate(domain.getDueDate());
		}
		if (domain.getRentStatus() != null) {
			entity.setRentStatus(domain.getRentStatus());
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
	public List<RentObligationEntity> toEntityList(List<RentObligation> domainList) {
		LOGGER.info("Map a collection of lease domain objects to their persistence context objects");
		
		if (ParseUtil.isNullOrBlank(domainList)) {
			LOGGER.error("The lease domain objects to map to its persistence context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<RentObligationEntity> entityList = domainList.stream()
				.map(domain -> {
					RentObligationEntity entity = new RentObligationEntity();

					entity.setId(domain.getId());
					entity.setActive(domain.isActive());

					if (!ParseUtil.isStrictNullOrBlank(domain.getLease())) {
						LeaseEntity lease = leaseMapper.toEntity(domain.getLease());
						entity.setLease(lease);
					}
					
					if (!ParseUtil.isNullOrBlank(domain.getReferenceNumber())) {
						entity.setReferenceNumber(domain.getReferenceNumber());
					}
					if (domain.getBillingPeriod() != null) {
						entity.setBillingPeriod(domain.getBillingPeriod());
					}
					if (domain.getAmountDue() != null) {
						entity.setAmountDue(domain.getAmountDue());
					}
					if (domain.getDueDate() != null) {
						entity.setDueDate(domain.getDueDate());
					}
					if (domain.getRentStatus() != null) {
						entity.setRentStatus(domain.getRentStatus());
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
