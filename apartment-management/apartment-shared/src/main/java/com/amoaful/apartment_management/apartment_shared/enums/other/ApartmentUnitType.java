package com.amoaful.apartment_management.apartment_shared.enums.other;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import com.amoaful.apartment_management.apartment_shared.util.NormaliseUtil;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * List of Type of Apartment Units
 * 
 * @author Emmanuel Enchill
 */
public enum ApartmentUnitType {

	STUDIO("Studio"),
	BEDSITTER("Bedsitter"),
	ONE_BEDROOM_SELF_CONTAINED("One Bedroom"),
	TWO_BEDROOM_SELF_CONTAINED("Two Bedroom"),
	THREE_BEDROOM_SELF_CONTAINED("Three Bedroom"),
	FOUR_BEDROOM_SELF_CONTAINED("Four Bedroom"),
	DUPLEX("Duplex"),
	PENTHOUSE("Penthouse"),
	;
	
	private final String label;
	
	ApartmentUnitType(String label) {
		this.label = Objects.requireNonNull(label, "Label for apartment unit type cannot be null");
	}
	
	public String getLabel() {
		return label;
	}

	public static Optional<ApartmentUnitType> fromLabel(String label) {
		if (ParseUtil.isNullOrBlank(label)) {
            return Optional.empty();
        }
		String normalised = NormaliseUtil.normaliseSpacedLabel(label);
		return Arrays.stream(values())
				.filter(type -> type.label.equalsIgnoreCase(normalised))
				.findFirst();
	}
}
