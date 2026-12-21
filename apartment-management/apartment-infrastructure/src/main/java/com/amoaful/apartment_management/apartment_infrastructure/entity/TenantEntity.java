package com.amoaful.apartment_management.apartment_infrastructure.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.other.NationalIdType;
import com.amoaful.apartment_management.apartment_shared.enums.status.TenantStatusType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

/**
 * Entity to Model a Tenant in Persistence Context 
 * 
 * @author Emmanuel Enchill
 */
@Entity
@Table(name = "tenant_table")
public class TenantEntity implements Identity {

	@NotNull(message = "Tenant identifier must not be null")
	@Column(name="id", nullable=false, updatable=false, unique=true)
	private UUID id;
	
	@NotNull(message = "Last name of tenant must not be null")
	@Column(name="last_name", nullable=false)
	private String lastname;
	
	@NotNull(message = "First name of tenant must not be null")
	@Column(name="first_name", nullable=false)
	private String firstname;
	
	@NotNull(message = "Email address of tenant must not be null and must be unique")
	@Email
	@Column(name="email_address", nullable=false, unique=true)
	private String emailAddress;
	
	@NotNull(message = "Phone number of tenant must not be null and must be unique")
	@Column(name="phone_number", nullable=false, unique=true)
	private String phoneNumber;
	
	@NotNull(message = "National identification type of tenant must not be null")
	@Enumerated(EnumType.STRING)
	@Column(name="tenant_identity_type", nullable=false)
	private NationalIdType idType;
	
	@NotNull(message = "National identification number of tenant must not be null")
	@Column(name="identity_number", nullable=false, unique=true)
	private String idNumber;

	@NotNull(message = "Emergency person name of tenant must not be null")
	@Column(name="emergency_person_name", nullable=false)
	private String emergencyName;
	
	@NotNull(message = "Emergency person contact of tenant must not be null")
	@Column(name="emergency_person_contact", nullable=false)
	private String emergencyContact;
	
	@NotNull(message = "Status type of tenant must not be null")
	@Enumerated(EnumType.STRING)
	@Column(name="tenant_status", nullable=false)
	private TenantStatusType statusType;
	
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
	
	@OneToMany(mappedBy = "tenant")
	private List<LeaseEntity> leaseList = new ArrayList<>();
	
	public TenantEntity() {}
	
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

	public NationalIdType getIdType() {
		return idType;
	}

	public String getIdNumber() {
		return idNumber;
	}

	public String getEmergencyName() {
		return emergencyName;
	}

	public String getEmergencyContact() {
		return emergencyContact;
	}

	public TenantStatusType getStatusType() {
		return statusType;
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

	public List<LeaseEntity> getLeaseList() {
		if (ParseUtil.isNullOrBlank(leaseList)) {
			leaseList = new ArrayList<>();
		}
		return leaseList;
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

	public void setIdType(NationalIdType idType) {
		this.idType = idType;
	}

	public void setIdNumber(String idNumber) {
		this.idNumber = idNumber;
	}

	public void setEmergencyName(String emergencyName) {
		this.emergencyName = emergencyName;
	}

	public void setEmergencyContact(String emergencyContact) {
		this.emergencyContact = emergencyContact;
	}

	public void setStatusType(TenantStatusType statusType) {
		this.statusType = statusType;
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

	protected void setLeaseList(List<LeaseEntity> leaseList) {
		this.leaseList = leaseList;
	}
	
	/* ================== COLLECTION MANAGEMENT ================== */

	public void addLease(LeaseEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (leaseList.contains(entity)) {
			return;
		}
		leaseList.add(entity);
	}

	public void removeLease(LeaseEntity entity) {
		if (ParseUtil.isStrictNullOrBlank(entity)) {
			return;
		}
		if (!leaseList.contains(entity)) {
			return;
		}
		leaseList.remove(entity);
	}
}
