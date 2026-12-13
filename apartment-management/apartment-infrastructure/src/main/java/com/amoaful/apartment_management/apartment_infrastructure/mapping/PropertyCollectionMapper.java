package com.amoaful.apartment_management.apartment_infrastructure.mapping;

import java.util.List;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;

/**
 * Interface for Mapping Collection of Property Entities
 * 
 * @author Emmanuel Enchill
 */
public interface PropertyCollectionMapper {
	List<Property> toDomainList(List<PropertyEntity> entityList);
	List<PropertyEntity> toEntityList(List<Property> entityList);
}
