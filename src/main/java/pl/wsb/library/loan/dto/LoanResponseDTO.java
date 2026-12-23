package pl.wsb.library.loan.dto;

import pl.wsb.library.loan.entity.Loan;
import pl.wsb.library.loan.entity.LoanStatus;

import java.time.LocalDate;

// wspólne DTO odpowiedzi dla wszystkich endpointów /api/loans
public class LoanResponseDTO {

    private final Long id;
    private final String bookTitle;
    private final String readerName;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private final LocalDate returnDate;
    private final LoanStatus status;

    public LoanResponseDTO(Long id, String bookTitle, String readerName, LocalDate loanDate,
                           LocalDate dueDate, LocalDate returnDate, LoanStatus status) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.readerName = readerName;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    // mapowanie encja → DTO w jednym miejscu; woła je serwis
    public static LoanResponseDTO from(Loan l) {
        return new LoanResponseDTO(l.getId(), l.getBook().getTitle(), l.getReader().getFullName(),
                l.getLoanDate(), l.getDueDate(), l.getReturnDate(), l.getStatus());
    }

    // gettery: Jackson zamienia je na pola JSON (getBookTitle → "bookTitle")
    public Long getId() {
        return id;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getReaderName() {
        return readerName;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public LoanStatus getStatus() {
        return status;
    }
}
