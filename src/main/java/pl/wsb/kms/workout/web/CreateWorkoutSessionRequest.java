package pl.wsb.kms.workout.web;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class CreateWorkoutSessionRequest {

    @NotNull
    @Positive
    private Long traineeId;

    // trening może być bez planu
    @Positive
    private Long planTemplateId;

    @NotNull
    @PastOrPresent
    private LocalDateTime performedAt;

    @NotNull
    @Min(1)
    @Max(600)
    private Integer durationMinutes;

    // skala RPE 1-10
    @NotNull
    @Min(1)
    @Max(10)
    private Integer perceivedEffort;

    @Size(max = 200)
    private String notes;

    public Long getTraineeId() {
        return traineeId;
    }

    public void setTraineeId(Long traineeId) {
        this.traineeId = traineeId;
    }

    public Long getPlanTemplateId() {
        return planTemplateId;
    }

    public void setPlanTemplateId(Long planTemplateId) {
        this.planTemplateId = planTemplateId;
    }

    public LocalDateTime getPerformedAt() {
        return performedAt;
    }

    public void setPerformedAt(LocalDateTime performedAt) {
        this.performedAt = performedAt;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public Integer getPerceivedEffort() {
        return perceivedEffort;
    }

    public void setPerceivedEffort(Integer perceivedEffort) {
        this.perceivedEffort = perceivedEffort;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
