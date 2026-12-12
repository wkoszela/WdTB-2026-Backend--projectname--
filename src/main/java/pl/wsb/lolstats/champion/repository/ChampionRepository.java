package pl.wsb.lolstats.champion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.lolstats.champion.entity.Champion;

public interface ChampionRepository extends JpaRepository<Champion, Long> {
}
