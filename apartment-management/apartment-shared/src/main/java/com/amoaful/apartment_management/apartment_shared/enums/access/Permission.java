package com.amoaful.apartment_management.apartment_shared.enums.access;

/**
 * List of Permission Types
 * 
 * @author Emmanuel Enchill
 */
public enum Permission {

	CREATE_PROPERTY,
    UPDATE_PROPERTY,
    DELETE_PROPERTY,
    VIEW_PROPERTY,

    CREATE_TENANT,
    UPDATE_TENANT,
    MANAGE_TENANTS,

    CREATE_LEASE,
    UPDATE_LEASE,
    MANAGE_LEASES,

    RECORD_RENT_PAYMENT,
    VIEW_RENT_PAYMENTS,

    VIEW_FINANCIAL_REPORTS,
    MANAGE_USER_ACCOUNTS,
    ;
}
