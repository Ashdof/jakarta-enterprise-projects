package com.amoaful.apartment_management.apartment_shared.util;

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
}
