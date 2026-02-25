package com.example.repository;

import com.example.model.CompanyAddress;

public interface CompanyAddressRepo {
    int saveCompanyAddress(CompanyAddress address);
    int getNextAddressId();   
    int updateCompanyAddress(CompanyAddress address);
    int deleteAddressByCompanyId(int companyId);
    CompanyAddress getAddressByCompanyId(int companyId);
}