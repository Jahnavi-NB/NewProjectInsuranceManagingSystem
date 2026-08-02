package com.crimsonlogic.repository;

import com.crimsonlogic.entity.Agent;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

public class AgentRepository {
    private final Map<String, Agent> agentMap = new TreeMap<>();

    // Create
    public boolean addAgent(Agent agent) {

        if (agentMap.containsKey(agent.getAgentId())) {
            return false;
        }
        agentMap.put(agent.getAgentId(), agent);
        return true;
    }
    // Read
    public Optional<Agent> getAgent(String agentId) {
        return Optional.ofNullable(agentMap.get(agentId));
    }

    // Update
    public boolean updateAgent(Agent agent) {

        if (!agentMap.containsKey(agent.getAgentId())) {
            return false;
        }
        agentMap.put(agent.getAgentId(), agent);
        return true;
    }

    // Delete
    public boolean deleteAgent(String agentId) {
        return agentMap.remove(agentId) != null;
    }

    // View All
    public Collection<Agent> getAllAgents() {
        return agentMap.values();
    }
    public int count() {
        return agentMap.size();
    }
}