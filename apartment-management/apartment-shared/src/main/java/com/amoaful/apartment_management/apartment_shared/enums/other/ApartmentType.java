package com.amoaful.apartment_management.apartment_shared.enums.other;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import com.amoaful.apartment_management.apartment_shared.util.NormaliseUtil;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * List of Types of Apartments
 * 
 * @author Emmanuel Enchill
 */
public enum ApartmentType {

	LUXURY("Luxury"),
	MIXED_USE("Mixed-use"),
	RESIDENTIAL("Residential"),
	SERVICED("Serviced"),
	;
	
	private final String label;
	
	ApartmentType(String label) {
		this.label = Objects.requireNonNull(label, "Label for apartment type cannot be null");
	}

	public String getLabel() {
		return label;
	}
	
	public static Optional<ApartmentType> fromLabel(String label) {
		if (ParseUtil.isNullOrBlank(label)) {
            return Optional.empty();
        }
		String normalised = NormaliseUtil.normaliseHyphenLabel(label);
		return Arrays.stream(values())
				.filter(type -> type.label.equalsIgnoreCase(normalised))
				.findFirst();
	}
}
