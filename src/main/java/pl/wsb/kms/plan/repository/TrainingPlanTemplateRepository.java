package pl.wsb.kms.plan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kms.plan.entity.TrainingPlanTemplate;

public interface TrainingPlanTemplateRepository extends JpaRepository<TrainingPlanTemplate, Long> {
}
