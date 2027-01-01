package pl.wsb.kms.workout.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class UpdatePerceivedEffortRequestDTO {

    // RPE scale 1-10
    @NotNull
    @Min(1)
    @Max(10)
    private Integer perceivedEffort;

    public Integer getPerceivedEffort() {
        return perceivedEffort;
    }

    public void setPerceivedEffort(Integer perceivedEffort) {
        this.perceivedEffort = perceivedEffort;
    }
}
