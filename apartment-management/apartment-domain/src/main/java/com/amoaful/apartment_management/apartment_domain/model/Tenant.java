package com.amoaful.apartment_management.apartment_domain.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import com.amoaful.apartment_management.apartment_shared.enums.other.NationalIdType;
import com.amoaful.apartment_management.apartment_shared.enums.status.TenantStatusType;
import com.amoaful.apartment_management.apartment_shared.service.Identity;
import com.amoaful.apartment_management.apartment_shared.util.ParseUtil;

/**
 * Tenant Class in Domain Context
 * 
 * @author Emmanuel Enchill
 */
public class Tenant implements Identity {

	private UUID id;
	private String lastname;
	private String firstname;
	private String emailAddress;
	private String phoneNumber;
	private NationalIdType idType;
	private String idNumber;
	private String emergencyName;
	private String emergencyContact;
	private TenantStatusType statusType;
	private boolean active;
	private UUID createdBy;
	private LocalDateTime createdAt;
	private UUID updatedBy;
	private LocalDateTime updatedAt;
	private List<Lease> leaseList;

	public Tenant() {}
	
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
	
	public List<Lease> getLeaseList() {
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
	
	protected void setLeaseList(List<Lease> entityList) {
		this.leaseList = entityList;
	}
	
	/* ================== COLLECTION MANAGEMENT ================== */
	
	public void addLease(Lease entity) {
		if (ParseUtil.isModNullOrBlank(entity)) {
			return;
		}
		if (leaseList.contains(entity)) {
			return;
		}
		leaseList.add(entity);
	}
	
	public void removeLease(Lease entity) {
		if (ParseUtil.isModNullOrBlank(entity)) {
			return;
		}
		if (!leaseList.contains(entity)) {
			return;
		}
		leaseList.remove(entity);
	}

	/* ================== AUXILIARY METHODS ================== */

	@Override
    public boolean equals(Object o) {
        if (!(o instanceof Tenant that)) return false;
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
        return "\n[Tenant]\n" +
                "Name: " + this.getFullname() + "\n" +
                "Email: " + this.emailAddress + "\n" +
                "Phone number: " + this.phoneNumber + "\n" +
                "Emergency name: " + this.emergencyName + "\n" +
                "Emergency contact: " + this.emergencyContact + "\n" +
                "Status: " + this.statusType.getLabel() + "\n" + 
                "Created at: " + this.createdAt;
    }

	/* ================== BUILDER ================== */
    
    private Tenant(TenantBuilder builder) {
    	this.id = builder.id != null ? builder.id : UUID.randomUUID();
    	this.lastname = builder.lastname;
    	this.firstname = builder.firstname;
    	this.emailAddress = builder.emailAddress;
    	this.phoneNumber = builder.phoneNumber;
    	this.idType = builder.idType;
    	this.idNumber = builder.idNumber;
    	this.emergencyName = builder.emergencyName;
    	this.emergencyContact = builder.emergencyContact;
    	this.statusType = builder.statusType;
    	this.leaseList = builder.leaseList;
    	this.active = builder.active;
    	this.createdBy = builder.createdBy;
    	this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
    	this.updatedBy = builder.updatedBy;
    	this.updatedAt = builder.updatedAt != null ? builder.updatedAt : LocalDateTime.now();
    }
    
    public static TenantBuilder builder(String lastname, String firstname, String emailAddress, String phoneNumber, NationalIdType idType, 
			String idNumber, String emergencyName, String emergencyContact, TenantStatusType statusType) {
    	return new TenantBuilder(lastname, firstname, emailAddress, phoneNumber, idType, idNumber, emergencyName, emergencyContact, statusType);
    }

    public static class TenantBuilder {
    	
    	// Required fields
    	private final String lastname;
    	private final String firstname;
    	private final String emailAddress;
    	private final String phoneNumber;
    	private final NationalIdType idType;
    	private final String idNumber;
    	private final String emergencyName;
    	private final String emergencyContact;
    	private final TenantStatusType statusType;

    	// Optional fields
    	private List<Lease> leaseList;
    	private UUID id;
    	private boolean active;
    	private UUID createdBy;
    	private LocalDateTime createdAt;
    	private UUID updatedBy;
    	private LocalDateTime updatedAt;
    	
    	public TenantBuilder(String lastname, String firstname, String emailAddress, String phoneNumber, NationalIdType idType, 
    			String idNumber, String emergencyName, String emergencyContact, TenantStatusType statusType) {

    		this.lastname = Objects.requireNonNull(lastname, "Lastname of tenant must not be null");
    		this.firstname = Objects.requireNonNull(firstname, "Firstname of tenant must not be null");
    		this.emailAddress = Objects.requireNonNull(emailAddress, "Email addess of tenant must not be null");
    		this.phoneNumber = Objects.requireNonNull(phoneNumber, "Phone number of tenant must not be null");
    		this.idType = Objects.requireNonNull(idType, "National identification type of tenant must not be null");
    		this.idNumber = Objects.requireNonNull(idNumber, "National identification number of tenant must not be null");
    		this.emergencyName = Objects.requireNonNull(emergencyName, "Emergency name of tenant must not be null");
    		this.emergencyContact = Objects.requireNonNull(emergencyContact, "Emergency contact of tenant must not be null");
    		this.statusType = Objects.requireNonNull(statusType, "Tenant status of tenant must not be null");
    	}
    	
    	/* ========== OPTIONAL PROPERTIES ========== */
    	
    	public TenantBuilder leaseList(List<Lease> entityList) {
    		this.leaseList = entityList;
    		return this;
    	}

    	public TenantBuilder id(UUID id) {
    		this.id = id;
    		return this;
    	}

    	public TenantBuilder active(boolean active) {
    		this.active = active;
    		return this;
    	}

    	public TenantBuilder createdBy(UUID createdBy) {
    		this.createdBy = createdBy;
    		return this;
    	}

    	public TenantBuilder createdAt(LocalDateTime createdAt) {
    		this.createdAt = createdAt;
    		return this;
    	}

    	public TenantBuilder updatedBy(UUID updatedBy) {
    		this.updatedBy = updatedBy;
    		return this;
    	}

    	public TenantBuilder updatedAt(LocalDateTime updatedAt) {
    		this.updatedAt = updatedAt;
    		return this;
    	}
    	
    	public Tenant build() {
    		return new Tenant(this);
    	}
    }
}
