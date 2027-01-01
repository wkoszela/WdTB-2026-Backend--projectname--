package pl.wsb.kms.workout.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.kms.exercise.entity.MuscleGroup;
import pl.wsb.kms.workout.entity.WorkoutExercise;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1WorkoutExerciseRepositoryTest {

    @Autowired
    private WorkoutExerciseRepository workoutExercises;

    @Test
    @DisplayName("P1 Performed exercises for the given muscle group (LEGS), from the heaviest weight")
    void p1ExercisesForMuscleGroup() {
        List<WorkoutExercise> found = workoutExercises.findByExercise_MuscleGroupOrderByWeightKgDesc(MuscleGroup.LEGS);

        // data.sql: squats (exercise 2) in sessions 2, 1 and 4 with 105, 100 and 90 kg
        assertThat(found)
                .extracting(WorkoutExercise::getWeightKg)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(new BigDecimal("105"), new BigDecimal("100"), new BigDecimal("90"));
        assertThat(found)
                .extracting(e -> e.getSession().getId())
                .containsExactly(2L, 1L, 4L);
    }
}
