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
    VIEW_TENANT,
    DELETE_TENANT,
    RESTORE_TENANT,

    CREATE_LEASE,
    UPDATE_LEASE,
    VIEW_LEASE,

    RECORD_RENT_PAYMENT,
    VIEW_RENT_PAYMENTS,
    UPDATE_RENT_PAYMENT,

    VIEW_FINANCIAL_REPORTS,
    
    CREATE_USER_ACCOUNT,
    VIEW_USER_ACCOUNT,
    UPDATE_USER_ACCOUNT,
    DELETE_USER_ACCOUNT,
    RESTORE_USER_ACCOUNT,
    ;
}
