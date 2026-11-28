package pl.wsb.zaklepmiejsce.desk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.zaklepmiejsce.desk.entity.Desk;

public interface DeskRepository extends JpaRepository<Desk, Long> {
}