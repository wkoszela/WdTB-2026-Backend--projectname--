package pl.wsb.lolstats.summoner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.lolstats.summoner.entity.Summoner;

import java.util.List;

public interface SummonerRepository extends JpaRepository<Summoner, Long> {

    /** P2: gracze, którzy rozegrali co najmniej jedną grę z liczbą zabójstw >= minKills. Każdy gracz raz. */
    @Query("""
            select distinct s
            from MatchParticipation m join m.summoner s
            where m.kills >= :minKills
            """)
    List<Summoner> withGameAtLeastKills(@Param("minKills") int minKills);
}
