package com.example.controller;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.AbstractController;
import com.example.service.CompanyRegistrationService;

public class ViewCompaniesController extends AbstractController {

    private CompanyRegistrationService companyRegistrationService;

    // Setter for XML Injection
    public void setCompanyRegistrationService(CompanyRegistrationService companyRegistrationService) {
        this.companyRegistrationService = companyRegistrationService;
    }

    @Override
    protected ModelAndView handleRequestInternal(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        // 1. List fetch ki
        List companyList = companyRegistrationService.getAllCompanies();
        
        ModelAndView mav = new ModelAndView("viewCompanies");
        mav.addObject("list", companyList);
        
        // 2. URL se msg (msg) read kerke model me dale
        String msg = request.getParameter("msg");
        if (msg != null && !msg.isEmpty()) {
            mav.addObject("successMsg", msg);
        }
        
        return mav;
    }
}