package com.example.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.AbstractController;

import com.example.model.Agent;
import com.example.service.AgentService;

public class ViewAgentsController extends AbstractController {

    private AgentService agentService;

    // XML configuration ke madhaym se  Service ko inject karne ke liye setter
    public void setAgentService(AgentService agentService) {
        this.agentService = agentService;
    }

    @Override
    protected ModelAndView handleRequestInternal(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        
        // 1. Service layer se agents ki list mangwaye 
        List<Agent> agentList = agentService.getAgentList();
        
        // 2. ModelAndView banaye (view ka name "viewAgents" rakhe)
        ModelAndView mav = new ModelAndView("viewAgents");
        
        // 3. 'agentList' Object ko  JSP me bhajne ke liye model me jode 
        mav.addObject("agentList", agentList);
        
        return mav;
    }
}