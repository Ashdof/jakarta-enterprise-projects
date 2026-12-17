package com.amoaful.apartment_management.apartment_application.mapper;

import java.util.List;

/**
 * Interface for Mapping Single API Request, and Domain Entity
 * 
 * @author Emmanuel Enchill
 */
public interface RequestMapper<E, R> {

	/**
	 * Map an API request record object to a domain entity object
	 * @param entity the domain entity
	 * @param request the API request record
	 */
	E toEntity(R request);
	
	/**
	 * Map collection of API request record objects to collection of domain entity objects
	 * @param entityList collection of the domain entity objects
	 * @param requestList collection of the API request record objects
	 */
	List<E> toEntityList(List<R> requestList);
}
