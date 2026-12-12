package pl.wsb.library.catalog.application;

public class IsbnAlreadyExistsException extends RuntimeException {

    public IsbnAlreadyExistsException(String isbn) {
        super("Książka o numerze ISBN " + isbn + " już istnieje");
    }
}
