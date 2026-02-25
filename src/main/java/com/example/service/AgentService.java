package com.example.service;

import java.util.List;
import com.example.model.Agent;

public interface AgentService {
    boolean registerNewAgent(Agent agent);
    List<Agent> getAgentList();
    Agent getAgentById(int id);
    boolean updateAgent(Agent agent);
    boolean deleteAgent(int id);
}