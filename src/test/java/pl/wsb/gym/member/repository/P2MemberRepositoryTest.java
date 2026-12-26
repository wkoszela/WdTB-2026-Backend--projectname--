package pl.wsb.gym.member.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.gym.member.entity.Member;
import pl.wsb.gym.member.repository.MemberRepository;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2MemberRepositoryTest {

    @Autowired
    private MemberRepository members;

    @Test
    @DisplayName("P2 Którzy klubowicze zarezerwowali co najmniej jedne zajęcia w podanym okresie? Każdy klubowicz tylko raz.")
    void p2MembersWithReservationInPeriod() {
        List<Member> found = members.findMembersWithReservationBetween(
                LocalDate.of(2026, 11, 20),
                LocalDate.of(2026, 11, 22)
        );

        assertThat(found)
                .extracting(Member::getLastName)
                .containsExactlyInAnyOrder("Nowak", "Kowalska");
    }
}