# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 8 · kolumny: 50 · relacje: 7 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 0 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| guest | Guest | 9 | — |
| hotel_service | HotelService | 5 | user_account_id |
| invoice | Invoice | 6 | reservation_id |
| reservation | Reservation | 9 | guest_id, user_account_id |
| reservation_hotel_service | ReservationHotelService | 5 | hotel_service_id, reservation_id |
| reservation_room | ReservationRoom | 5 | reservation_id, room_id |
| room | Room | 6 | — |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    guest {
        Long id PK
        String city
        String country
        String email
        String first_name
        String last_name
        String phone
        String postal_code
        String street
    }
    hotel_service {
        Long id PK
        String description
        String name
        BigDecimal price
        Long user_account_id FK
    }
    invoice {
        Long id PK
        BigDecimal gross
        LocalDate issued_at
        BigDecimal net
        String number
        Long reservation_id FK
    }
    reservation {
        Long id PK
        LocalDate check_in
        LocalDate check_out
        LocalDateTime created_at
        Long guest_id FK
        Integer guests_count
        ReservationStatus status
        BigDecimal total_price
        Long user_account_id FK
    }
    reservation_hotel_service {
        Long id PK
        Long hotel_service_id FK
        String note
        Integer quantity
        Long reservation_id FK
    }
    reservation_room {
        Long id PK
        Integer guests_count
        BigDecimal price_per_night
        Long reservation_id FK
        Long room_id FK
    }
    room {
        Long id PK
        Integer capacity
        Integer floor
        String number
        BigDecimal price_per_night
        RoomStatus status
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    guest ||--o{ reservation : "guest_id"
    hotel_service ||--o{ reservation_hotel_service : "hotel_service_id"
    reservation ||--o{ reservation_hotel_service : "reservation_id"
    reservation ||--o{ reservation_room : "reservation_id"
    reservation ||--o| invoice : "reservation_id"
    room ||--o{ reservation_room : "room_id"
    user_account ||--o{ hotel_service : "user_account_id"
    user_account ||--o{ reservation : "user_account_id"
```
