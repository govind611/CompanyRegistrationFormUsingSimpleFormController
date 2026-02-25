package com.example.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.SimpleFormController;

import com.example.model.Agent;
import com.example.service.AgentService;

public class AgentRegistrationController extends SimpleFormController {

	// create AgentService class obj 
	private AgentService agentService;

	// Setter for dependency injection (used in XML config)
	public void setAgentService(AgentService agentService) {
		this.agentService = agentService;
	}

	@Override // update ke time yah method call hota he 
	protected Object formBackingObject(HttpServletRequest request) throws Exception {
		String idStr = request.getParameter("id");
		if (idStr != null && !idStr.isEmpty()) {
			int id = Integer.parseInt(idStr);
			return agentService.getAgentById(id); // Edit ke liye purana data fill karega
		}
		return new Agent(); // New Registration ke liye empty object
	}

	@Override
	protected ModelAndView onSubmit(HttpServletRequest request, HttpServletResponse response, Object command, org.springframework.validation.BindException errors) throws Exception {

		// create Agent(MODEL/POJO) class obj 
		Agent agent = (Agent) command;
		boolean success;

		// Check Update or Register
		if (agent.getAgentId() > 0) {
			success = agentService.updateAgent(agent);
		} else {
			success = agentService.registerNewAgent(agent);
		}

		if (success) {
			String operation = (agent.getAgentId() > 0) ? "Updated" : "Registered";
			String msg = "Agent " + operation + " successfully!";
			// URL me msg bheje taki ViewAgentsController use read kar ske
			return new ModelAndView("redirect:viewAgents.htm?msg=" + java.net.URLEncoder.encode(msg, "UTF-8"));
		} else {
			// ager fail ho to wapas form pr send kare 
			return new ModelAndView(getFormView(), "message", "Database Operation Failed!");
		}
	}
}