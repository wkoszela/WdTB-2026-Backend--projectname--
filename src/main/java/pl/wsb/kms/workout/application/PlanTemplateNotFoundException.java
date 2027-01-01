package pl.wsb.kms.workout.application;

public class PlanTemplateNotFoundException extends RuntimeException {

    public PlanTemplateNotFoundException(Long planTemplateId) {
        super("Nie ma szablonu planu o id " + planTemplateId);
    }
}
