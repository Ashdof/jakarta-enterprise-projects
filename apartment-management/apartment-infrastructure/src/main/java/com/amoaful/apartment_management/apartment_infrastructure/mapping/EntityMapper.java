package com.amoaful.apartment_management.apartment_infrastructure.mapping;

import java.util.List;

/**
 * Interface for Mapping Domain Objects to Persistence Entity Objects
 * @param <E> the generic persistence entity
 * @param <D> the generic domain entity 
 * 
 * @author Emmanuel Enchill 
 */
public interface EntityMapper<E, D> {

	/**
	 * Map a domain object to an persistence entity object
	 * @param domain the domain object
	 * @return the mapped persistence entity object
	 */
	E toEntity(D domain);

	/**
	 * Map a collection of domain objects to a collection of persistence entity objects 
	 * @param domainList the collection of domain objects
	 * @return the mapped collection of persistence objects
	 */
	List<E> toEntityList(List<D> domainList);
}
