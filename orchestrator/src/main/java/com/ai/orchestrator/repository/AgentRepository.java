package com.ai.orchestrator.repository;

import com.ai.orchestrator.entity.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentRepository extends JpaRepository<Agent, Long> {
}
