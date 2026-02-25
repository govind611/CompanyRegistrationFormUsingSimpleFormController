package com.example.service;

import java.util.List;

import com.example.model.Agent;
import com.example.repository.AgentRepo;

public class AgentServiceImpl implements AgentService {

	// create AgentRepo object 
	private AgentRepo agentRepo;

	public void setAgentRepo(AgentRepo agentRepo) {
		this.agentRepo = agentRepo;
	}

	@Override
	public boolean registerNewAgent(Agent agent) {
		return agentRepo.saveAgent(agent) > 0;
	}
	
	@Override
	public List<Agent> getAgentList() {

		return agentRepo.findAllAgents();
	}

	@Override
	public boolean updateAgent(Agent agent) {
		return agentRepo.updateAgent(agent) > 0;
	}

	@Override
	public boolean deleteAgent(int id) {
		return agentRepo.deleteAgent(id) > 0;
	}	

	@Override
	public Agent getAgentById(int id) {
		return agentRepo.findById(id);
	}
}