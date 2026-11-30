package pl.wsb.wtopa.runtime.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pl.wsb.wtopa.runtime.entity.ScenarioRun;

public interface ScenarioRunRepository extends JpaRepository<ScenarioRun, Long> {
}