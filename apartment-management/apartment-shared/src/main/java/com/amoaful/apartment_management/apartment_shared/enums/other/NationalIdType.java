package com.amoaful.apartment_management.apartment_shared.enums.other;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import com.amoaful.apartment_management.apartment_shared.util.NormaliseUtil;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * List of Types for National Identification
 * 
 * @author Emmanuel Enchill
 */
public enum NationalIdType {

	DRIVERS_LICENSE("Drivers License"),
	GHANA_CARD("Ghana Card"),
	NHIS_CARD("NHIS Card"),
	OTHER("Other"),
	PASSPORT("Passport"),
	VOTER_ID_CARD("Voter ID Card"),
	;
	
	private final String label;
	
	NationalIdType(String label) {
		this.label = Objects.requireNonNull(label, "Label for national identification type cannot be null");
	}
	
	public String getLabel() {
		return label;
	}

	public static Optional<NationalIdType> fromLabel(String label) { 
		if (ParseUtil.isNullOrBlank(label)) {
            return Optional.empty();
        }
		String normalised = NormaliseUtil.normaliseSpacedLabel(label);
		return Arrays.stream(values())
				.filter(type -> type.label.equalsIgnoreCase(normalised))
				.findFirst();
	}
}
