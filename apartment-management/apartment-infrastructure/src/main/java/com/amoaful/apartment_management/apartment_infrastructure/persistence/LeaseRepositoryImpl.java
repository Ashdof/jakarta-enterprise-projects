package com.amoaful.apartment_management.apartment_infrastructure.persistence;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Lease;
import com.amoaful.apartment_management.apartment_domain.repository.LeaseRepository;
import com.amoaful.apartment_management.apartment_infrastructure.entity.LeaseEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Implementation of {@link LeaseRepository} Interface
 * 
 * @author Emmanuel Enchill
 */
public class LeaseRepositoryImpl implements LeaseRepository {

	private static final Logger LOGGER = LoggerFactory.getLogger(LeaseRepositoryImpl.class);
	
	@PersistenceContext(unitName = "ApartmentPU")
	private EntityManager entityManager;
	
	private final DomainMapper<Lease, LeaseEntity> domainMapper;
	private final EntityMapper<LeaseEntity, Lease> entityMapper;
	
	private final EntityMergerAssistant<LeaseEntity, Lease> mergerAssistant;

	@Inject
	public LeaseRepositoryImpl(DomainMapper<Lease, LeaseEntity> domainMapper, EntityMapper<LeaseEntity, Lease> entityMapper, 
			EntityMergerAssistant<LeaseEntity, Lease> mergerAssistant) {
		this.domainMapper = Objects.requireNonNull(domainMapper, "Domain mapper for lease must not be null");
		this.entityMapper = Objects.requireNonNull(entityMapper, "Entity mapper for lease must not be null");
		this.mergerAssistant = Objects.requireNonNull(mergerAssistant, "Entity merger assistant for lease must not be null");
	}
	
	public LeaseRepositoryImpl() {
		this.mergerAssistant = null;
		this.domainMapper = null;
		this.entityMapper = null;
	}
	
	@Override
	public Lease persist(Lease entity) {
		LOGGER.info("Persist lease entity object");
		LeaseEntity obj = entityMapper.toEntity(entity);
		entityManager.persist(obj);
		return domainMapper.toDomain(obj);
	}

	@Override
	public Lease modify(Lease entity) {
		LOGGER.info("Update the modified lease entity object");
		LeaseEntity existing = entityManager.find(LeaseEntity.class, entity.getId());
		if (ParseUtil.isStrictNullOrBlank(existing)) {
			LOGGER.error("Updating the modified lease entity failed. The object was not found");
			throw new IllegalStateException("Your update request could not be processed. Please contact support");
		}
		mergerAssistant.merge(existing, entity, entityManager); 
		return domainMapper.toDomain(existing);
	}

	@Override
	public List<Lease> retrieveAll() {
		LOGGER.info("Retrieve all the lease entity objects");
		String query = "SELECT entity FROM LeaseEntity entity "
				+ "JOIN FETCH entity.tenant "
				+ "JOIN FETCH entity.apartmentUnit";
		List<LeaseEntity> entityList = entityManager
				.createQuery(query, LeaseEntity.class)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public List<Lease> retrieveAllByTenant(UUID tenantId) {
		LOGGER.info("Retrieve all the lease entity objects of a tenant");
		String query = "SELECT entity FROM LeaseEntity entity "
				+ "JOIN FETCH entity.tenant "
				+ "JOIN FETCH entity.apartmentUnit "
				+ "WHERE entity.tenant.id = :objId";
		List<LeaseEntity> entityList = entityManager
				.createQuery(query, LeaseEntity.class)
				.setParameter("objId", tenantId)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public Optional<Lease> retrieveById(UUID id) {
		LOGGER.info("Retrieve the lease entity object by its identifier");
		String query = "SELECT entity FROM LeaseEntity entity "
				+ "JOIN FETCH entity.tenant "
				+ "JOIN FETCH entity.apartmentUnit "
				+ "WHERE entity.id = :objId";
		List<LeaseEntity> entityList = entityManager
				.createQuery(query, LeaseEntity.class)
				.setParameter("objId", id)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Optional.empty();
		}
		Lease entity = domainMapper.toDomain(entityList.getFirst());
		return Optional.of(entity);
	}
}
