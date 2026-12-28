package com.amoaful.apartment_management.apartment_infrastructure.mapping;

import java.util.List;

/**
 * Interface for Mapping Persistence Entity Objects to Domain Objects
 * @param <D> the generic domain entity
 * @param <E> the generic persistence entity
 * 
 * @author Emmanuel Enchill 
 */
public interface DomainMapper<D, E> {
	
	/**
	 * Map an persistence entity object to a domain object
	 * @param entity the persistence entity object
	 * @return the mapped domain object
	 */
	D toDomain(E entity);

	/**
	 * Map a collection of persistence entity objects to a collection of domain objects
	 * @param entityList the persistence entity objects
	 * @return the mapped domain objects
	 */
	List<D> toDomainList(List<E> entityList);
}
