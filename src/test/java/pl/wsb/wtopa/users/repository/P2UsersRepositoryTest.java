package pl.wsb.wtopa.users.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import pl.wsb.wtopa.users.entity.Users;

@DataJpaTest
class P2UsersRepositoryTest {

    @Autowired
    private UsersRepository users;

    @Test
    @DisplayName("P2 Którzy użytkownicy zdobyli w co najmniej jednym przebiegu scenariusza co najmniej 8 punktów? Każdy użytkownik tylko raz.")
    void p2UsersWithAtLeastPoints() {
        // w data.sql wynik >= 8 mają 4 udziały (12, 9 Kajetana oraz 8, 11 Pawła), ale to tylko 2 osoby
        List<Users> found = users.withAtLeastPoints(8);

        assertThat(found)
                .extracting(Users::getEmail)
                .containsExactlyInAnyOrder("s040248@student.wroclaw.merito.pl", "s553022@student.wroclaw.merito.pl");

        // nikt nie ma 100 punktów
        assertThat(users.withAtLeastPoints(100)).isEmpty();
    }
}