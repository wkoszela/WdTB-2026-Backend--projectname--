package pl.wsb.gym.member.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.gym.member.entity.Member;
import pl.wsb.gym.member.repository.MemberRepository;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1MemberRepositoryTest {

    @Autowired
    private MemberRepository members;

    @Test
    @DisplayName("P1 Którzy klubowicze mają karnet o podanej nazwie? Od ostatnio dołączonego.")
    void p1MembersByMembershipName() {
        List<Member> found = members.findByMembership_NameOrderByJoinDateDesc("Karnet Open");

        assertThat(found)
                .extracting(Member::getLastName)
                .containsExactly("Zielinski", "Nowak");
    }
}