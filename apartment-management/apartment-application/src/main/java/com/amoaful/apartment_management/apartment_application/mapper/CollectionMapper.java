package com.amoaful.apartment_management.apartment_application.mapper;

import java.util.List;

/**
 * Interface for Mapping Collection of API Requests, Responses and Domain Entities
 * 
 * @author Emmanuel Enchill
 */
public interface CollectionMapper<E, R> {

	/**
	 * Map collection of API request record objects to collection of domain entity objects
	 * @param entityList collection of the domain entity objects
	 * @param requestList collection of the API request record objects
	 */
	void toEntityList(List<E> entityList, List<R> requestList);
	
	/**
	 * Map collection of domain entity objects to collection of API response record objects
	 * @param response collection of the API response record objects
	 * @param entity collection of the domain entity objects
	 */
	void toResponseList(List<R> responseList, List<E> entityList);
}
