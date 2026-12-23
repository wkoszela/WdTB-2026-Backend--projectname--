package pl.wsb.library.catalog.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.library.catalog.application.IsbnAlreadyExistsException;
import pl.wsb.library.reader.application.EmailAlreadyUsedException;
import pl.wsb.library.reader.application.ReaderNotFoundException;

// wspólna obsługa błędów wszystkich kontrolerów
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(IsbnAlreadyExistsException.class)
    public ProblemDetail isbnAlreadyExists(IsbnAlreadyExistsException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(EmailAlreadyUsedException.class)
    public ProblemDetail emailAlreadyUsed(EmailAlreadyUsedException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(ReaderNotFoundException.class)
    public ProblemDetail readerNotFound(ReaderNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}
