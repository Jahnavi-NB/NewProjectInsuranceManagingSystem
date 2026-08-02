package com.crimsonlogic.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Agent {
    private String agentId;
    private String agentName;
    private String email;
    private String mobile;
    private double commission;
    private List<String> assignedPolicies;

    public Agent() {
        assignedPolicies = new ArrayList<>();
    }

    public Agent(String agentId, String agentName, String email,
                 String mobile, double commission) {

        this.agentId = agentId;
        this.agentName = agentName;
        this.email = email;
        this.mobile = mobile;
        this.commission = commission;
        this.assignedPolicies = new ArrayList<>();
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public double getCommission() {
        return commission;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }

    public List<String> getAssignedPolicies() {
        return assignedPolicies;
    }

    public void assignPolicy(String policyNo) {
        assignedPolicies.add(policyNo);
    }

    @Override
    public String toString() {
        return "Agent{" +
                "agentId='" + agentId + '\'' +
                ", agentName='" + agentName + '\'' +
                ", commission=" + commission +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Agent)) return false;
        Agent agent = (Agent) o;
        return agentId.equals(agent.agentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agentId);
    }
}
