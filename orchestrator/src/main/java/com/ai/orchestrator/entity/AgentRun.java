package com.ai.orchestrator.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "agent_runs")
public class AgentRun {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long agentId;

    @Column(length = 2000)
    private String prompt;

    @Column(length = 5000)
    private String response;

    private LocalDateTime createdAt;

    public AgentRun() {
    }

    public AgentRun(Long agentId, String prompt, String response) {
        this.agentId = agentId;
        this.prompt = prompt;
        this.response = response;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getAgentId() { return agentId; }
    public String getPrompt() { return prompt; }
    public String getResponse() { return response; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
