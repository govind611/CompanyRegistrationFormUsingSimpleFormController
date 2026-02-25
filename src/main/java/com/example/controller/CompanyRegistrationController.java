package com.example.controller;

import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.validation.BindException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.SimpleFormController;
import com.example.model.CompanyAddress;
import com.example.model.CompanyRegistration;
import com.example.model.CompanyRegistrationFormWrapper;
import com.example.service.AgentService;
import com.example.service.CodeSetService;
import com.example.service.CompanyRegistrationService;

/**
 * Clean & Structured Controller
 * Responsibilities: Request Handling, Reference Data Loading, Form Submission
 */
public class CompanyRegistrationController extends SimpleFormController {

    // Service Layers (Dependencies)
    private CompanyRegistrationService companyRegistrationService;
    private AgentService agentService;
    private CodeSetService codeSetService;

    // --- Setters for Dependency Injection ---
    public void setCompanyRegistrationService(CompanyRegistrationService s) {
        this.companyRegistrationService = s;
    }

    public void setAgentService(AgentService agentService) {
        this.agentService = agentService;
    }

    public void setCodeSetService(CodeSetService codeSetService) {
        this.codeSetService = codeSetService;
    }

    /**
     * 1. Reference Data: Page load hone se pahle dropdown ka data tyar krna 
     */
    @Override
    protected Map referenceData(HttpServletRequest request) throws Exception {
        Map<String, Object> model = new HashMap<>();
        
        // all data sirf Service se mangwaye 
        model.put("agentList", agentService.getAgentList());
        model.put("genderList", codeSetService.getGenderList());
        model.put("countryList", codeSetService.getCountries());       
        model.put("allStates", codeSetService.getAllStates()); 
        model.put("allCities", codeSetService.getAllCities());        
        return model;
    }

    /**
     * 2. Form Backing Object: form ke liye empty ya bhera huwa object (Edit mode) object banana
     */
    @Override
    protected Object formBackingObject(HttpServletRequest request) throws Exception {
        String idParam = request.getParameter("id");

        // Edit Mode: agr ID mojud he to database se data load kre 
        if (idParam != null && !idParam.isEmpty()) {
            int id = Integer.parseInt(idParam);
            CompanyRegistration company = companyRegistrationService.getCompanyById(id);
            CompanyAddress address = companyRegistrationService.getAddressByCompanyId(id);

            // create CompanyRegistrationFormWrapper class object
            CompanyRegistrationFormWrapper wrapper = new CompanyRegistrationFormWrapper();
            wrapper.setCompany(company);
            wrapper.setAddress(address);
            return wrapper;
        }

        // New Registration: new empty obj send kre 
        return new CompanyRegistrationFormWrapper();
    }

    /**
     * 3. On Submit: form jma hone par data save ya update krna
     */
    @Override
    protected ModelAndView onSubmit(HttpServletRequest req, HttpServletResponse res,Object command, BindException errors) throws Exception {

        CompanyRegistrationFormWrapper wrapper = (CompanyRegistrationFormWrapper) command;
        CompanyRegistration comp = wrapper.getCompany();
        CompanyAddress addr = wrapper.getAddress();

        boolean isSuccess;
        String actionMsg;

        // Logic: agr ID > 0 he to Update, vrna Insert
        if (comp.getCompanyId() > 0) {
            addr.setCompanyId(comp.getCompanyId());
            isSuccess = companyRegistrationService.updateCompanyAndAddress(comp, addr);
            actionMsg = "Company Updated Successfully!";
        } else {
            isSuccess = companyRegistrationService.registerCompanyAndAddress(comp, addr);
            actionMsg = "Company Registered Successfully!";
        }

        // success par redirect kre, failed par vapas form dikaye
        if (isSuccess) {
            return new ModelAndView("redirect:viewCompanies.htm?msg=" + actionMsg);
        } else {
            Map<String, Object> model = new HashMap<>();
            model.put("regForm", wrapper);
            model.put("message", "Database Operation Failed!");
            model.putAll(referenceData(req)); // Dropdown data dobara load kre
            return new ModelAndView(getFormView(), model);
        }
    }
}