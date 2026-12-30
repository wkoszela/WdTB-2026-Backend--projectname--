package pl.wsb.wtopa.users.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pl.wsb.wtopa.users.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {

    /**
     * P2: użytkownicy, którzy w co najmniej jednym przebiegu scenariusza zdobyli co najmniej minPoints punktów.
     * Każdy użytkownik tylko raz (distinct), nawet jeśli pasuje do kilku przebiegów.
     */
    @Query("""
            select distinct u
            from ScenarioRunParticipant p join p.user u
            where p.points >= :minPoints
            """)
    List<Users> withAtLeastPoints(@Param("minPoints") int minPoints);
}