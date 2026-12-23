package pl.wsb.library.loan.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.library.catalog.entity.Book;
import pl.wsb.library.catalog.repository.BookRepository;
import pl.wsb.library.loan.dto.BookLoanCountDTO;
import pl.wsb.library.loan.dto.LoanResponseDTO;
import pl.wsb.library.loan.dto.NewLoanByIsbnRequestDTO;
import pl.wsb.library.loan.entity.Loan;
import pl.wsb.library.loan.entity.LoanStatus;
import pl.wsb.library.loan.repository.LoanRepository;
import pl.wsb.library.reader.entity.Reader;
import pl.wsb.library.reader.repository.ReaderRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = true)
public class LoanService {

    private final LoanRepository loans;
    private final BookRepository books;
    private final ReaderRepository readers;

    public LoanService(LoanRepository loans, BookRepository books, ReaderRepository readers) {
        this.loans = loans;
        this.books = books;
        this.readers = readers;
    }

    // raport P3: ile razy wypożyczono każdą książkę
    public List<BookLoanCountDTO> booksReport() {
        return loans.loansPerBook().stream().map(BookLoanCountDTO::from).toList();
    }

    // wypożyczenie po ISBN książki i e-mailu czytelnika; od dziś na podaną liczbę dni
    @Transactional
    public LoanResponseDTO borrowByIsbn(NewLoanByIsbnRequestDTO request) {
        // shortcut: brak książki/czytelnika daje 500; na ocenę 5 zamienić na własny wyjątek obsłużony w ApiErrors (404)
        Book book = books.findByIsbn(request.isbn())
                .orElseThrow(() -> new NoSuchElementException("Brak książki o ISBN " + request.isbn()));
        Reader reader = readers.findByEmail(request.readerEmail())
                .orElseThrow(() -> new NoSuchElementException("Brak czytelnika o e-mailu " + request.readerEmail()));
        LocalDate today = LocalDate.now();
        Loan saved = loans.save(new Loan(book, reader, today, today.plusDays(request.days()), null, LoanStatus.ACTIVE, null));
        return LoanResponseDTO.from(saved);
    }
}
