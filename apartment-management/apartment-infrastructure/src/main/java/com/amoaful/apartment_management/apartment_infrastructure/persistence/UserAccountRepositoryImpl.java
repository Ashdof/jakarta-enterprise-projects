package com.amoaful.apartment_management.apartment_infrastructure.persistence;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.UserAccount;
import com.amoaful.apartment_management.apartment_domain.repository.UserAccountRepository;
import com.amoaful.apartment_management.apartment_infrastructure.entity.UserAccountEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.DomainMapper;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_infrastructure.merge.EntityMergerAssistant;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Implementation of {@link UserAccountRepository} Interface
 * 
 * @author Emmanuel Enchill
 */
public class UserAccountRepositoryImpl implements UserAccountRepository {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountRepositoryImpl.class);
	
	@PersistenceContext(unitName = "ApartmentPU")
	private EntityManager entityManager;
	
	private final DomainMapper<UserAccount, UserAccountEntity> domainMapper;
	private final EntityMapper<UserAccountEntity, UserAccount> entityMapper;

	private final EntityMergerAssistant<UserAccountEntity, UserAccount> mergerAssistant;
	
	@Inject
	public UserAccountRepositoryImpl(DomainMapper<UserAccount, UserAccountEntity> domainMapper, EntityMapper<UserAccountEntity, UserAccount> entityMapper, 
			EntityMergerAssistant<UserAccountEntity, UserAccount> mergerAssistant) {
		this.domainMapper = Objects.requireNonNull(domainMapper, "Domain mapper for user account must not be null");
		this.entityMapper = Objects.requireNonNull(entityMapper, "Entity mapper for user account must not be null");
		this.mergerAssistant = Objects.requireNonNull(mergerAssistant, "Entity merger assistant for user account must not be null");
	}
	
	public UserAccountRepositoryImpl() {
		this.mergerAssistant = null;
		this.domainMapper = null;
		this.entityMapper = null;
	}

	@Override
	public UserAccount persist(UserAccount entity) {
		LOGGER.info("Persist user account entity object");
		UserAccountEntity obj = entityMapper.toEntity(entity);
		entityManager.persist(obj);
		return domainMapper.toDomain(obj);
	}

	@Override
	public UserAccount modify(UserAccount entity) {
		LOGGER.info("Update the modified user account entity object");
		UserAccountEntity existing = entityManager.find(UserAccountEntity.class, entity.getId());
		if (ParseUtil.isStrictNullOrBlank(existing)) {
			LOGGER.error("Updating the modified user account entity failed. The object was not found");
			throw new IllegalStateException("Your update request could not be processed. Please contact support");
		}
		mergerAssistant.merge(existing, entity, entityManager); 
		return domainMapper.toDomain(existing); 
	}

	@Override
	public List<UserAccount> retrieveAll() {
		LOGGER.info("Retrieve all the user account entity objects");
		List<UserAccountEntity> entityList = entityManager
				.createQuery("FROM UserAccountEntity", UserAccountEntity.class)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Collections.emptyList() : 
				domainMapper.toDomainList(entityList);
	}

	@Override
	public Optional<UserAccount> retrieveById(UUID id) {
		LOGGER.info("Retrieve the user account entity object by its identifier");
		String query = "FROM UserAccountEntity entity "
				+ "WHERE entity.id = :objId";
		List<UserAccountEntity> entityList = entityManager
				.createQuery(query, UserAccountEntity.class)
				.setParameter("objId", id)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Optional.empty();
		}
		UserAccount entity = domainMapper.toDomain(entityList.getFirst());
		return Optional.of(entity);
	}

	@Override
	public Optional<UserAccount> retrieveByEmail(String email) {
		LOGGER.info("Retrieve the user account entity object by email address");
		String query = "FROM UserAccountEntity entity "
				+ "WHERE entity.emailAddress = :objEmail";
		List<UserAccountEntity> entityList = entityManager
				.createQuery(query, UserAccountEntity.class)
				.setParameter("objEmail", email)
				.getResultList();
		if (ParseUtil.isNullOrBlank(entityList)) {
			return Optional.empty();
		}
		UserAccount entity = domainMapper.toDomain(entityList.getFirst());
		return Optional.of(entity);
	}

	@Override
	public Optional<UUID> retrieveIdByEmail(String email) {
		LOGGER.info("Retrieve the identifier of the user account entity object by email address");
		String query = "FROM UserAccountEntity entity "
				+ "WHERE entity.emailAddress = :objEmail";
		List<UserAccountEntity> entityList = entityManager
				.createQuery(query, UserAccountEntity.class)
				.setParameter("objEmail", email)
				.getResultList();
		return ParseUtil.isNullOrBlank(entityList) ? 
				Optional.empty() : 
				Optional.of(entityList.getFirst().getId());
	}
}
