package com.example.service;

import java.util.List;
import com.example.model.CompanyAddress; // सही एड्रेस मॉडल
import com.example.model.CompanyRegistration;

public interface CompanyRegistrationService {
	boolean registerCompanyAndAddress(CompanyRegistration company, CompanyAddress address);

	List<CompanyRegistration> getAllCompanies();

	void deleteCompany(int id);

	boolean updateCompanyAndAddress(CompanyRegistration company, CompanyAddress address);

	// y do method (Edit) ke liye bhut jaroori he
	CompanyRegistration getCompanyById(int id);

	CompanyAddress getAddressByCompanyId(int id);

	int getNextId();
}