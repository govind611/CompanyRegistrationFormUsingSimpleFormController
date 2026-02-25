package com.example.repository;

import java.util.List;
import com.example.model.Agent;

public interface AgentRepo {
    int saveAgent(Agent agent);
    List<Agent> findAllAgents();
    Agent findById(int id);
    int updateAgent(Agent agent);
    int deleteAgent(int id);
}