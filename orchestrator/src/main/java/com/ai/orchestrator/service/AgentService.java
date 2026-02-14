package com.ai.orchestrator.service;

import com.ai.orchestrator.entity.Agent;
import com.ai.orchestrator.entity.AgentRun;
import com.ai.orchestrator.repository.AgentRepository;
import com.ai.orchestrator.repository.AgentRunRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AgentService {

    private final AgentRepository agentRepository;
    private final AgentRunRepository agentRunRepository;
    private final AiClientService aiClientService;

    public AgentService(AgentRepository agentRepository,
                        AgentRunRepository agentRunRepository,
                        AiClientService aiClientService) {
        this.agentRepository = agentRepository;
        this.agentRunRepository = agentRunRepository;
        this.aiClientService = aiClientService;
    }

public String runAgent(Long agentId, String userQuery) {

    Agent agent = agentRepository.findById(agentId).orElse(null);
    if (agent == null) return null;

    List<Map<String, String>> messages = new ArrayList<>();

    messages.add(Map.of(
            "role", "system",
            "content", "You are an AI agent. Goal: " + agent.getGoal()
    ));

    List<AgentRun> history = agentRunRepository.findByAgentId(agentId);

    for (AgentRun run : history) {
        messages.add(Map.of(
                "role", "assistant",
                "content", run.getResponse()
        ));
    }

    messages.add(Map.of(
            "role", "user",
            "content", userQuery
    ));

    String result = aiClientService.ask(messages);

    AgentRun newRun = new AgentRun(agentId, userQuery, result);
    agentRunRepository.save(newRun);

    return result;
}
}
