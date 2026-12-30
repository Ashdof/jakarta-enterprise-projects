package com.amoaful.apartment_management.apartment_shared.enums.status;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import com.amoaful.apartment_management.apartment_shared.util.NormaliseUtil;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * List of Unit Status Types
 * 
 * @author Emmanuel Enchill
 */
public enum UnitStatusType {

	AVAILABLE("Available"),
	OCCUPIED("Occupied"),
	RESERVED("Reserved"),
	UNDER_MAINTENANCE("Under Maintenance"),
	INACTIVE("Inactive"),
	;
	
	private final String label;
	
	UnitStatusType(String label) {
		this.label = Objects.requireNonNull(label, "Label for apartment unit status type cannot be null");
	}
	
	public String getLabel() {
		return label;
	}

	public static Optional<UnitStatusType> fromLabel(String label) {
		if (ParseUtil.isNullOrBlank(label)) {
            return Optional.empty();
        }
		String normalised = NormaliseUtil.normaliseSpacedLabel(label);
		return Arrays.stream(values())
				.filter(type -> type.label.equalsIgnoreCase(normalised))
				.findFirst();
	}
}
