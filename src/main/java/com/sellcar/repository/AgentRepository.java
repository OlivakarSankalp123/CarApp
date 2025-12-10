package com.sellcar.repository;

import com.sellcar.entity.Agent;
import com.sellcar.entity.Area;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AgentRepository extends JpaRepository<Agent, Long> {
  boolean existsByEmail(String email);

  boolean existsByMobile(String mobile);

  Optional<Agent> findByName(String agentName);
}