package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.domainMapping;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.RentObligation;
import com.amoaful.apartment_management.apartment_domain.model.RentPayment;
import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentPaymentEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Implementation of {@link DomainMapper} for Mapping {@link RentPaymentEntity} to 
 * {@link RentPayment} Object
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class RentPaymentDomainMapper implements DomainMapper<RentPayment, RentPaymentEntity> {

	private static final Logger LOGGER = LoggerFactory.getLogger(RentPaymentDomainMapper.class);
	
	private final RentObligationDomainMapper obligationMapper;
	private final UserAccountDomainMapper userMapper;
	
	@Inject
	public RentPaymentDomainMapper(RentObligationDomainMapper obligationMapper, UserAccountDomainMapper userMapper) {
		this.obligationMapper = Objects.requireNonNull(obligationMapper, "Domain mapper for rent obligation must not be null");
		this.userMapper = Objects.requireNonNull(userMapper, "Domain mapper for user account must not be null");
	}

	@Override
	public RentPayment toDomain(RentPaymentEntity entity) {
		LOGGER.info("Map a single persistence rent payment entity object to its domain context object");
		
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			LOGGER.error("The persistence rent payment object to map to its domain context object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		RentObligation obligation = obligationMapper.toDomain(entity.getObligation());
		UserAccount user = userMapper.toDomain(entity.getRecordedBy());
		
		RentPayment obj = RentPayment.builder(
					obligation, 
					entity.getReference(), 
					entity.getAmountPaid(), 
					entity.getDatePaid(), 
					entity.getPaymentMethod(), 
					user, 
					entity.getNotes())
				.id(entity.getId())
				.active(entity.isActive())
				.createdAt(entity.getCreatedAt())
				.createdBy(entity.getCreatedBy())
				.updatedAt(entity.getUpdatedAt())
				.updatedBy(entity.getUpdatedBy())
				.build();
		
		LOGGER.info("Mapped a single persistence rent payment entity object to its domain context object");
		return obj;
	}

	@Override
	public List<RentPayment> toDomainList(List<RentPaymentEntity> entityList) {
		LOGGER.info("Map a collection of persistence rent payment entity objects to their domain context objects");
		
		if (ParseUtil.isNullOrBlank(entityList)) {
			LOGGER.error("The persistence rent payment objects to map to their domain context objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<RentPayment> objList = entityList.stream()
				.filter(Objects::nonNull)
				.map(entity -> {
					RentObligation obligation = obligationMapper.toDomain(entity.getObligation());
					UserAccount user = userMapper.toDomain(entity.getRecordedBy());
					RentPayment obj = RentPayment.builder(
								obligation, 
								entity.getReference(), 
								entity.getAmountPaid(), 
								entity.getDatePaid(), 
								entity.getPaymentMethod(), 
								user, 
								entity.getNotes())
							.id(entity.getId())
							.active(entity.isActive())
							.createdAt(entity.getCreatedAt())
							.createdBy(entity.getCreatedBy())
							.updatedAt(entity.getUpdatedAt())
							.updatedBy(entity.getUpdatedBy())
							.build();
					return obj;
				}).toList();
		
		LOGGER.info("Mapped a collection of persistence rent payment entity objects to their domain context objects");
		return objList;
	}
}
