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
    @DisplayName("P1 Jakie wykonane ćwiczenia dotyczyły podanej grupy mięśni (np. LEGS)? Od największego ciężaru.")
    void p1ExercisesOfMuscleGroup() {
        List<WorkoutExercise> found = workoutExercises.findByExercise_MuscleGroupOrderByWeightKgDesc(MuscleGroup.LEGS);

        // data.sql: squats (LEGS) performed 3 times: 105 kg, 100 kg, 90 kg
        assertThat(found).hasSize(3);
        assertThat(found).extracting(WorkoutExercise::getWeightKg)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(new BigDecimal("105"), new BigDecimal("100"), new BigDecimal("90"));
        assertThat(found).allMatch(e -> e.getExercise().getMuscleGroup() == MuscleGroup.LEGS);
    }

    @Test
    @DisplayName("P1 Grupa mięśni bez wykonanych ćwiczeń (ARMS) daje pustą listę")
    void p1NoExercisesForUntrainedGroup() {
        MuscleGroup untrained = MuscleGroup.ARMS;

        assertThat(workoutExercises.findByExercise_MuscleGroupOrderByWeightKgDesc(untrained)).isEmpty();
    }
}
