package pl.wsb.library.loan.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.library.loan.application.LoanService;
import pl.wsb.library.loan.dto.BookLoanCountDTO;
import pl.wsb.library.loan.dto.LoanResponseDTO;
import pl.wsb.library.loan.dto.NewLoanByIsbnRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    // GET /api/loans/report/books: raport P3 (tytuł, liczba wypożyczeń)
    @GetMapping("/report/books")
    public List<BookLoanCountDTO> booksReport() {
        return service.booksReport();
    }

    // POST /api/loans/by-isbn: nowe wypożyczenie po ISBN i e-mailu czytelnika; 201
    @PostMapping("/by-isbn")
    @ResponseStatus(HttpStatus.CREATED)
    public LoanResponseDTO borrowByIsbn(@Valid @RequestBody NewLoanByIsbnRequestDTO request) {
        return service.borrowByIsbn(request);
    }
}
