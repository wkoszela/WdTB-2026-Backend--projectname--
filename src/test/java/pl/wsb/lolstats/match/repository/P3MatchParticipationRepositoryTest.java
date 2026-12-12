package pl.wsb.lolstats.match.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

@DataJpaTest
class P3MatchParticipationRepositoryTest {

    @Autowired
    private MatchParticipationRepository participations;

    @Test
    @DisplayName("P3 Którzy bohaterowie są najczęściej wybierani? Nazwa, liczba gier, średnia zabójstw, od największej liczby gier")
    void p3ChampionPopularity() {
        List<ChampionPopularity> stats = participations.championPopularity();

        // data.sql: Ahri 3 gry (12, 9, 5 zabójstw), Garen, Jinx i Lee Sin po 1 grze
        assertThat(stats)
                .extracting(ChampionPopularity::getChampionName)
                .containsExactly("Ahri", "Garen", "Jinx", "Lee Sin");

        ChampionPopularity ahri = stats.get(0);
        assertThat(ahri.getGames()).isEqualTo(3);
        assertThat(ahri.getAvgKills()).isCloseTo(26.0 / 3, within(0.01));   // (12 + 9 + 5) / 3 ≈ 8,67

        assertThat(stats.get(2).getGames()).isEqualTo(1);                   // Jinx
        assertThat(stats.get(2).getAvgKills()).isCloseTo(14.0, within(0.01));
    }
}
