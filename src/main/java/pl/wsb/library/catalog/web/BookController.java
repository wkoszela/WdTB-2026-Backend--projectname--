package pl.wsb.library.catalog.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.library.catalog.application.BookService;
import pl.wsb.library.catalog.dto.BookResponseDTO;
import pl.wsb.library.catalog.dto.NewBookRequestDTO;
import pl.wsb.library.loan.entity.LoanStatus;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    // GET /api/books/search?status=OVERDUE
    @GetMapping("/search")
    public List<BookResponseDTO> search(@RequestParam LoanStatus status) {
        return service.withLoanStatus(status);
    }

    // POST /api/books: dodanie książki, odpowiedź 201
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponseDTO add(@Valid @RequestBody NewBookRequestDTO request) {
        return service.add(request);
    }
}
