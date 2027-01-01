package pl.wsb.kms.trainee.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.kms.trainee.entity.TraineeProfile;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2TraineeProfileRepositoryTest {

    @Autowired
    private TraineeProfileRepository trainees;

    @Test
    @DisplayName("P2 Trainees who completed at least one workout session in the given period, each trainee only once")
    void p2TraineesWithSessionsInPeriod() {
        // data.sql: Michal trained on 2 and 5 Nov, Aleksandra on 3 Nov, Piotr on 4 Nov 2026
        List<TraineeProfile> found = trainees.withSessionsBetween(
                LocalDateTime.of(2026, 11, 2, 0, 0),
                LocalDateTime.of(2026, 11, 3, 23, 59));

        assertThat(found)
                .extracting(TraineeProfile::getFullName)
                .containsExactly("Aleksandra Zając", "Michal Kowalczyk");
    }

    @Test
    @DisplayName("P2 Each trainee appears once even with several sessions in the period")
    void p2TraineesAreDistinct() {
        List<TraineeProfile> found = trainees.withSessionsBetween(
                LocalDateTime.of(2026, 11, 1, 0, 0),
                LocalDateTime.of(2026, 11, 30, 23, 59));

        assertThat(found)
                .extracting(TraineeProfile::getFullName)
                .containsExactly("Aleksandra Zając", "Michal Kowalczyk", "Piotr Wisniewski");
    }
}
