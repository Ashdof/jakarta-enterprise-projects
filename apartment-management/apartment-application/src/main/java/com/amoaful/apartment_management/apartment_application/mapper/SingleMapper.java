package com.amoaful.apartment_management.apartment_application.mapper;

/**
 * Interface for Mapping Single API Request, Response and Domain Entity
 * 
 * @author Emmanuel Enchill
 */
public interface SingleMapper<E, R> {

	/**
	 * Map an API request record object to a domain entity object
	 * @param entity the domain entity
	 * @param request the API request record
	 */
	void toEntity(E entity, R request);
	
	/**
	 * Map a domain entity object to an API response record object 
	 * @param response the API response record
	 * @param entity the domain entity
	 */
	void toResponse(R response, E entity);
}
