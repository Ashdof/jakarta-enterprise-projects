package com.amoaful.apartment_management.apartment_infrastructure.mapping;

import com.amoaful.apartment_management.apartment_domain.model.Property;
import com.amoaful.apartment_management.apartment_infrastructure.entity.PropertyEntity;

/**
 * Interface for Mapping Single Entity
 * 
 * @author Emmanuel Enchill
 */
public interface PropertySingleMapper {
	Property toDomain(PropertyEntity entity);
	PropertyEntity toEntity(Property entity);
}
