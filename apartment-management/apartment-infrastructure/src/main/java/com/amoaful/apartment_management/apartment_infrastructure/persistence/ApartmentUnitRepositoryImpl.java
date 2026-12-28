package com.amoaful.apartment_management.apartment_infrastructure.persistence;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.ApartmentUnit;
import com.amoaful.apartment_management.apartment_domain.repository.ApartmentUnitRepository;
import com.amoaful.apartment_management.apartment_infrastructure.entity.ApartmentUnitEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentUnitType;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Implementation of {@link ApartmentUnitRepository} Interface
 * 
 * @author Emmanuel Enchill
 */
public class ApartmentUnitRepositoryImpl implements ApartmentUnitRepository {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ApartmentUnitRepositoryImpl.class);
	
	@PersistenceContext(unitName = "ApartmentPU")
	private EntityManager entityManager;
	
	private final DomainMapper<ApartmentUnit, ApartmentUnitEntity> domainMapper;
	private final EntityMapper<ApartmentUnitEntity, ApartmentUnit> entityMapper;
	
	private final EntityMergerAssistant<ApartmentUnitEntity, ApartmentUnit> mergerAssistant;
	
	@Inject
	public ApartmentUnitRepositoryImpl(DomainMapper<ApartmentUnit, ApartmentUnitEntity> domainMapper, EntityMapper<ApartmentUnitEntity, ApartmentUnit> entityMapper, 
			EntityMergerAssistant<ApartmentUnitEntity, ApartmentUnit> mergerAssistant) {
		this.domainMapper = Objects.requireNonNull(domainMapper, "Domain mapper for apartment unit must not be null");
		this.entityMapper = Objects.requireNonNull(entityMapper, "Entity mapper for apartment unit must not be null");
		this.mergerAssistant = Objects.requireNonNull(mergerAssistant, "Entity merger assistant for apartment unit must not be null");
	}
	
	public ApartmentUnitRepositoryImpl() {
		this.mergerAssistant = null;
		this.domainMapper = null;
		this.entityMapper = null;
	}

	@Override
	public ApartmentUnit persist(ApartmentUnit entity) {
		LOGGER.info("Persist apartment unit entity object");
		ApartmentUnitEntity obj = entityMapper.toEntity(entity);
		entityManager.persist(obj);
		return domainMapper.toDomain(obj);
	}

	@Override
	public ApartmentUnit modify(ApartmentUnit entity) {
		LOGGER.info("Update the modified apartment unit entity object");
		ApartmentUnitEntity existing = entityManager.find(ApartmentUnitEntity.class, entity.getId());
		if (ParseUtil.isStrictNullOrBlank(existing)) {
			LOGGER.error("Updating the modified apartment unit entity failed. The object was not found");
			throw new IllegalStateException("Your update request could not be processed. Please contact support");
		}
		mergerAssistant.merge(existing, entity, entityManager); 
		return domainMapper.toDomain(existing);
	}

	@Override
	public List<ApartmentUnit> retrieveAll() {
		LOGGER.info("Retrieve all the apartment unit entity objects");
		String query = "SELECT entity FROM ApartmentUnitEntity entity "
				+ "JOIN FETCH entity.property";
		List<ApartmentUnitEntity> entityList = entityManager
				.createQuery(query, ApartmentUnitEntity.class)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public List<ApartmentUnit> retrieveAllByProperty(UUID propertyId) {
		LOGGER.info("Retrieve all the apartment unit entity objects of a property");
		String query = "SELECT entity FROM ApartmentUnitEntity entity "
				+ "JOIN FETCH entity.property "
				+ "WHERE entity.property.id = :objId";
		List<ApartmentUnitEntity> entityList = entityManager
				.createQuery(query, ApartmentUnitEntity.class)
				.setParameter("objId", propertyId)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public List<ApartmentUnit> retrieveAllByApartmentUnitType(ApartmentUnitType type) {
		LOGGER.info("Retrieve all the apartment unit entity objects of an apartment unit type");
		String query = "SELECT entity FROM ApartmentUnitEntity entity "
				+ "JOIN FETCH entity.property "
				+ "WHERE entity.unitType = :objType";
		List<ApartmentUnitEntity> entityList = entityManager
				.createQuery(query, ApartmentUnitEntity.class)
				.setParameter("objType", type)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public Optional<ApartmentUnit> retrieveById(UUID id) {
		LOGGER.info("Retrieve the apartment unit entity object by its identifier");
		String query = "SELECT entity FROM ApartmentUnitEntity entity "
				+ "JOIN FETCH entity.property "
				+ "WHERE entity.id = :objId";
		List<ApartmentUnitEntity> entityList = entityManager
				.createQuery(query, ApartmentUnitEntity.class)
				.setParameter("objId", id)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Optional.empty();
		} 
		ApartmentUnit entity = domainMapper.toDomain(entityList.getFirst());
		return Optional.of(entity);
	}

}
