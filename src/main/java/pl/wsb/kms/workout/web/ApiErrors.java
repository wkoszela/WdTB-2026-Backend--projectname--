package pl.wsb.kms.workout.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.kms.workout.application.PlanTemplateNotFoundException;
import pl.wsb.kms.workout.application.TraineeNotFoundException;
import pl.wsb.kms.workout.application.WorkoutSessionNotFoundException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(WorkoutSessionNotFoundException.class)
    public ProblemDetail notFound(WorkoutSessionNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler({TraineeNotFoundException.class, PlanTemplateNotFoundException.class})
    public ProblemDetail relatedElementNotFound(RuntimeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}
