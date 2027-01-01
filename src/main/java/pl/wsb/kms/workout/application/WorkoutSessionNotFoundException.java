package pl.wsb.kms.workout.application;

public class WorkoutSessionNotFoundException extends RuntimeException {

    public WorkoutSessionNotFoundException(Long id) {
        super("Workout session not found: " + id);
    }
}