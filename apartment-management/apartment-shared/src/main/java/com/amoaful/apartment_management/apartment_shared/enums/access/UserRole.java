package com.amoaful.apartment_management.apartment_shared.enums.access;

import java.util.Objects;
import java.util.Set;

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
	            Permission.MANAGE_TENANTS,
	            Permission.CREATE_LEASE,
	            Permission.UPDATE_LEASE,
	            Permission.MANAGE_LEASES,
	            Permission.RECORD_RENT_PAYMENT,
	            Permission.VIEW_RENT_PAYMENTS,
	            Permission.VIEW_FINANCIAL_REPORTS,
	            Permission.MANAGE_USER_ACCOUNTS
	        )
	    ),

	    PROPERTY_MANAGER(
	    	Role.PROPERTY_MANAGER,
	        Set.of(
	            Permission.VIEW_PROPERTY,
	            Permission.CREATE_TENANT,
	            Permission.UPDATE_TENANT,
	            Permission.MANAGE_TENANTS,
	            Permission.CREATE_LEASE,
	            Permission.UPDATE_LEASE,
	            Permission.MANAGE_LEASES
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
}
