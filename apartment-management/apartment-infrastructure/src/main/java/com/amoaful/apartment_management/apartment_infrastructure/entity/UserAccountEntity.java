package com.amoaful.apartment_management.apartment_infrastructure.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.access.UserRole;
import com.amoaful.apartment_management.apartment_shared.enums.status.UserAccountStatusType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

/**
 * Entity to Model a User Account in Persistence Context 
 * 
 * @author Emmanuel Enchill
 */
@Entity
@Table(name = "user_account_table")
public class UserAccountEntity implements Identity {

	@NotNull(message = "User account identifier must not be null")
	@Column(name="id", nullable=false, updatable=false, unique=true)
	private UUID id;
	
	@NotNull(message = "Lastname for user account must not be null")
	@Column(name="last_name", nullable=false)
	private String lastname;
	
	@NotNull(message = "Firstname for user account must not be null")
	@Column(name="first_name", nullable=false)
	private String firstname;
	
	@NotNull(message = "Email address for user account must not be null and must be unique")
	@Email
	@Column(name="email_address", nullable=false, unique=true)
	private String emailAddress;
	
	@NotNull(message = "Phone number for user account must not be null")
	@Column(name="phone_number", nullable=false)
	private String phoneNumber;
	
	@NotNull(message = "Password for user account must not be null")
	@Column(name="password", nullable=false)
	private String password;
	
	@NotNull(message = "Status type for user account must not be null")
	@Enumerated(EnumType.STRING)
	@Column(name="account_status", nullable=false)
	private UserAccountStatusType status;
	
	@NotNull(message = "Role type for user account must not be null")
	@Enumerated(EnumType.STRING)
	@Column(name="user_role", nullable=false)
	private UserRole userRole;

	@NotNull(message = "Last logged-in period must not be null")
	@Column(name="last_logged_in", nullable=false)
	private LocalDateTime lastLoggedinAt;
	
	@Column(name="is_active", nullable=false)
	private boolean active;
	
	@Column(name="created_by")
	private UUID createdBy;
	
	@Column(name="created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;
	
	@Column(name="updated_by")
	private UUID updatedBy;
	
	@Column(name="updated_at", nullable = false)
	private LocalDateTime updatedAt;
	
	@Version
	@Column(name = "version", nullable = false)
	private Long version;
	
	public UserAccountEntity() {}
	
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
	
	/* ================== GETTERS ================== */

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

	public void setUserRole(UserRole userRole) {
		this.userRole = userRole;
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
	
}
