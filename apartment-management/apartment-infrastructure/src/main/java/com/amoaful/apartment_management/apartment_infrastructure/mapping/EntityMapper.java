package com.amoaful.apartment_management.apartment_infrastructure.mapping;

import java.util.List;

/**
 * Interface for Mapping Domain Objects to Infrastructure Entity Objects 
 * 
 * @author Emmanuel Enchill 
 */
public interface EntityMapper<E, D> {

	/**
	 * Map a domain object to an infrastructure entity object
	 * @param domain the domain object
	 * @return the mapped infrastructure entity object
	 */
	E toDntity(D domain);

	/**
	 * Map a collection of domain objects to a collection of infrastructure entity objects 
	 * @param domainList the collection of domain objects
	 * @return the mapped collection of infrastructure objects
	 */
	List<E> toEntityList(List<D> domainList);
}
