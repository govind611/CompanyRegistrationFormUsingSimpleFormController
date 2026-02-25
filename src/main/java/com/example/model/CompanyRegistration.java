package com.example.model;

public class CompanyRegistration {
	private int companyId;
	private String registrationNo;
	private String companyName;
	private String ownerName;
	private String gender;
	private String contactNumber;
	private String email;
	
	private int agentId;
	private String status;

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public String getRegistrationNo() {
		return registrationNo;
	}

	public void setRegistrationNo(String registrationNo) {
		this.registrationNo = registrationNo;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}	

	public int getAgentId() {
		return agentId;
	}

	public void setAgentId(int agentId) {
		this.agentId = agentId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "CompanyRegistration [companyId=" + companyId + ", registrationNo=" + registrationNo + ", companyName="
				+ companyName + ", ownerName=" + ownerName + ", gender=" + gender + ", contactNumber=" + contactNumber
				+ ", email=" + email + ", registrationCountry=" + ", agentId=" + agentId
				+ ", status=" + status + "]";
	}
}