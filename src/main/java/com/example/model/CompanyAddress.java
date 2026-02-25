package com.example.model;

public class CompanyAddress {
	private int addressId;
	private String streetAddress;
	private String city;
	private String state;
	private String pincode;
	private String country;

	// Foreign Key: yah company registration se milegi
	private int companyId;

	public CompanyAddress() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CompanyAddress(int addressId, String streetAddress, String city, String state, String pincode, String country, int companyId) {
		super();
		this.addressId = addressId;
		this.streetAddress = streetAddress;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.country = country;
		this.companyId = companyId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getStreetAddress() {
		return streetAddress;
	}

	public void setStreetAddress(String streetAddress) {
		this.streetAddress = streetAddress;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	@Override
	public String toString() {
		return "CompanyAddress [addressId=" + addressId + ", streetAddress=" + streetAddress + ", city=" + city
				+ ", state=" + state + ", pincode=" + pincode + ", country=" + country + ", companyId=" + companyId
				+ "]";
	}
}
