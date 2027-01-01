package pl.wsb.kms.workout.application;

public class TraineeNotFoundException extends RuntimeException {

    public TraineeNotFoundException(Long traineeId) {
        super("Nie ma podopiecznego o id " + traineeId);
    }
}
