package com.example.service;

import java.util.List;
import com.example.model.CompanyAddress; // dhyan de: yh aapka banaya huwa model hona chiaye 
import com.example.model.CompanyRegistration;
import com.example.repository.CompanyAddressRepo;
import com.example.repository.CompanyRegistrationRepo;

public class CompanyRegistrationServiceImpl implements CompanyRegistrationService {

    private CompanyRegistrationRepo companyRegistrationRepo;
    private CompanyAddressRepo companyAddressRepo;
    
    // Dependency Injection ke liye Setters
    public void setCompanyRegistrationRepo(CompanyRegistrationRepo companyRegistrationRepo) {
        this.companyRegistrationRepo = companyRegistrationRepo;
    }
    public void setCompanyAddressRepo(CompanyAddressRepo companyAddressRepo) {
        this.companyAddressRepo = companyAddressRepo;
    }

    @Override
    public boolean registerCompanyAndAddress(CompanyRegistration company, CompanyAddress address) {
        // 1. New Company ID le
        int nextId = companyRegistrationRepo.getNextCompanyId();
        company.setCompanyId(nextId);
        
        // 2. Company save kre
        int companyRows = companyRegistrationRepo.saveCompanyRegistration(company);
        
        if (companyRows > 0) {
            // 3. Address me vahi id dale or save kre 
            address.setCompanyId(nextId);
            
            int addressRows = companyAddressRepo.saveCompanyAddress(address);
            return addressRows > 0;
        }
        return false;
    }

    @Override
    public boolean updateCompanyAndAddress(CompanyRegistration company, CompanyAddress address) {
        // Dono ko update kare
        int compUpdate = companyRegistrationRepo.updateCompany(company);
        int addrUpdate = companyAddressRepo.updateCompanyAddress(address);
        return (compUpdate > 0 && addrUpdate > 0);
    }

    @Override
    public void deleteCompany(int id) {
        // Foreign Key error se bacnhne ke liye pahle address delete kre
        companyAddressRepo.deleteAddressByCompanyId(id);
        companyRegistrationRepo.deleteCompany(id);
    }

    @Override
    public CompanyRegistration getCompanyById(int id) {
        return companyRegistrationRepo.getCompanyById(id);
    }

    @Override
    public CompanyAddress getAddressByCompanyId(int id) {
        return companyAddressRepo.getAddressByCompanyId(id);
    }

    @Override
    public List<CompanyRegistration> getAllCompanies() {
        return companyRegistrationRepo.getAllCompanies();
    }

    @Override
    public int getNextId() {
        return companyRegistrationRepo.getNextCompanyId();
    }
}