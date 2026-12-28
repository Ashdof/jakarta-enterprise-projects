package com.amoaful.apartment_management.apartment_infrastructure.persistence;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.RentObligation;
import com.amoaful.apartment_management.apartment_domain.repository.RentObligationRepository;
import com.amoaful.apartment_management.apartment_infrastructure.entity.RentObligationEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.enums.status.RentStatusType;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Implementation of {@link RentObligationRepository} Interface
 * 
 * @author Emmanuel Enchill
 */
public class RentObligationRepositoryImpl implements RentObligationRepository {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(RentObligationRepositoryImpl.class);

	@PersistenceContext(unitName = "ApartmentPU")
	private EntityManager entityManager;
	
	private final DomainMapper<RentObligation, RentObligationEntity> domainMapper;
	private final EntityMapper<RentObligationEntity, RentObligation> entityMapper;
	
	private final EntityMergerAssistant<RentObligationEntity, RentObligation> mergerAssistant;
	
	@Inject
	public RentObligationRepositoryImpl(DomainMapper<RentObligation, RentObligationEntity> domainMapper, EntityMapper<RentObligationEntity, RentObligation> entityMapper, 
			EntityMergerAssistant<RentObligationEntity, RentObligation> mergerAssistant) {
		this.domainMapper = Objects.requireNonNull(domainMapper, "Domain mapper for rent obligation must not be null");
		this.entityMapper = Objects.requireNonNull(entityMapper, "Entity mapper for rent obligation must not be null");
		this.mergerAssistant = Objects.requireNonNull(mergerAssistant, "Entity merger assistant for rent obligation must not be null");
	}
	
	public RentObligationRepositoryImpl() {
		this.mergerAssistant = null;
		this.domainMapper = null;
		this.entityMapper = null;
	}

	@Override
	public RentObligation persist(RentObligation entity) {
		LOGGER.info("Persist rent obligation entity object");
		RentObligationEntity obj = entityMapper.toEntity(entity);
		entityManager.persist(obj);
		return domainMapper.toDomain(obj);
	}

	@Override
	public RentObligation modify(RentObligation entity) {
		LOGGER.info("Update the modified rent obligation entity object");
		RentObligationEntity existing = entityManager.find(RentObligationEntity.class, entity.getId());
		if (ParseUtil.isStrictNullOrBlank(existing)) {
			LOGGER.error("Updating the modified rent obligation entity failed. The object was not found");
			throw new IllegalStateException("Your update request could not be processed. Please contact support");
		}
		mergerAssistant.merge(existing, entity, entityManager); 
		return domainMapper.toDomain(existing);
	}

	@Override
	public List<RentObligation> retrieveAll() {
		LOGGER.info("Retrieve all the rent obligation entity objects");
		String query = "SELECT entity FROM RentObligationEntity entity "
				+ "JOIN FETCH entity.lease";
		List<RentObligationEntity> entityList = entityManager
				.createQuery(query, RentObligationEntity.class)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public List<RentObligation> retrieveAllByLease(UUID leaseId) {
		LOGGER.info("Retrieve all the rent obligation entity objects of a lease");
		String query = "SELECT entity FROM RentObligationEntity entity "
				+ "JOIN FETCH entity.lease "
				+ "WHERE entity.lease.id = :objId";
		List<RentObligationEntity> entityList = entityManager
				.createQuery(query, RentObligationEntity.class)
				.setParameter("objId", leaseId)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public List<RentObligation> retrieveAllByStatus(RentStatusType type) {
		LOGGER.info("Retrieve all the rent obligation entity objects of a rent status type");
		String query = "SELECT entity FROM RentObligationEntity entity "
				+ "JOIN FETCH entity.lease "
				+ "WHERE entity.rentStatus = :objType";
		List<RentObligationEntity> entityList = entityManager
				.createQuery(query, RentObligationEntity.class)
				.setParameter("objType", type)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public Optional<RentObligation> retrieveById(UUID id) {
		LOGGER.info("Retrieve the rent obligation entity object by its identifier");
		String query = "SELECT entity FROM RentObligationEntity entity "
				+ "JOIN FETCH entity.lease "
				+ "WHERE entity.id = :objId";
		List<RentObligationEntity> entityList = entityManager
				.createQuery(query, RentObligationEntity.class)
				.setParameter("objId", id)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Optional.empty();
		}
		RentObligation entity = domainMapper.toDomain(entityList.getFirst());
		return Optional.of(entity);
	}
}
