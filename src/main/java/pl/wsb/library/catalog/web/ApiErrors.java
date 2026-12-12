package pl.wsb.library.catalog.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.library.catalog.application.IsbnAlreadyExistsException;

// wspólna obsługa błędów wszystkich kontrolerów
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(IsbnAlreadyExistsException.class)
    public ProblemDetail isbnAlreadyExists(IsbnAlreadyExistsException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
