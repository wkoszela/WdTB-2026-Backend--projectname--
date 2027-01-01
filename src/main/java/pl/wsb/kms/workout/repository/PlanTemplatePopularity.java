package pl.wsb.kms.workout.repository;

/**
 * Projection of one row of {@link WorkoutSessionRepository#planTemplatePopularity()}.
 */
public interface PlanTemplatePopularity {

    String getTitle();

    long getSessions();

    Double getAverageDurationMinutes();
}
