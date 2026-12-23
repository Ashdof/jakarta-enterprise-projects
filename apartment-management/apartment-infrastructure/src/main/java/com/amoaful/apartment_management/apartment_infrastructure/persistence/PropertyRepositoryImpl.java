package com.amoaful.apartment_management.apartment_infrastructure.persistence;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_domain.repository.PropertyRepository;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.enums.other.ApartmentType;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Implementation of {@link PropertyRepository} Interface
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class PropertyRepositoryImpl implements PropertyRepository {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(PropertyRepositoryImpl.class);

	@PersistenceContext(unitName = "ApartmentPU")
	private EntityManager entityManager;
	
	private final DomainMapper<Property, PropertyEntity> domainMapper;
	private final EntityMapper<PropertyEntity, Property> entityMapper;
	
	private final EntityMergerAssistant<PropertyEntity, Property> mergerAssistant;
	
	@Inject
	public PropertyRepositoryImpl(EntityMergerAssistant<PropertyEntity, Property> mergerAssistant, DomainMapper<Property, PropertyEntity> domainMapper, 
			EntityMapper<PropertyEntity, Property> entityMapper) {
		
		this.mergerAssistant = Objects.requireNonNull(mergerAssistant, "Entity merger assistant for property entity cannot be null");
		
		this.domainMapper = Objects.requireNonNull(domainMapper, "Single mapper for property entity cannot be null");
		this.entityMapper = Objects.requireNonNull(entityMapper, "Collection mapper for property entity cannot be null"); 
	}

	public PropertyRepositoryImpl() {
		this.mergerAssistant = null;
		this.domainMapper = null;
		this.entityMapper = null;
	}

	@Override
	public Property persist(Property entity) {
		LOGGER.info("Persist property entity object");
		PropertyEntity obj = entityMapper.toEntity(entity);
		entityManager.persist(obj);
		return domainMapper.toDomain(obj);
	}

	@Override
	public Property modify(Property entity) {
		LOGGER.info("Update the modified property entity object");
		PropertyEntity existing = entityManager.find(PropertyEntity.class, entity.getId());
		if (ParseUtil.isStrictNullOrBlank(existing)) {
			LOGGER.error("Updating the modified property entity failed. The object was not found");
			throw new IllegalStateException("Your update request could not be processed. Please contact support");
		}
		mergerAssistant.merge(existing, entity, entityManager); 
		return domainMapper.toDomain(existing); 
	}

	@Override
	public List<Property> retrieveAll() {
		LOGGER.info("Retrieve all the property entity objects");
		List<PropertyEntity> entityList = entityManager
				.createQuery("FROM PropertyEntity", PropertyEntity.class)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Collections.emptyList();
		}
		return domainMapper.toDomainList(entityList);
	}

	@Override
	public List<Property> retrieveAllByType(ApartmentType type) {
		LOGGER.info("Retrieve all the property entity objects by apartment type");
		String query = "FROM PropertyEntity entity "
				+ "WHERE entity.type = :objType";
		List<PropertyEntity> entityList = entityManager
				.createQuery(query, PropertyEntity.class)
				.setParameter("objType", type)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Collections.emptyList();
		}
		return domainMapper.toDomainList(entityList);
	}

	@Override
	public Optional<Property> retrieveById(UUID id) {
		LOGGER.info("Retrieve the property entity object by its identifier");
		String query = "FROM PropertyEntity entity "
				+ "WHERE entity.id = :objId";
		List<PropertyEntity> entityList = entityManager
				.createQuery(query, PropertyEntity.class)
				.setParameter("objId", id)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Optional.empty();
		}
		Property entity = domainMapper.toDomain(entityList.getFirst());
		return Optional.of(entity);
	}
}
