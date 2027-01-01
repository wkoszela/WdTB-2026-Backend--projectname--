package pl.wsb.kms.workout.dto;

import pl.wsb.kms.workout.entity.WorkoutSession;

import java.time.LocalDateTime;

public class WorkoutSessionResponseDTO {

    private final Long id;
    private final String traineeName;
    private final String planTitle;
    private final LocalDateTime performedAt;
    private final Integer durationMinutes;
    private final Integer perceivedEffort;
    private final String notes;

    public WorkoutSessionResponseDTO(Long id, String traineeName, String planTitle,
                                     LocalDateTime performedAt, Integer durationMinutes,
                                     Integer perceivedEffort, String notes) {
        this.id = id;
        this.traineeName = traineeName;
        this.planTitle = planTitle;
        this.performedAt = performedAt;
        this.durationMinutes = durationMinutes;
        this.perceivedEffort = perceivedEffort;
        this.notes = notes;
    }

    public static WorkoutSessionResponseDTO from(WorkoutSession session) {
        String traineeName = session.getTrainee() != null ? session.getTrainee().getFullName() : null;
        String planTitle = session.getPlanTemplate() != null ? session.getPlanTemplate().getTitle() : null;
        return new WorkoutSessionResponseDTO(
                session.getId(),
                traineeName,
                planTitle,
                session.getPerformedAt(),
                session.getDurationMinutes(),
                session.getPerceivedEffort(),
                session.getNotes()
        );
    }

    public Long getId() {
        return id;
    }

    public String getTraineeName() {
        return traineeName;
    }

    public String getPlanTitle() {
        return planTitle;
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