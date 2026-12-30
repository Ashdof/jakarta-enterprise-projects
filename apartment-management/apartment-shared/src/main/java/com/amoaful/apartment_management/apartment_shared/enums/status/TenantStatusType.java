package com.amoaful.apartment_management.apartment_shared.enums.status;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import com.amoaful.apartment_management.apartment_shared.util.NormaliseUtil;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * List of Types for Tenant Status
 * 
 * @author Emmanuel Enchill
 */
public enum TenantStatusType {

	ACTIVE("Active"),
	INACTIVE("Inactive"),
	BACKLISTED("Backlisted"),
	;
	
	private final String label;
	
	TenantStatusType(String label) {
		this.label = Objects.requireNonNull(label, "Label for tenant status type cannot be null");
	}
	
	public String getLabel() {
		return label;
	}

	public static Optional<TenantStatusType> fromLabel(String label) {
		if (ParseUtil.isNullOrBlank(label)) {
            return Optional.empty();
        }
		String normalised = NormaliseUtil.normaliseNonSpacedLabel(label);
		return Arrays.stream(values())
				.filter(type -> type.label.equalsIgnoreCase(normalised))
				.findFirst();
	}
}
