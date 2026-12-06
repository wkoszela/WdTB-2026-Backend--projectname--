package pl.wsb.kms.workout.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3WorkoutSessionRepositoryTest {

    @Autowired
    private WorkoutSessionRepository sessions;

    @Test
    @DisplayName("P3 Które szablony planów są najczęściej realizowane? Tytuł, liczba sesji, średni czas sesji w minutach, od największej liczby sesji.")
    void p3PlanPopularity() {
        List<PlanPopularity> rows = sessions.planPopularity();

        // data.sql: FBW 2 sessions (62 + 58 min), Push Pull Legs Pro 1 (80 min), home workout 1 (45 min)
        assertThat(rows).extracting(PlanPopularity::getTitle)
                .containsExactly("FBW dla poczatkujacych", "Push Pull Legs Pro", "Trening domowy bez sprzetu");
        assertThat(rows).extracting(PlanPopularity::getSessions).containsExactly(2L, 1L, 1L);
        assertThat(rows).extracting(PlanPopularity::getAverageDurationMinutes).containsExactly(60.0, 80.0, 45.0);
    }
}
