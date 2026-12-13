package pl.wsb.foodloop.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.foodloop.account.domain.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}