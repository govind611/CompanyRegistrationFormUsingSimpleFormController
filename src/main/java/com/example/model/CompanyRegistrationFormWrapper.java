package com.example.model;

public class CompanyRegistrationFormWrapper {
	// yha par aggrigation use ho raha he means HAS-A RELATIONSHIP JO KI POWERFUL CONCEPT HE 
	private CompanyRegistration company;
	private CompanyAddress address;

	public CompanyRegistrationFormWrapper() {
		this.company = new CompanyRegistration();
		this.address = new CompanyAddress();
	}

	// Getters and Setters
	public CompanyRegistration getCompany() {
		return company;
	}

	public void setCompany(CompanyRegistration company) {
		this.company = company;
	}

	public CompanyAddress getAddress() {
		return address;
	}

	public void setAddress(CompanyAddress address) {
		this.address = address;
	}
}