package com.amoaful.apartment_management.apartment_application.mapper;

import java.util.List;

/**
 * Interface for Mapping Domain Entity to API Response
 * 
 * @author Emmanuel Enchill
 */
public interface ResponseMapper<E, R> {

	/**
	 * Map a domain entity object to an API response record object 
	 * @param response the API response record
	 * @return the mapped response record object
	 */
	R toResponse(E entity);

	/**
	 * Map collection of domain entity objects to collection of API response record objects
	 * @param response collection of the API response record objects
	 * @return the mapped response collection objects
	 */
	List<R> toResponseList(List<E> entityList);
}
