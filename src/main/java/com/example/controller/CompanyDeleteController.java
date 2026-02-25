package com.example.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;
import com.example.service.CompanyRegistrationService;

public class CompanyDeleteController implements Controller {

    private CompanyRegistrationService companyRegistrationService;

    public void setCompanyRegistrationService(CompanyRegistrationService companyRegistrationService) {
        this.companyRegistrationService = companyRegistrationService;
    }

    @Override
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String idStr = request.getParameter("id");
        
        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
            // Service call krke delete kre
            companyRegistrationService.deleteCompany(id);
        }
        
        //delete ke bad vapas list par bheje or msg dikhaye
        return new ModelAndView("redirect:/viewCompanies.htm?msg=Company Deleted Successfully");
    }
}