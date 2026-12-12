package pl.wsb.lolstats.summoner.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.lolstats.summoner.entity.Summoner;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2SummonerRepositoryTest {

    @Autowired
    private SummonerRepository summoners;

    @Test
    @DisplayName("P2 Którzy gracze rozegrali co najmniej jedną grę z liczbą zabójstw nie mniejszą niż podana? Każdy gracz raz")
    void p2SummonersWithAtLeastNineKills() {
        List<Summoner> found = summoners.withGameAtLeastKills(9);

        // data.sql: Faker 12, Caps 9 i 14 (dwie gry, ale ma być raz), WroclawMid max 8
        assertThat(found)
                .extracting(Summoner::getGameName)
                .containsExactlyInAnyOrder("Faker", "Caps");
    }
}
