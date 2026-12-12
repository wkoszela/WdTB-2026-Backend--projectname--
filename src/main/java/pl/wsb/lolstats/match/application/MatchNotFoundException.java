package pl.wsb.lolstats.match.application;

/** Rzucany przez serwis, gdy meczu o podanym id nie ma w bazie (docelowo odpowiedź 404). */
public class MatchNotFoundException extends RuntimeException {

    public MatchNotFoundException(Long id) {
        super("Nie ma meczu o id " + id);
    }
}
