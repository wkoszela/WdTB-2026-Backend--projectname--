package pl.wsb.faceittracker.tracker.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.faceittracker.tracker.entity.Player;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2PlayerRepositoryTest {

    @Autowired
    private PlayerRepository playerRepository;

    @Test
    @DisplayName("P2 Którzy gracze zdobyli w co najmniej jednym meczu nie mniej zabójstw niż podana liczba? Każdy gracz tylko raz.")
    void shouldFindDistinctPlayersWithMinKills() {
        List<Player> players = playerRepository.findPlayersWithMinKills(20);

        assertThat(players)
                .extracting(Player::getNickname)
                .containsExactly("s1mple_pl");
    }
}