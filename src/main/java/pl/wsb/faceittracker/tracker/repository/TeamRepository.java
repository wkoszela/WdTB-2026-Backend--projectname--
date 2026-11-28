package pl.wsb.faceittracker.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.faceittracker.tracker.entity.Team;

public interface TeamRepository extends JpaRepository<Team, Long> {
}