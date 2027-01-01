package pl.wsb.kms.workout.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3WorkoutSessionRepositoryTest {

    @Autowired
    private WorkoutSessionRepository sessions;

    @Test
    @DisplayName("P3 Most frequently followed plan templates: title, number of sessions, average duration in minutes")
    void p3PlanTemplatePopularity() {
        List<PlanTemplatePopularity> found = sessions.planTemplatePopularity();

        // data.sql: FBW 2 sessions (62 + 58 min), Push Pull Legs 1 session (80 min), home workout 1 session (45 min)
        assertThat(found)
                .extracting(PlanTemplatePopularity::getTitle, PlanTemplatePopularity::getSessions,
                        PlanTemplatePopularity::getAverageDurationMinutes)
                .containsExactly(
                        tuple("FBW dla poczatkujacych", 2L, 60.0),
                        tuple("Push Pull Legs Pro", 1L, 80.0),
                        tuple("Trening domowy bez sprzetu", 1L, 45.0));
    }
}
