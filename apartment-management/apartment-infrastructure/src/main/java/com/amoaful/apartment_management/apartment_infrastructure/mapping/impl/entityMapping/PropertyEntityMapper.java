package com.amoaful.apartment_management.apartment_infrastructure.mapping.impl.entityMapping;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;
import com.amoaful.apartment_management.apartment_infrastructure.mapping.EntityMapper;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Implementation of {@link EntityMapper} Interface for Mapping {@link PropertyEntity} Objects to 
 * {@link Property} Domain Objects
 * 
 * @author Emmanuel Enchill
 */
@ApplicationScoped
public class PropertyEntityMapper implements EntityMapper<PropertyEntity, Property> {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(PropertyEntityMapper.class);

	@Override
	public PropertyEntity toEntity(Property domain) {
		LOGGER.info("Map a single property domain object to its persistence entity object");

		if (ParseUtil.isStrictNullOrBlank(domain)) {
			LOGGER.error("The property domain object to map to its persistence context entity object is invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		PropertyEntity entity = new PropertyEntity();
		entity.setId(domain.getId());

		if (domain.isActive() != null) {
			entity.setActive(domain.isActive());
		}

		if (!ParseUtil.isNullOrBlank(domain.getCode())) {
			entity.setCode(domain.getCode());
		}
		if (!ParseUtil.isNullOrBlank(domain.getName())) {
			entity.setName(domain.getName());
		}
		if (domain.getType() != null) {
			entity.setType(domain.getType());
		}
		if (!ParseUtil.isNullOrBlank(domain.getAddress())) {
			entity.setAddress(domain.getAddress());
		}
		if (!ParseUtil.isNullOrBlank(domain.getCountry())) {
			entity.setCountry(domain.getCountry());
		}
		if (!ParseUtil.isNullOrBlank(domain.getRegion())) {
			entity.setRegion(domain.getRegion());
		}
		if (!ParseUtil.isNullOrBlank(domain.getCity())) {
			entity.setCity(domain.getCity());
		}
		if (domain.getTotalFloors() != null) {
			entity.setTotalFloors(domain.getTotalFloors());
		}
		if (domain.getCreatedAt() != null) {
			entity.setCreatedAt(domain.getCreatedAt());
		}
		if (!ParseUtil.isNullOrBlank(domain.getDescription())) {
			entity.setDescription(domain.getDescription());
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

		LOGGER.info("Mapped a single domain property object to its persistence entity object");
		return entity;
	}

	@Override
	public List<PropertyEntity> toEntityList(List<Property> domainList) {
		LOGGER.info("Map collection of domain property objects to their persistence entity objects");
		
		if (ParseUtil.isNullOrBlank(domainList)) {
			LOGGER.error("The domain property objects to map to their persistence context entity objects are invalid");
			throw new IllegalArgumentException("Something went wrong. Your request could not be processed");
		}
		
		List<PropertyEntity> objList = domainList.stream()
				.map(domain -> {
					PropertyEntity entity = new PropertyEntity();
					entity.setId(domain.getId());
					entity.setActive(domain.isActive());

					if (!ParseUtil.isNullOrBlank(domain.getCode())) {
						entity.setCode(domain.getCode());
					}
					if (!ParseUtil.isNullOrBlank(domain.getName())) {
						entity.setName(domain.getName());
					}
					if (domain.getType() != null) {
						entity.setType(domain.getType());
					}
					if (!ParseUtil.isNullOrBlank(domain.getAddress())) {
						entity.setAddress(domain.getAddress());
					}
					if (!ParseUtil.isNullOrBlank(domain.getCountry())) {
						entity.setCountry(domain.getCountry());
					}
					if (!ParseUtil.isNullOrBlank(domain.getRegion())) {
						entity.setRegion(domain.getRegion());
					}
					if (!ParseUtil.isNullOrBlank(domain.getCity())) {
						entity.setCity(domain.getCity());
					}
					if (domain.getTotalFloors() != null) {
						entity.setTotalFloors(domain.getTotalFloors());
					}
					if (domain.getCreatedAt() != null) {
						entity.setCreatedAt(domain.getCreatedAt());
					}
					if (!ParseUtil.isNullOrBlank(domain.getDescription())) {
						entity.setDescription(domain.getDescription());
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
		
		LOGGER.info("Mapped collection of domain property objects to their persistence entity objects");
		return objList;
	}

}
