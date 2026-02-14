package com.ai.orchestrator.repository;

import com.ai.orchestrator.entity.AgentRun;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgentRunRepository extends JpaRepository<AgentRun, Long> {

    List<AgentRun> findByAgentId(Long agentId);
}
