package com.amoaful.apartment_management.apartment_application.mapper;

import java.util.List;

/**
 * Interface for Mapping Collection of API Requests, Responses and Domain Entities
 * 
 * @author Emmanuel Enchill
 */
public interface ResponseCollectionMapper<E, R> {

	/**
	 * Map a domain entity object to an API response record object 
	 * @param response the API response record
	 * @param entity the domain entity
	 */
	void toResponse(R response, E entity);

	/**
	 * Map collection of domain entity objects to collection of API response record objects
	 * @param response collection of the API response record objects
	 * @param entity collection of the domain entity objects
	 */
	void toResponseList(List<R> responseList, List<E> entityList);
}
