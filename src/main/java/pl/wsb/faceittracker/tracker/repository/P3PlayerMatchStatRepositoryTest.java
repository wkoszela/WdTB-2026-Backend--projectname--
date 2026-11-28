package pl.wsb.faceittracker.tracker.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3PlayerMatchStatRepositoryTest {

    @Autowired
    private PlayerMatchStatRepository playerMatchStatRepository;

    @Test
    @DisplayName("P3 Jak wypadają poszczególni gracze? Wynik: pseudonim gracza, liczba rozegranych meczów, średnia liczba zabójstw na mecz, od najwyższej średniej.")
    void shouldReturnPlayerStatsOrderedByAvgKillsDesc() {
        List<PlayerMatchStatRepository.PlayerStats> summary = playerMatchStatRepository.findPlayerStats();

        assertThat(summary).hasSize(2);
        assertThat(summary.get(0).getNickname()).isEqualTo("s1mple_pl");
        assertThat(summary.get(0).getMatchesPlayed()).isEqualTo(2L);
        assertThat(summary.get(0).getAverageKills()).isEqualTo(22.5);
        assertThat(summary.get(1).getNickname()).isEqualTo("snax_fan");
        assertThat(summary.get(1).getMatchesPlayed()).isEqualTo(1L);
        assertThat(summary.get(1).getAverageKills()).isEqualTo(18.0);
    }
}