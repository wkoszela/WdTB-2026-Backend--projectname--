package pl.wsb.kms.workout.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kms.exercise.entity.MuscleGroup;
import pl.wsb.kms.workout.entity.WorkoutExercise;

import java.util.List;

public interface WorkoutExerciseRepository extends JpaRepository<WorkoutExercise, Long> {

    /**
     * P1: performed exercises that targeted the given muscle group, from the heaviest weight.
     * Derived query through the {@code exercise} relation.
     */
    List<WorkoutExercise> findByExercise_MuscleGroupOrderByWeightKgDesc(MuscleGroup muscleGroup);
}
