package com.amoaful.apartment_management.apartment_infrastructure.persistence;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.RentPayment;
import com.amoaful.apartment_management.apartment_domain.repository.RentPaymentRepository;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentPaymentEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Implementation of {@link RentPaymentRepository} Interface
 * 
 * @author Emmanuel Enchill
 */
public class RentPaymentRepositoryImpl implements RentPaymentRepository {

	private static final Logger LOGGER = LoggerFactory.getLogger(RentPaymentRepositoryImpl.class);
	
	@PersistenceContext(unitName = "ApartmentPU")
	private EntityManager entityManager;
	
	private final DomainMapper<RentPayment, RentPaymentEntity> domainMapper;
	private final EntityMapper<RentPaymentEntity, RentPayment> entityMapper;
	
	private final EntityMergerAssistant<RentPaymentEntity, RentPayment> mergerAssistant;
	
	public RentPaymentRepositoryImpl(DomainMapper<RentPayment, RentPaymentEntity> domainMapper, EntityMapper<RentPaymentEntity, RentPayment> entityMapper, 
			EntityMergerAssistant<RentPaymentEntity, RentPayment> mergerAssistant) {
		this.domainMapper = Objects.requireNonNull(domainMapper, "Domain mapper for rent payment must not be null");
		this.entityMapper = Objects.requireNonNull(entityMapper, "Entity mapper for rent payment must not be null");
		this.mergerAssistant = Objects.requireNonNull(mergerAssistant, "Entity merger assistant for rent payment must not be null");
	}
	
	public RentPaymentRepositoryImpl() {
		this.mergerAssistant = null;
		this.domainMapper = null;
		this.entityMapper = null;
	}
	
	@Override
	public RentPayment persist(RentPayment entity) {
		LOGGER.info("Persist rent payment entity object");
		RentPaymentEntity obj = entityMapper.toEntity(entity);
		entityManager.persist(obj);
		return domainMapper.toDomain(obj);
	}

	@Override
	public RentPayment modify(RentPayment entity) {
		LOGGER.info("Update the modified rent payment entity object");
		RentPaymentEntity existing = entityManager.find(RentPaymentEntity.class, entity.getId());
		if (ParseUtil.isStrictNullOrBlank(existing)) {
			LOGGER.error("Updating the modified rent payment entity failed. The object was not found");
			throw new IllegalStateException("Your update request could not be processed. Please contact support");
		}
		mergerAssistant.merge(existing, entity, entityManager); 
		return domainMapper.toDomain(existing);
	}

	@Override
	public List<RentPayment> retrieveAll() {
		LOGGER.info("Retrieve all the rent payment entity objects");
		String query = "SELECT entity FROM RentPaymentEntity entity "
				+ "JOIN FETCH entity.obligation "
				+ "JOIN FETCH entity.recordedBy";
		List<RentPaymentEntity> entityList = entityManager
				.createQuery(query, RentPaymentEntity.class)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public List<RentPayment> retrieveAllByRentObligation(UUID obligationId) {
		LOGGER.info("Retrieve all the rent payment entity objects by rent obligation");
		String query = "SELECT entity FROM RentPaymentEntity entity "
				+ "JOIN FETCH entity.obligation "
				+ "JOIN FETCH entity.recordedBy "
				+ "WHERE entity.obligation.id = :objId";
		List<RentPaymentEntity> entityList = entityManager
				.createQuery(query, RentPaymentEntity.class)
				.setParameter("objId", obligationId)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public Optional<RentPayment> retrieveById(UUID id) {
		LOGGER.info("Retrieve the rent payment entity object by its identifier");
		String query = "SELECT entity FROM RentPaymentEntity entity "
				+ "JOIN FETCH entity.obligation "
				+ "JOIN FETCH entity.recordedBy "
				+ "WHERE entity.id = :objId";
		List<RentPaymentEntity> entityList = entityManager
				.createQuery(query, RentPaymentEntity.class)
				.setParameter("objId", id)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Optional.empty();
		}
		RentPayment entity = domainMapper.toDomain(entityList.getFirst());
		return Optional.of(entity);
	}
}
