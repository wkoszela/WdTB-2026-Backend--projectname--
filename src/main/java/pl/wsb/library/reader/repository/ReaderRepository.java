package pl.wsb.library.reader.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.library.reader.entity.Reader;

import java.util.Optional;

public interface ReaderRepository extends JpaRepository<Reader, Long> {

    // czy istnieje już czytelnik z tym adresem e-mail (kolumna email jest unikalna)
    boolean existsByEmail(String email);

    // LAB 05: czytelnik po e-mailu (wypożyczenie przez POST /api/loans/by-isbn)
    Optional<Reader> findByEmail(String email);
}
