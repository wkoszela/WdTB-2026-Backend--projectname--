package pl.wsb.library.catalog.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.library.catalog.dto.BookResponseDTO;
import pl.wsb.library.catalog.dto.NewBookRequestDTO;
import pl.wsb.library.catalog.entity.Book;
import pl.wsb.library.catalog.repository.BookRepository;
import pl.wsb.library.loan.entity.LoanStatus;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository books;

    public BookService(BookRepository books) {
        this.books = books;
    }

    // P2: książki z co najmniej jednym wypożyczeniem o podanym statusie
    public List<BookResponseDTO> withLoanStatus(LoanStatus status) {
        return books.booksWithLoanStatus(status).stream().map(BookResponseDTO::from).toList();
    }

    @Transactional
    public BookResponseDTO add(NewBookRequestDTO request) {
        // reguła biznesowa: numer ISBN nie może się powtórzyć
        if (books.existsByIsbn(request.getIsbn())) {
            throw new IsbnAlreadyExistsException(request.getIsbn());
        }
        Book saved = books.save(new Book(request.getTitle(), request.getIsbn(),
                request.getPublicationYear(), request.getPages(), true));
        return BookResponseDTO.from(saved);
    }
}
