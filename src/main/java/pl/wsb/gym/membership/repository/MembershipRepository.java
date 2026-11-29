package pl.wsb.gym.membership.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.gym.membership.entity.Membership;

public interface MembershipRepository extends JpaRepository<Membership, Long> {
}