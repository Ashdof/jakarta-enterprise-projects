package com.amoaful.apartment_management.apartment_infrastructure.mapping;

import java.util.List;

/**
 * Interface for Mapping Infrastructure Entity Objects to Domain Objects
 * 
 * @author Emmanuel Enchill 
 */
public interface DomainMapper<D, E> {
	
	/**
	 * Map an infrastructure entity object to a domain object
	 * @param entity the infrastructure entity object
	 * @return the mapped domain object
	 */
	D toDomain(E entity);

	/**
	 * Map a collection of infrastructure entity objects to a collection of domain objects
	 * @param entityList the infrastructure entity objects
	 * @return the mapped domain objects
	 */
	List<D> toDomainList(List<E> entityList);
}
