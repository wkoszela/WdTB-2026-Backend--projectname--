package pl.wsb.library.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.library.catalog.entity.Author;

// repozytorium autorów; bez własnych metod dziedziczy findAll, findById, save
public interface AuthorRepository extends JpaRepository<Author, Long> {
}
