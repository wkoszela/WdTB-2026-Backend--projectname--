# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 6 (w tym tabele łączące @ManyToMany: book_author) · kolumny: 33 · relacje: 2 × @ManyToOne, 2 × @OneToMany, 1 × @OneToOne, 1 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| author | Author | 5 | — |
| book | Book | 6 | — |
| loan | Loan | 8 | book_id, reader_id |
| reader | Reader | 9 | user_account_id |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    author {
        Long id PK
        String biography
        Integer birth_year
        String full_name
        String nationality
    }
    book {
        Long id PK
        Boolean available
        String isbn
        Integer pages
        Integer publication_year
        String title
    }
    loan {
        Long id PK
        Long book_id FK
        LocalDate due_date
        LocalDate loan_date
        String notes
        Long reader_id FK
        LocalDate return_date
        LoanStatus status
    }
    reader {
        Long id PK
        Boolean active
        String city
        String email
        String full_name
        String postal_code
        LocalDate registered_on
        String street
        Long user_account_id FK
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    book ||--o{ loan : "book_id"
    book }o--o{ author : "book_author"
    reader ||--o{ loan : "reader_id"
    user_account |o--o| reader : "user_account_id"
```
