package com.amoaful.apartment_management.apartment_shared.util;

import java.util.Collection;

import com.amoaful.apartment_management.apartment_shared.service.Identity;

/**
 * Utility for parsing values and types
 * 
 * @author Emmanual Enchill
 */
public class ParseUtil {

	private ParseUtil() {}
	
	/**
	 * Check whether the {@code value} is either null or blank
	 * @param value the provided value to check
	 * @return true if it is either null or blank
	 */
	public static boolean isNullOrBlank(String value) {
		return value == null || value.isBlank();
	}

    /**
     * Check whether the provided collection of objects is null or empty
     *
     * @param value the String value to check
     * @return true if it is either null, or blank
     */
    public static boolean isNullOrBlank(Collection<?> value) {
        return value == null || value.isEmpty();
    }

    /**
     * Strictly check whether the provided entity object is null or has a null/blank ID
     * <p>
     *     Prefer to use the <b>STRICT</b> mode in processes involving existing
     *     objects from the datasource. Example processes:
     *     <ul>
     *         <i>Updating objects</i>
     *         <i>Initializing lazy objects in fetch utility</i>
     *         <i>Merging object attributes during modification</i>
     *     </ul>
     * </p>
     *
     * @param value the object
     * @return true if either the object is null or its ID is null or blank
     * @param <T> generic object
     */
    public static <T extends Identity> boolean isStrictNullOrBlank(T value) {
        return value == null || value.getId() == null;
    }
    
    /**
     * Moderately check whether the provided entity object is null but skip ID
     * <p>
     *     Prefer to use the <b>MOD</b> mode in processes involving new
     *     objects from the client. Example processes:
     *     <ul>
     *         <i>Persisting new objects</i>
     *     </ul>
     * </p>
     *
     * @param value the object
     * @return true if either the object is null or its ID is null or blank
     * @param <T> generic object
     */
    public static <T extends Identity> boolean isModNullOrBlank(T value) {
        return value == null;
    }
}
