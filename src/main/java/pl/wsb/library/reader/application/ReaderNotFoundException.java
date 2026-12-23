package pl.wsb.library.reader.application;

/** Nie ma czytelnika o podanym id (w API: 404). */
public class ReaderNotFoundException extends RuntimeException {

    public ReaderNotFoundException(Long id) {
        super("Nie ma czytelnika o id " + id);
    }
}
