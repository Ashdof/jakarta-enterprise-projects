package com.amoaful.apartment_management.apartment_shared.enums.other;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

import com.amoaful.apartment_management.apartment_shared.util.NormaliseUtil;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * List of Types for Payment Methods
 * 
 * @author Emmanuel Enchill
 */
public enum PaymentMethodType {

	BANK_TRANSFER("Bank Transfer"),
	CASH("Cach"),
	CHEQUE("Cheque"),
	MOBILE_MONEY("Mobile Money"),
	OTHER("Other"),
	;
	
	private final String label;

	PaymentMethodType(String label) {
		this.label = Objects.requireNonNull(label, "Label for payment method type cannot be null");
	}

	public String getLabel() {
		return label;
	}

	public static Optional<PaymentMethodType> fromLabel(String label) { 
		if (ParseUtil.isNullOrBlank(label)) {
            return Optional.empty();
        }
		String normalised = NormaliseUtil.normaliseSpacedLabel(label);
		return Arrays.stream(values())
				.filter(type -> type.label.equalsIgnoreCase(normalised))
				.findFirst();
	}
}
