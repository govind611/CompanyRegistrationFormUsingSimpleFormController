package com.example.service;

import java.util.List;

import com.example.model.CodeSet;
import com.example.repository.CodeSetRepo;


public class CodeSetServiceImpl implements CodeSetService {

    // Repository ko Inject karne ke liye 
    private CodeSetRepo codeSetRepo;

    // Setter (for Dependency Injection)
    public void setCodeSetRepo(CodeSetRepo codeSetRepo) {
        this.codeSetRepo = codeSetRepo;
    }
    
    
    @Override
    public List<CodeSet> getGenderList() {
        return codeSetRepo.findByCodesetId("GENDER");
    }
    

    @Override
    public List<CodeSet> getCountries() {
        // Repository me CODESET_ID ka use krke  Countries ko fetch kre
        return codeSetRepo.findByCodesetId("COUNTRY");
    }

    @Override
    public List<CodeSet> getStatesByCountryCode(String countryCode) {
        // Repository me PARENT code ka use karke  States states ko fetch kre 
        return codeSetRepo.findByParentCode(countryCode);
    }

    @Override
    public List<CodeSet> getCitiesByStateCode(String stateCode) {
        // Repository me PARENT code ka use karke  Cities ko fetch kre
        return codeSetRepo.findByParentCode(stateCode);
    }
    
   
    @Override
    public List<CodeSet> getAllStates() {
        return codeSetRepo.findAllByCodesetId("STATE");
    }

    @Override
    public List<CodeSet> getAllCities() {
        return codeSetRepo.findAllByCodesetId("CITY");
    }
}