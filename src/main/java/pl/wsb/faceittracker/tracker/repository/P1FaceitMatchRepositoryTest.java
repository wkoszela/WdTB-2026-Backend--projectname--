package pl.wsb.faceittracker.tracker.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.faceittracker.tracker.entity.FaceitMatch;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1FaceitMatchRepositoryTest {

    @Autowired
    private FaceitMatchRepository faceitMatchRepository;

    @Test
    @DisplayName("P1 Jakie mecze rozegrano w turnieju o podanej nazwie? Od najwcześniej rozegranego.")
    void shouldFindMatchesByTournamentNameOrderedByPlayedAtAsc() {
        List<FaceitMatch> matches = faceitMatchRepository.findByTournament_NameOrderByPlayedAtAsc("Wrocław Open Cup");

        assertThat(matches)
                .extracting(FaceitMatch::getMatchCode)
                .containsExactly("FACEIT-101", "FACEIT-102");
    }
}