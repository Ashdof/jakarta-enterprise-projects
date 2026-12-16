package com.amoaful.apartment_management.apartment_infrastructure.merge;

/**
 * Utility Interface for Manual Merging of Modified Entities
 * @param <T> Generic Entity
 * 
 * @author Emmanuel Enchill 
 */
public interface EntityMergerAssistant<T, E> {
	void merge(T target, E source);
}
