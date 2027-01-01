package pl.wsb.kms.trainee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.kms.trainee.entity.TraineeProfile;

import java.time.LocalDateTime;
import java.util.List;

public interface TraineeProfileRepository extends JpaRepository<TraineeProfile, Long> {

    /**
     * P2: trainees who completed at least one workout session in the given period; each trainee only once.
     */
    @Query("""
            select distinct t
            from WorkoutSession s join s.trainee t
            where s.performedAt between :from and :to
            order by t.fullName
            """)
    List<TraineeProfile> withSessionsBetween(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);
}
