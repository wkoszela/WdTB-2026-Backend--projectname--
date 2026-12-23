package pl.wsb.library.catalog.dto;

import pl.wsb.library.catalog.entity.Book;

// książka w odpowiedzi API: to, co widzi klient
public class BookResponseDTO {

    private final Long id;
    private final String title;
    private final String isbn;
    private final Integer publicationYear;
    private final Integer pages;
    private final Boolean available;

    public BookResponseDTO(Long id, String title, String isbn,
                           Integer publicationYear, Integer pages, Boolean available) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.pages = pages;
        this.available = available;
    }

    // mapowanie encja → DTO w jednym miejscu; woła je serwis
    public static BookResponseDTO from(Book book) {
        return new BookResponseDTO(book.getId(), book.getTitle(), book.getIsbn(),
                book.getPublicationYear(), book.getPages(), book.getAvailable());
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public Integer getPublicationYear() { return publicationYear; }
    public Integer getPages() { return pages; }
    public Boolean getAvailable() { return available; }
}
