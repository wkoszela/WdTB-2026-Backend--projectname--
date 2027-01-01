package pl.wsb.kms.workout.web;

import pl.wsb.kms.plan.entity.TrainingPlanTemplate;
import pl.wsb.kms.workout.entity.WorkoutSession;

import java.time.LocalDateTime;

public class WorkoutSessionResponse {

    private final Long id;
    private final Long traineeId;
    private final String traineeName;
    private final Long planTemplateId;
    private final String planTemplateTitle;
    private final LocalDateTime performedAt;
    private final Integer durationMinutes;
    private final Integer perceivedEffort;
    private final String notes;

    public WorkoutSessionResponse(Long id, Long traineeId, String traineeName, Long planTemplateId, String planTemplateTitle,
                                  LocalDateTime performedAt, Integer durationMinutes, Integer perceivedEffort, String notes) {
        this.id = id;
        this.traineeId = traineeId;
        this.traineeName = traineeName;
        this.planTemplateId = planTemplateId;
        this.planTemplateTitle = planTemplateTitle;
        this.performedAt = performedAt;
        this.durationMinutes = durationMinutes;
        this.perceivedEffort = perceivedEffort;
        this.notes = notes;
    }

    public static WorkoutSessionResponse from(WorkoutSession session) {
        TrainingPlanTemplate plan = session.getPlanTemplate();
        return new WorkoutSessionResponse(
                session.getId(),
                session.getTrainee().getId(),
                session.getTrainee().getFullName(),
                plan != null ? plan.getId() : null,
                plan != null ? plan.getTitle() : null,
                session.getPerformedAt(),
                session.getDurationMinutes(),
                session.getPerceivedEffort(),
                session.getNotes());
    }

    public Long getId() {
        return id;
    }

    public Long getTraineeId() {
        return traineeId;
    }

    public String getTraineeName() {
        return traineeName;
    }

    public Long getPlanTemplateId() {
        return planTemplateId;
    }

    public String getPlanTemplateTitle() {
        return planTemplateTitle;
    }

    public LocalDateTime getPerformedAt() {
        return performedAt;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public Integer getPerceivedEffort() {
        return perceivedEffort;
    }

    public String getNotes() {
        return notes;
    }
}
