
package pl.wsb.rezerwacja.booking.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.rezerwacja.booking.application.BookingNotFoundException;
import pl.wsb.rezerwacja.booking.application.BookingAlreadyConfirmedException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail badRequest(IllegalArgumentException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(BookingNotFoundException.class)
    public ProblemDetail notFound(BookingNotFoundException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problem.setTitle("Nie znaleziono rezerwacji");
        return problem;
    }

    @ExceptionHandler(BookingAlreadyConfirmedException.class)
    public ProblemDetail conflict(BookingAlreadyConfirmedException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        problem.setTitle("Nie można usunąć rezerwacji");
        return problem;
    }
}
