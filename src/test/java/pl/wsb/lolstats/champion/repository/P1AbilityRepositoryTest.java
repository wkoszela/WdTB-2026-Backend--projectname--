package pl.wsb.lolstats.champion.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.lolstats.champion.entity.Ability;
import pl.wsb.lolstats.champion.entity.ChampionRole;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1AbilityRepositoryTest {

    @Autowired
    private AbilityRepository abilities;

    @Test
    @DisplayName("P1 Jakie umiejętności mają bohaterowie o podanej roli? Od najdłuższego czasu odnowienia")
    void p1AbilitiesOfJungleChampions() {
        List<Ability> found = abilities.findByChampion_RoleOrderByCooldownDesc(ChampionRole.JUNGLE);

        // w data.sql jedyny JUNGLE to Lee Sin: R (110 s) i Q (10 s)
        assertThat(found)
                .extracting(Ability::getName)
                .containsExactly("Dragon's Rage", "Sonic Wave / Resonating Strike");
    }
}
