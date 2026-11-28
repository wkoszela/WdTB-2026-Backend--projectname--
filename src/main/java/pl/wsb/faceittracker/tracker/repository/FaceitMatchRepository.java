package pl.wsb.faceittracker.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.faceittracker.tracker.entity.FaceitMatch;
import java.util.List;

public interface FaceitMatchRepository extends JpaRepository<FaceitMatch, Long> {
    List<FaceitMatch> findByTournament_NameOrderByPlayedAtAsc(String tournamentName);
}