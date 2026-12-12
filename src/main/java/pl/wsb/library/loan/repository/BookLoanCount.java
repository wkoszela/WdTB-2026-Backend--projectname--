package pl.wsb.library.loan.repository;

/**
 * Projekcja: jeden wiersz zestawienia „ile razy wypożyczono książkę” (P3).
 * Gettery odpowiadają aliasom z zapytania: as title → getTitle(), as loans → getLoans().
 */
public interface BookLoanCount {

    String getTitle();

    long getLoans();
}
