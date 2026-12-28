package com.amoaful.apartment_management.apartment_infrastructure.persistence;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Tenant;
import com.amoaful.apartment_management.apartment_domain.repository.TenantRepository;
import com.amoaful.apartment_management.apartment_infrastructure.entity.TenantEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Implementation of {@link TenantRepository} Interface
 * 
 * @author Emmanuel Enchill
 */
public class TenantRepositoryImpl implements TenantRepository {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(TenantRepositoryImpl.class);
	
	@PersistenceContext(unitName = "ApartmentPU")
	private EntityManager entityManager;
	
	private final DomainMapper<Tenant, TenantEntity> domainMapper;
	private final EntityMapper<TenantEntity, Tenant> entityMapper;
	
	private final EntityMergerAssistant<TenantEntity, Tenant> mergerAssistant;
	
	@Inject
	public TenantRepositoryImpl(DomainMapper<Tenant, TenantEntity> domainMapper, EntityMapper<TenantEntity, Tenant> entityMapper, 
			EntityMergerAssistant<TenantEntity, Tenant> mergerAssistant) {
		this.domainMapper = Objects.requireNonNull(domainMapper, "Domain mapper for tenant must not be null");
		this.entityMapper = Objects.requireNonNull(entityMapper, "Entity mapper for tenant must not be null");
		this.mergerAssistant = Objects.requireNonNull(mergerAssistant, "Entity merger assistant for tenant must not be null");
	}
	
	public TenantRepositoryImpl() {
		this.mergerAssistant = null;
		this.domainMapper = null;
		this.entityMapper = null;
	}

	@Override
	public Tenant persist(Tenant entity) {
		LOGGER.info("Persist tenant entity object");
		TenantEntity obj = entityMapper.toEntity(entity);
		entityManager.persist(obj);
		return domainMapper.toDomain(obj);
	}

	@Override
	public Tenant modify(Tenant entity) {
		LOGGER.info("Update the modified tenant entity object");
		TenantEntity existing = entityManager.find(TenantEntity.class, entity.getId());
		if (ParseUtil.isStrictNullOrBlank(existing)) {
			LOGGER.error("Updating the modified tenant entity failed. The object was not found");
			throw new IllegalStateException("Your update request could not be processed. Please contact support");
		}
		mergerAssistant.merge(existing, entity, entityManager); 
		return domainMapper.toDomain(existing);
	}

	@Override
	public List<Tenant> retrieveAll() {
		LOGGER.info("Retrieve all the tenant entity objects");
		List<TenantEntity> entityList = entityManager
				.createQuery("FROM TenantEntity", TenantEntity.class)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public Optional<Tenant> retrieveById(UUID id) {
		LOGGER.info("Retrieve the tenant entity object by its identifier");
		String query = "FROM TenantEntity entity "
				+ "WHERE entity.id = :objId";
		List<TenantEntity> entityList = entityManager
				.createQuery(query, TenantEntity.class)
				.setParameter("objId", id)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Optional.empty();
		}
		Tenant entity = domainMapper.toDomain(entityList.getFirst());
		return Optional.of(entity);
	}
}
