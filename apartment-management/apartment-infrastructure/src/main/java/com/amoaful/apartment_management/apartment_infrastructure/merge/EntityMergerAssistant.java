package com.amoaful.apartment_management.apartment_infrastructure.merge;

import jakarta.persistence.EntityManager;

/**
 * Utility Interface for Manual Merging of Modified Entities
 * @param <T> Generic Persistence Entity
 * @param <E> Generic Domain Entity
 * 
 * @author Emmanuel Enchill 
 */
public interface EntityMergerAssistant<T, E> {
	void merge(T target, E source, EntityManager entityManager);
}
