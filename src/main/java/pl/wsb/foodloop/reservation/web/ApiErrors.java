package pl.wsb.foodloop.reservation.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.foodloop.reservation.application.NotEnoughQuantityException;
import pl.wsb.foodloop.reservation.application.ResourceNotFoundException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail notFound(ResourceNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(NotEnoughQuantityException.class)
    public ProblemDetail notEnoughQuantity(NotEnoughQuantityException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}