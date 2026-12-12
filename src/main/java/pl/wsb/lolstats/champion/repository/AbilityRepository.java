package pl.wsb.lolstats.champion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.lolstats.champion.entity.Ability;
import pl.wsb.lolstats.champion.entity.ChampionRole;

import java.util.List;

public interface AbilityRepository extends JpaRepository<Ability, Long> {

    /**
     * P1: umiejętności bohaterów o podanej roli, od najdłuższego czasu odnowienia.
     * Zapytanie pochodne: Champion_Role przechodzi przez relację ability.champion do pola role.
     */
    List<Ability> findByChampion_RoleOrderByCooldownDesc(ChampionRole role);
}
