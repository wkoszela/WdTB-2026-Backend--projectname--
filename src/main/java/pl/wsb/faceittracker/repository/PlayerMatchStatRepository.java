package pl.wsb.faceittracker.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.faceittracker.tracker.entity.PlayerMatchStat;
import java.util.List;

public interface PlayerMatchStatRepository extends JpaRepository<PlayerMatchStat, Long> {

    interface PlayerStats {
        String getNickname();
        Long getMatchesPlayed();
        Double getAverageKills();
    }

    @Query("""
           select p.nickname as nickname,
                  count(s.id) as matchesPlayed,
                  avg(s.kills) as averageKills
           from PlayerMatchStat s
           join s.player p
           group by p.id, p.nickname
           order by avg(s.kills) desc
           """)
    List<PlayerStats> findPlayerStats();
}