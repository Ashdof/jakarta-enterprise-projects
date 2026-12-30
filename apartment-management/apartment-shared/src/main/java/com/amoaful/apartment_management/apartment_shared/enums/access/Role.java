package com.amoaful.apartment_management.apartment_shared.enums.access;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import com.amoaful.apartment_management.apartment_shared.util.NormaliseUtil;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * List of Role Types
 * 
 * @author Emmanuel Enchill
 */
public enum Role {

	SYSTEM_ADMINISTRATOR("System Administrator"),
    PROPERTY_MANAGER("Property Manager"),
    ACCOUNTANT("Accountant"),
    ;

	private final String label;
	
	Role(String label) {
		this.label = Objects.requireNonNull(label, "Label for role must not be null");
	}

	public String getLabel() {
		return label;
	}
	
	public static Optional<Role> fromLabel(String label) {
		if (ParseUtil.isNullOrBlank(label)) {
            return Optional.empty();
        }
		String normalised = NormaliseUtil.normaliseSpacedLabel(label);
		return Arrays.stream(values())
				.filter(type -> type.label.equalsIgnoreCase(normalised))
				.findFirst();
	}
}
