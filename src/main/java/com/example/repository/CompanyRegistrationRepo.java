package com.example.repository;

import java.util.List;
import com.example.model.CompanyRegistration;

public interface CompanyRegistrationRepo {
    int getNextCompanyId(); 
    int saveCompanyRegistration(CompanyRegistration company);
    int updateCompany(CompanyRegistration company); // नया मेथड
    int deleteCompany(int id); // नया मेथड
    CompanyRegistration getCompanyById(int id); // नया मेथड
    List getAllCompanies();
}