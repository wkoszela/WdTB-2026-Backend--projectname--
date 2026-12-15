package pl.wsb.rezerwacja.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.rezerwacja.room.entity.Equipment;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
}