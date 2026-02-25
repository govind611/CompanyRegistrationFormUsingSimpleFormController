package com.example.validator;

import java.util.regex.Pattern;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;
import com.example.model.CompanyRegistrationFormWrapper;

public class CompanyValidator implements Validator {

    private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@(.+)$";

    @Override
    public boolean supports(Class clazz) {
        return CompanyRegistrationFormWrapper.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        CompanyRegistrationFormWrapper wrapper = (CompanyRegistrationFormWrapper) target;

        // --- 1. Business Details Validation ---
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "company.companyName", "required.name");
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "company.registrationNo", "required.regNo");
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "company.ownerName", "required.owner");
        
        if (wrapper.getCompany().getGender() == null || wrapper.getCompany().getGender().isEmpty()) {
            errors.rejectValue("company.gender", "required.gender");
        }

        // Email Validation
        String email = wrapper.getCompany().getEmail();
        if (email == null || email.isEmpty()) {
            errors.rejectValue("company.email", "required.email");
        } else if (!Pattern.matches(EMAIL_PATTERN, email)) {
            errors.rejectValue("company.email", "invalid.email");
        }

        // Contact Number (10 Digits)
        String contact = wrapper.getCompany().getContactNumber();
        if (contact == null || contact.isEmpty()) {
            errors.rejectValue("company.contactNumber", "required.contact");
        } else if (!contact.matches("\\d{10}")) {
            errors.rejectValue("company.contactNumber", "invalid.contact");
        }

        // Agent Selection
        if (wrapper.getCompany().getAgentId() <= 0) {
            errors.rejectValue("company.agentId", "required.agent");
        }

        // --- 2. Address Details Validation ---
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "address.streetAddress", "required.address");
        
        if (wrapper.getAddress().getCountry() == null || wrapper.getAddress().getCountry().isEmpty()) {
            errors.rejectValue("address.country", "required.country");
        }
        if (wrapper.getAddress().getState() == null || wrapper.getAddress().getState().isEmpty()) {
            errors.rejectValue("address.state", "required.state");
        }
        if (wrapper.getAddress().getCity() == null || wrapper.getAddress().getCity().isEmpty()) {
            errors.rejectValue("address.city", "required.city");
        }

        // Pincode (6 Digits)
        String pin = wrapper.getAddress().getPincode();
        if (pin == null || pin.isEmpty()) {
            errors.rejectValue("address.pincode", "required.pincode");
        } else if (!pin.matches("\\d{6}")) {
            errors.rejectValue("address.pincode", "invalid.pincode");
        }
    }
}