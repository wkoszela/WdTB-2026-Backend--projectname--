package pl.wsb.kms.workout.dto;

import pl.wsb.kms.workout.repository.PlanTemplatePopularity;

public class PlanTemplatePopularityDTO {

    private final String title;
    private final long sessions;
    private final Double averageDurationMinutes;

    public PlanTemplatePopularityDTO(String title, long sessions, Double averageDurationMinutes) {
        this.title = title;
        this.sessions = sessions;
        this.averageDurationMinutes = averageDurationMinutes;
    }

    public static PlanTemplatePopularityDTO from(PlanTemplatePopularity row) {
        return new PlanTemplatePopularityDTO(
                row.getTitle(),
                row.getSessions(),
                row.getAverageDurationMinutes()
        );
    }

    public String getTitle() {
        return title;
    }

    public long getSessions() {
        return sessions;
    }

    public Double getAverageDurationMinutes() {
        return averageDurationMinutes;
    }
}