package pl.wsb.rezerwacja.client.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.rezerwacja.client.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}