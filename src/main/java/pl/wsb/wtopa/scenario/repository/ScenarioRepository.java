package pl.wsb.wtopa.scenario.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pl.wsb.wtopa.scenario.entity.Scenario;

public interface ScenarioRepository extends JpaRepository<Scenario, Long> {
}