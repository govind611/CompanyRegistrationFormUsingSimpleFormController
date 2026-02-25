package com.example.validator;

import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;
import com.example.model.Agent;
import java.util.regex.Pattern;

public class AgentValidator implements Validator {

    //Email ke liye professional Regex Pattern
    private static final String EMAIL_PATTERN = "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$";

    @Override
    public boolean supports(Class clazz) {
        return Agent.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Agent agent = (Agent) target;

        // 1. Agent Name Validation
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "agentName", "error.agentName", "Agent Name is required!");
        if (agent.getAgentName() != null && agent.getAgentName().length() < 3) {
            errors.rejectValue("agentName", "error.agentName", "Name must be at least 3 characters long.");
        }

        // 2. Contact Number Validation (Exact 10 Digits)
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "contactNumber", "error.contact", "Contact number is required!");
        if (agent.getContactNumber() != null) {
            String phone = agent.getContactNumber().trim();
            if (!phone.matches("\\d{10}")) { // Sirf 10 digits hi chalange
                errors.rejectValue("contactNumber", "error.contact", "Contact number must be exactly 10 digits (e.g. 9876543210).");
            }
        }

        // 3. Email Validation (Pattern Matching)
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "email", "error.email", "Email address is required!");
        if (agent.getEmail() != null && !agent.getEmail().isEmpty()) {
            Pattern pattern = Pattern.compile(EMAIL_PATTERN, Pattern.CASE_INSENSITIVE);
            if (!(pattern.matcher(agent.getEmail()).matches())) {
                errors.rejectValue("email", "error.email", "Please enter a valid email address (e.g. name@domain.com).");
            }
        }
    }
}