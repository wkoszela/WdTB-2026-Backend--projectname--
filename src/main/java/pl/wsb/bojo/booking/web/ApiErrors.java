package pl.wsb.bojo.booking.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import pl.wsb.bojo.booking.application.ResourceNotFoundException;
import pl.wsb.bojo.booking.application.InvalidBookingException;

@RestControllerAdvice
public class ApiErrors {

    // Obsługa nieistniejącego elementu
    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail notFound(ResourceNotFoundException e) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                e.getMessage()
        );
    }

    // Obsługa nieprawidłowej rezerwacji
    @ExceptionHandler(InvalidBookingException.class)
    public ProblemDetail invalidBooking(InvalidBookingException e) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                e.getMessage()
        );
    }
}