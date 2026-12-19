package com.amoaful.apartment_management.apartment_domain.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.access.UserRole;
import com.amoaful.apartment_management.apartment_shared.enums.status.UserAccountStatusType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;

/**
 * User Account Class in Domain Context
 * 
 * @author Emmanuel Enchill
 */
public class UserAccount implements Identity {

	private UUID id;
	private String lastname;
	private String firstname;
	private String emailAddress;
	private String phoneNumber;
	private String password;
	private UserAccountStatusType status;
	private UserRole userRole;
	private LocalDateTime lastLoggedinAt;
	private boolean active;
	private UUID createdBy;
	private LocalDateTime createdAt;
	private UUID updatedBy;
	private LocalDateTime updatedAt;
	
	public UserAccount() {}
	
	/* ================== GETTERS ================== */

	public UUID getId() {
		return id;
	}

	public String getLastname() {
		return lastname;
	}

	public String getFirstname() {
		return firstname;
	}
	
	public String getFullname() {
		return lastname + ", " + firstname;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public String getPassword() {
		return password;
	}

	public UserAccountStatusType getStatus() {
		return status;
	}
	
	public UserRole getUserRole() {
		return userRole;
	}

	public LocalDateTime getLastLoggedinAt() {
		return lastLoggedinAt;
	}

	public boolean isActive() {
		return active;
	}

	public UUID getCreatedBy() {
		return createdBy;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public UUID getUpdatedBy() {
		return updatedBy;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	
	/* ================== SETTERS ================== */

	public void setId(UUID id) {
		this.id = id;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setStatus(UserAccountStatusType status) {
		this.status = status;
	}

	public void setUserRole(UserRole role) {
		this.userRole = role;
	}

	public void setLastLoggedinAt(LocalDateTime lastLoggedinAt) {
		this.lastLoggedinAt = lastLoggedinAt;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public void setCreatedBy(UUID createdBy) {
		this.createdBy = createdBy;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedBy(UUID updatedBy) {
		this.updatedBy = updatedBy;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	/* ================== AUXILIARY METHODS ================== */

	@Override
    public boolean equals(Object o) {
        if (!(o instanceof UserAccount that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return this.describe();
    }

    public String describe() {
        return "\n[UserAccount]\n" +
                "Name: " + this.getFullname() + "\n" +
                "Email: " + this.emailAddress + "\n" +
                "Phone number: " + this.phoneNumber + "\n" +
                "Status: " + this.status.getLabel() + "\n" +
                "Role: " + this.userRole.getRole().getLabel() + "\n" +
                "Last logged-in: " + this.lastLoggedinAt + "\n" +
                "Created at: " + this.createdAt;
    }

	/* ================== BUILDER ================== */
    
    private UserAccount(UserAccountBuilder builder) {
    	this.id = builder.id != null ? builder.id : UUID.randomUUID();
    	this.lastname = builder.lastname;
    	this.firstname = builder.firstname;
    	this.emailAddress = builder.emailAddress;
    	this.password = builder.password;
    	this.phoneNumber = builder.phoneNumber;
    	this.status = builder.status;
    	this.userRole = builder.userRole;
    	this.lastLoggedinAt = builder.lastLoggedinAt;
    	this.active = builder.active;
    	this.createdBy = builder.createdBy;
    	this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
    	this.updatedBy = builder.updatedBy;
    	this.updatedAt = builder.updatedAt != null ? builder.updatedAt : LocalDateTime.now();
    }
    
    public static UserAccountBuilder builder(String lastname, String firstname, String emailAddress, String password, String phoneNumber, 
			UserAccountStatusType status, UserRole userRole, LocalDateTime lastLoggedinAt) {
    	return new UserAccountBuilder(lastname, firstname, emailAddress, password, phoneNumber, status, userRole, lastLoggedinAt);
    }

    public static class UserAccountBuilder {
    	
    	// Required fields
    	private final String lastname;
    	private final String firstname;
    	private final String emailAddress;
    	private final String phoneNumber;
    	private final String password;
    	private final UserAccountStatusType status;
    	private final LocalDateTime lastLoggedinAt;
    	private final UserRole userRole;
    	
    	// Optional fields
    	private UUID id;
    	private boolean active;
    	private UUID createdBy;
    	private LocalDateTime createdAt;
    	private UUID updatedBy;
    	private LocalDateTime updatedAt;
    	
    	public UserAccountBuilder(String lastname, String firstname, String emailAddress, String password, String phoneNumber, 
    			UserAccountStatusType status, UserRole userRole, LocalDateTime lastLoggedinAt) {
    		
    		this.lastname = Objects.requireNonNull(lastname, "Lastname for user account must not be null");
    		this.firstname = Objects.requireNonNull(firstname, "Firstname for user account must not be null");
    		this.emailAddress = Objects.requireNonNull(emailAddress, "Email address for user account must not be null");
    		this.password = Objects.requireNonNull(password, "Password for user account must not be null");
    		this.phoneNumber = Objects.requireNonNull(phoneNumber, "Phone number user account must not be null");
    		this.status = Objects.requireNonNull(status, "Status for user account must not be null");
    		this.userRole = Objects.requireNonNull(userRole, "Role or user account must not be null");
    		this.lastLoggedinAt = Objects.requireNonNull(lastLoggedinAt, "Last logged-in period for user account must not be null");
    	}
    	
    	/* ========== OPTIONAL PROPERTIES ========== */

    	public UserAccountBuilder id(UUID id) {
    		this.id = id;
    		return this;
    	}

    	public UserAccountBuilder active(boolean active) {
    		this.active = active;
    		return this;
    	}

    	public UserAccountBuilder createdBy(UUID createdBy) {
    		this.createdBy = createdBy;
    		return this;
    	}

    	public UserAccountBuilder createdAt(LocalDateTime createdAt) {
    		this.createdAt = createdAt;
    		return this;
    	}

    	public UserAccountBuilder updatedBy(UUID updatedBy) {
    		this.updatedBy = updatedBy;
    		return this;
    	}

    	public UserAccountBuilder updatedAt(LocalDateTime updatedAt) {
    		this.updatedAt = updatedAt;
    		return this;
    	}
    	
    	public UserAccount builder() {
    		return new UserAccount(this);
    	}
    }
}
