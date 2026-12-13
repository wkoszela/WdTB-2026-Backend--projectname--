package pl.wsb.bojo.account.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bojo.account.domain.UserAccount;
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}
