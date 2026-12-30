package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.entityMapping;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.RentPayment;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentObligationEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentPaymentEntity;
import com.amoaful.apartment_management.apartment_infrastructure.entity.UserAccountEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link EntityMapper} Interface for Mapping {@link RentPaymentEntity} to 
 * {@link RentPayment} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class RentPaymentEntityMapper implements EntityMapper<RentPaymentEntity, RentPayment> {

	private static final Logger LOGGER = LoggerFactory.getLogger(RentPaymentEntityMapper.class);
	
	private final RentObligationEntityMapper obligationMapper;
	private final UserAccountEntityMapper userMapper; 
	
	@Inject
	public RentPaymentEntityMapper(RentObligationEntityMapper obligationMapper, UserAccountEntityMapper userMapper) {
		this.obligationMapper = Objects.requireNonNull(obligationMapper, "Entity mapper for rent obligation must not be null");
		this.userMapper = Objects.requireNonNull(userMapper, "Entity mapper for user account must not be null");
	}

	@Override
	public RentPaymentEntity toEntity(RentPayment domain) {
		LOGGER.info("Map a single rent payment domain object to its persistence context object");
		
		if (ParseUtil.isStrictNullOrBlank(domain)) {
			LOGGER.error("The rent payment domain object to map to its persistence context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		RentPaymentEntity entity = new RentPaymentEntity();
		
		entity.setId(domain.getId());

		if (domain.isActive() != null) {
			entity.setActive(domain.isActive());
		}
		
		if (!ParseUtil.isStrictNullOrBlank(domain.getObligation())) {
			RentObligationEntity obligation = obligationMapper.toEntity(domain.getObligation());
			entity.setObligation(obligation); 
		}
		
		if (!ParseUtil.isStrictNullOrBlank(domain.getRecordedBy())) {
			UserAccountEntity user = userMapper.toEntity(domain.getRecordedBy());
			entity.setRecordedBy(user);
		}
		if (!ParseUtil.isNullOrBlank(domain.getReference())) {
			entity.setReference(domain.getReference());
		}
		if (domain.getAmountPaid() != null) {
			entity.setAmountPaid(domain.getAmountPaid());
		}
		if (domain.getDatePaid() != null) {
			entity.setDatePaid(domain.getDatePaid());
		}
		if (domain.getPaymentMethod() != null) {
			entity.setPaymentMethod(domain.getPaymentMethod());
		}
		if (!ParseUtil.isNullOrBlank(domain.getNotes())) {
			entity.setNotes(domain.getNotes());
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
		
		LOGGER.info("Mapped a single rent payment domain object to its persistence context object");
		return entity;
	}

	@Override
	public List<RentPaymentEntity> toEntityList(List<RentPayment> domainList) {
		LOGGER.info("Map a collection of rent payment domain objects to their persistence context objects");
		
		if (ParseUtil.isNullOrBlank(domainList)) {
			LOGGER.error("The rent payment domain objects to map to their persistence context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<RentPaymentEntity> entityList = domainList.stream()
				.map(domain -> {
					RentPaymentEntity entity = new RentPaymentEntity();
					
					entity.setId(domain.getId());
					entity.setActive(domain.isActive());
					
					if (!ParseUtil.isStrictNullOrBlank(domain.getObligation())) {
						RentObligationEntity obligation = obligationMapper.toEntity(domain.getObligation());
						entity.setObligation(obligation); 
					}
					
					if (!ParseUtil.isStrictNullOrBlank(domain.getRecordedBy())) {
						UserAccountEntity user = userMapper.toEntity(domain.getRecordedBy());
						entity.setRecordedBy(user);
					}
					if (!ParseUtil.isNullOrBlank(domain.getReference())) {
						entity.setReference(domain.getReference());
					}
					if (domain.getAmountPaid() != null) {
						entity.setAmountPaid(domain.getAmountPaid());
					}
					if (domain.getDatePaid() != null) {
						entity.setDatePaid(domain.getDatePaid());
					}
					if (domain.getPaymentMethod() != null) {
						entity.setPaymentMethod(domain.getPaymentMethod());
					}
					if (!ParseUtil.isNullOrBlank(domain.getNotes())) {
						entity.setNotes(domain.getNotes());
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
		
		LOGGER.info("Mapped a collection of rent payment domain objects to their persistence context objects");
		return entityList;
	}
}
