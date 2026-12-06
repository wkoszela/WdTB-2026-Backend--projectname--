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
    @DisplayName("P2 Którzy podopieczni odbyli co najmniej jedną sesję treningową w podanym okresie? Każdy podopieczny tylko raz.")
    void p2TraineesActiveInWholeNovemberWeek() {
        // data.sql: 4 sessions between 2 and 5 November, Michal has two of them
        List<TraineeProfile> found = trainees.activeBetween(
                LocalDateTime.of(2026, 11, 1, 0, 0), LocalDateTime.of(2026, 11, 7, 23, 59));

        assertThat(found).extracting(TraineeProfile::getFullName)
                .containsExactly("Aleksandra Zając", "Michal Kowalczyk", "Piotr Wisniewski");
    }

    @Test
    @DisplayName("P2 Podopieczni aktywni od 4 do 5 listopada (bez Aleksandry, która ćwiczyła 3 listopada)")
    void p2TraineesActiveInShorterPeriod() {
        List<TraineeProfile> found = trainees.activeBetween(
                LocalDateTime.of(2026, 11, 4, 0, 0), LocalDateTime.of(2026, 11, 5, 23, 59));

        assertThat(found).extracting(TraineeProfile::getFullName)
                .containsExactly("Michal Kowalczyk", "Piotr Wisniewski");
    }
}
