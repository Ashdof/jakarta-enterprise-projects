package com.amoaful.apartment_management.apartment_shared.util;

import java.util.Locale;

/**
 * Utility for normalising labels and display codes
 * 
 * @author Emmanual Enchill
 */
public class NormaliseUtil {

	private NormaliseUtil() {}
	
	/**
	 * Normalise the provided {@code baseValue} into lower-case values, replacing all non-aphabetic 
	 * characters with hyphen 
	 * @param inputValue the input value to normalise
	 * @return the normalised input value
	 */
	public static String normaliseHyphenLabel(String inputValue) {
		if (ParseUtil.isNullOrBlank(inputValue)) {
			return "";
		}
		return inputValue.trim()
                .replaceAll("[^a-zA-Z0-9 _-]", "-")
                .replaceAll("\\s+", "-")
                .replaceAll("[/\\\\]", "-")
                .replaceAll("^-|-$", "-")
                .toLowerCase(Locale.ROOT);
	}
	
	/**
	 * Normalise the provided {@code baseValue} into lower-case values, replacing all non-aphabetic 
	 * characters with spaces 
	 * @param inputValue the input value to normalise
	 * @return the normalised input value
	 */
	public static String normaliseSpacedLabel(String inputValue) {
		if (ParseUtil.isNullOrBlank(inputValue)) {
			return "";
		}
		return inputValue.trim()
                .replaceAll("[^a-zA-Z0-9 _-]", " ")
                .replaceAll("\\s+", " ")
                .replaceAll("[/\\\\]", " ")
                .replaceAll("^-|-$", " ")
                .toLowerCase(Locale.ROOT);
	}
	
	/**
	 * Normalise the provided {@code baseValue} into lower-case values, removing all non-aphabetic 
	 * characters
	 * @param inputValue the input value to normalise
	 * @return the normalised input value
	 */
	public static String normaliseNonSpacedLabel(String inputValue) {
		if (ParseUtil.isNullOrBlank(inputValue)) {
			return "";
		}
		return inputValue.trim()
                .replaceAll("[^a-zA-Z0-9 _-]", "")
                .replaceAll("\\s+", "")
                .replaceAll("[/\\\\]", "")
                .replaceAll("^-|-$", "")
                .toLowerCase(Locale.ROOT);
	}
}
