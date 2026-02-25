package com.example.model;

import java.util.Date;

public class Agent {
	private int agentId;
	private String agentName;
	private String contactNumber;
	private String email;
	private Date registrationDate;
	private String status;
	
	public Agent() {
		this.registrationDate = new Date(); 
	}

	// Getters and Setters
	public int getAgentId() {
		return agentId;
	}

	public void setAgentId(int agentId) {
		this.agentId = agentId;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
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

	public Date getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(Date registrationDate) {
		this.registrationDate = registrationDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Agent [agentId=" + agentId + ", agentName=" + agentName + ", contactNumber=" + contactNumber
				+ ", email=" + email + ", registrationDate=" + registrationDate + ", status=" + status + "]";
	}

}