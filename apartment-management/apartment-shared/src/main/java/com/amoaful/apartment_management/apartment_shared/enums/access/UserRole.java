package com.amoaful.apartment_management.apartment_shared.enums.access;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import com.amoaful.apartment_management.apartment_shared.util.NormaliseUtil;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * List of User Roles and Permissions
 * 
 * @author Emmanuel Enchill
 */
public enum UserRole {

	SYSTEM_ADMINISTRATOR(
			Role.SYSTEM_ADMINISTRATOR,
	        Set.of(
	            Permission.CREATE_PROPERTY,
	            Permission.UPDATE_PROPERTY,
	            Permission.DELETE_PROPERTY,
	            Permission.VIEW_PROPERTY,
	            Permission.CREATE_TENANT,
	            Permission.UPDATE_TENANT,
	            Permission.VIEW_TENANT,
	            Permission.DELETE_TENANT,
	            Permission.RESTORE_TENANT,
	            Permission.CREATE_LEASE,
	            Permission.UPDATE_LEASE,
	            Permission.VIEW_LEASE,
	            Permission.RECORD_RENT_PAYMENT,
	            Permission.VIEW_RENT_PAYMENTS,
	            Permission.UPDATE_RENT_PAYMENT,
	            Permission.VIEW_FINANCIAL_REPORTS,
	            Permission.CREATE_USER_ACCOUNT,
	            Permission.VIEW_USER_ACCOUNT,
	            Permission.UPDATE_USER_ACCOUNT,
	            Permission.DELETE_USER_ACCOUNT,
	            Permission.RESTORE_USER_ACCOUNT
	        )
	    ),

	    PROPERTY_MANAGER(
	    	Role.PROPERTY_MANAGER,
	        Set.of(
	            Permission.VIEW_PROPERTY,
	            Permission.CREATE_TENANT,
	            Permission.UPDATE_TENANT,
	            Permission.VIEW_TENANT,
	            Permission.CREATE_LEASE,
	            Permission.UPDATE_LEASE,
	            Permission.VIEW_LEASE
	        )
	    ),

	    ACCOUNTANT(
	    	Role.ACCOUNTANT,
	        Set.of(
	            Permission.VIEW_PROPERTY,
	            Permission.RECORD_RENT_PAYMENT,
	            Permission.VIEW_RENT_PAYMENTS,
	            Permission.VIEW_FINANCIAL_REPORTS
	        )
	    )
    ;
	
	private final Role role;
	private final Set<Permission> permissions;
	
	UserRole(Role role, Set<Permission> permissions) {
		this.role = Objects.requireNonNull(role, "Role for user must not be null");
		this.permissions = Objects.requireNonNull(permissions, "Set of permissions for role must not be null");
	}

	public Role getRole() {
		return role;
	}

	public Set<Permission> getPermissions() {
		return permissions;
	}

	public boolean hasPermission(Permission permission) {
        return permissions.contains(permission);
    }
	
	public static Optional<UserRole> fromRole(String label) {
		if (ParseUtil.isNullOrBlank(label)) {
            return Optional.empty();
        }
		String normalised = NormaliseUtil.normaliseSpacedLabel(label);
		return Arrays.stream(values())
				.filter(type -> type.role.getLabel().equalsIgnoreCase(normalised))
				.findFirst();
	}
}
