package pl.wsb.kms.workout.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.kms.workout.entity.WorkoutSession;

import java.util.List;

public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {

    List<WorkoutSession> findByTrainee_FullName(String fullName);

    List<WorkoutSession> findByPlanTemplate_Title(String title);

    /**
     * P3: which plan templates are followed most often. For each template: title, number of workout sessions
     * and average session duration in minutes, from the highest number of sessions.
     */
    @Query("""
            select p.title as title, count(s) as sessions, avg(s.durationMinutes) as averageDurationMinutes
            from WorkoutSession s join s.planTemplate p
            group by p.title
            order by count(s) desc, p.title asc
            """)
    List<PlanTemplatePopularity> planTemplatePopularity();
}
