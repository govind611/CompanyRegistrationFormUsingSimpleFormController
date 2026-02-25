package com.example.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.AbstractController;
import org.springframework.web.servlet.view.RedirectView;

import com.example.service.AgentService;

public class DeleteAgentController extends AbstractController {

    private AgentService agentService;

    // XML ke jariye Service inject karne ke liye
    public void setAgentService(AgentService agentService) {
        this.agentService = agentService;
    }

 // DeleteAgentController ke under 
    @Override
    protected ModelAndView handleRequestInternal(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String idStr = request.getParameter("id");
        boolean success = false;
        
        if (idStr != null) {
            int id = Integer.parseInt(idStr);
            success = agentService.deleteAgent(id); // yah status = 'I' karega
        }

        // Redirect ke sath success ka msg send kare 
        String message = success ? "Agent Deleted Successfully" : "Error deleting agent";
        return new ModelAndView(new RedirectView("viewAgents.htm?msg=" + message));
    }
}