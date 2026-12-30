package com.amoaful.apartment_management.apartment_shared.enums.status;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import com.amoaful.apartment_management.apartment_shared.util.NormaliseUtil;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * List of Types for Rent Status
 * 
 * @author Emmanuel Enchill
 */
public enum RentStatusType {

	PAID("Paid"),
	PARTIALLY_PAID("Partially Paid"),
	OVERDUE("Overdue"),
	UNPAID("Unpaid"),
	WAIVED("Waived"),
	;
	
	private final String label;
	
	RentStatusType(String label) {
		this.label = Objects.requireNonNull(label, "Label for rent status type cannot be null");
	}
	
	public String getLabel() {
		return label;
	}

	public static Optional<RentStatusType> fromLabel(String label) { 
		if (ParseUtil.isNullOrBlank(label)) {
            return Optional.empty();
        }
		String normalised = NormaliseUtil.normaliseSpacedLabel(label);
		return Arrays.stream(values())
				.filter(type -> type.label.equalsIgnoreCase(normalised))
				.findFirst();
	}
}
