package pl.wsb.library.reader.application;

/** Czytelnik z takim adresem e-mail już istnieje (reguła biznesowa; w API ma dać 409). */
public class EmailAlreadyUsedException extends RuntimeException {

    public EmailAlreadyUsedException(String email) {
        super("Czytelnik z adresem e-mail " + email + " już istnieje");
    }
}
