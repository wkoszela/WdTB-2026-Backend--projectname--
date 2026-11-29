package pl.wsb.gym.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.gym.member.entity.Member;

import java.time.LocalDate;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    // P1: Którzy klubowicze mają karnet o podanej nazwie? Od ostatnio dołączonego.
    List<Member> findByMembership_NameOrderByJoinDateDesc(String name);

    // P2: Którzy klubowicze zarezerwowali co najmniej jedne zajęcia w podanym okresie? Każdy tylko raz.
    @Query("""
            select distinct m
            from ClassReservation r join r.member m
            where r.reservationDate between :from and :to
            """)
    List<Member> findMembersWithReservationBetween(
            @Param("from") LocalDate from,
            @Param("to") LocalDate to
    );

    // P3: Które karnety sprzedają się najlepiej? (nazwa, liczba klubowiczów, suma cen, od największej sumy)
    @Query("""
            select ms.name as membershipName, count(m) as memberCount, sum(ms.price) as totalRevenue
            from Member m join m.membership ms
            group by ms.name
            order by sum(ms.price) desc
            """)
    List<MembershipSales> findTopSellingMemberships();
}