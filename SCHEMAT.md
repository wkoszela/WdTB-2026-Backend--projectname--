# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 8 (w tym tabele łączące @ManyToMany: order_products) · kolumny: 43 · relacje: 3 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 2 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| bowling_alley | BowlingAlley | 5 | — |
| clients | Client | 7 | user_account_id |
| footwear | footwear | 5 | id_rezerwacji |
| orders | Orders | 6 | — |
| products | Products | 6 | — |
| reservations | Reservation | 9 | bowling_alley_id, clients_id |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    bowling_alley {
        Long id_alejki PK
        Boolean czy_dla_dzieci
        String nazwa_toru
        Integer numer_alejki
        AlleyStatus status
    }
    clients {
        Long id_klienta PK
        LocalDate data_uro
        String imie
        String nazwisko
        String nr_tel
        Long user_account_id FK
        BigDecimal znizka
    }
    footwear {
        Long id_obuwia PK
        ShoeStatus dostepnosc
        Long id_rezerwacji FK
        ShoeGender plec
        Double rozmiar
    }
    orders {
        Long id_zamowienia PK
        LocalDateTime data_zamowienia
        Long id_produktu
        Integer ilosc_produktu
        OrderStatus status_zamowienia
        String uwagi
    }
    products {
        Long id_produktu PK
        BigDecimal cena
        Boolean dostepny
        ProductCategory kategoria_prod
        String nazwa_produktu
        String opis_produktu
    }
    reservations {
        Long id_rezewacji PK
        Long bowling_alley_id FK
        Long clients_id FK
        String dane_klienta
        LocalDateTime end_time
        Long id_zamowienia
        LocalDateTime start_time
        ReservationStatus status_rezerwacji
        LocalDateTime timestamp
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    bowling_alley ||--o{ reservations : "bowling_alley_id"
    clients ||--o{ reservations : "clients_id"
    orders }o--o{ products : "order_products"
    reservations |o--o{ footwear : "id_rezerwacji"
    user_account |o--o| clients : "user_account_id"
```
