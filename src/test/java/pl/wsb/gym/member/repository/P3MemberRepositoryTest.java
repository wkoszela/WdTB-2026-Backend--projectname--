package pl.wsb.gym.member.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.gym.member.repository.MemberRepository;
import pl.wsb.gym.member.repository.MembershipSales;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3MemberRepositoryTest {

    @Autowired
    private MemberRepository members;

    @Test
    @DisplayName("P3 Które karnety sprzedają się najlepiej? Nazwa, liczba klubowiczów, suma cen, od największej sumy.")
    void p3TopSellingMemberships() {
        List<MembershipSales> result = members.findTopSellingMemberships();

        assertThat(result).hasSize(2);

        assertThat(result.get(0).getMembershipName()).isEqualTo("Karnet Open");
        assertThat(result.get(0).getMemberCount()).isEqualTo(2L);
        assertThat(result.get(0).getTotalRevenue()).isEqualByComparingTo(new BigDecimal("300.00"));

        assertThat(result.get(1).getMembershipName()).isEqualTo("Karnet Poranny");
        assertThat(result.get(1).getMemberCount()).isEqualTo(1L);
        assertThat(result.get(1).getTotalRevenue()).isEqualByComparingTo(new BigDecimal("99.00"));
    }
}