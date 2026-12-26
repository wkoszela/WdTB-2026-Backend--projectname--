package pl.wsb.kms.exercise.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kms.exercise.entity.Exercise;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
}
