package pl.wsb.lolstats.match.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.lolstats.match.entity.MatchParticipation;

import java.util.List;

public interface MatchParticipationRepository extends JpaRepository<MatchParticipation, Long> {

    /** Wszystkie mecze rozegrane danym bohaterem, np. findByChampion_Name("Ahri"). Zapytanie idzie przez relację champion. */
    List<MatchParticipation> findByChampion_Name(String name);

    /**
     * P3: którzy bohaterowie są wybierani najczęściej? Nazwa bohatera, liczba gier, średnia zabójstw,
     * od największej liczby gier (przy remisie alfabetycznie).
     */
    @Query("""
            select c.name as championName, count(m) as games, avg(m.kills) as avgKills
            from MatchParticipation m join m.champion c
            group by c.name
            order by count(m) desc, c.name asc
            """)
    List<ChampionPopularity> championPopularity();
}
