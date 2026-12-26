package pl.wsb.kms.workout.repository;

/**
 * Projection for P3: one row of the plan template popularity report.
 */
public interface PlanPopularity {

    String getTitle();

    long getSessions();

    Double getAverageDurationMinutes();
}
