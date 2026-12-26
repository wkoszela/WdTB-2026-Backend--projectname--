# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 7 (w tym tabele łączące @ManyToMany: food_offer_category) · kolumny: 43 · relacje: 3 × @ManyToOne, 2 × @OneToMany, 1 × @OneToOne, 2 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| bakery | Bakery | 7 | — |
| category | Category | 5 | — |
| food_offer | FoodOffer | 8 | bakery_id |
| pickup | Pickup | 10 | reservation_id |
| reservation | Reservation | 8 | food_offer_id, user_account_id |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    bakery {
        Long id PK
        Boolean active
        String city
        String contact_email
        String name
        String postal_code
        String street
    }
    category {
        Long id PK
        Boolean active
        String code
        String description
        String name
    }
    food_offer {
        Long id PK
        Long bakery_id FK
        String description
        String name
        LocalDateTime pickup_deadline
        BigDecimal price
        Integer quantity
        OfferStatus status
    }
    pickup {
        Long id PK
        String city
        Boolean confirmed
        String country
        String customer_name
        String pickup_code
        LocalDateTime pickup_date
        String postal_code
        Long reservation_id FK
        String street
    }
    reservation {
        Long id PK
        String customer_email
        String customer_name
        Long food_offer_id FK
        Integer quantity
        LocalDateTime reservation_date
        ReservationStatus status
        Long user_account_id FK
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    bakery ||--o{ food_offer : "bakery_id"
    food_offer ||--o{ reservation : "food_offer_id"
    food_offer }o--o{ category : "food_offer_category"
    reservation ||--o| pickup : "reservation_id"
    user_account ||--o{ reservation : "user_account_id"
```
