package com.ai.orchestrator.controller;

import com.ai.orchestrator.entity.Agent;
import com.ai.orchestrator.entity.AgentRun;
import com.ai.orchestrator.repository.AgentRepository;
import com.ai.orchestrator.repository.AgentRunRepository;
import com.ai.orchestrator.service.AgentService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/agents")
public class AgentController {

    private final AgentRepository agentRepository;
    private final AgentService agentService;
    private final AgentRunRepository agentRunRepository;

    public AgentController(AgentRepository agentRepository,
                           AgentService agentService,
                           AgentRunRepository agentRunRepository) {
        this.agentRepository = agentRepository;
        this.agentService = agentService;
        this.agentRunRepository = agentRunRepository;
    }

    // CREATE AGENT
    @PostMapping
    public ResponseEntity<Agent> createAgent(@RequestBody Agent agent) {
        return ResponseEntity.ok(agentRepository.save(agent));
    }

    // LIST AGENTS
    @GetMapping
    public ResponseEntity<List<Agent>> getAllAgents() {
        return ResponseEntity.ok(agentRepository.findAll());
    }

    // RUN AGENT WITH QUERY
    @PostMapping("/{id}/run")
    public ResponseEntity<String> runAgent(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        String query = body.get("query");

        if (query == null || query.isBlank()) {
            return ResponseEntity.badRequest().body("Query required");
        }

        String result = agentService.runAgent(id, query);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(result);
    }

    // GET AGENT HISTORY
    @GetMapping("/{id}/history")
    public ResponseEntity<List<AgentRun>> getHistory(@PathVariable Long id) {
        List<AgentRun> history = agentRunRepository.findByAgentId(id);
        return ResponseEntity.ok(history);
    }
}
